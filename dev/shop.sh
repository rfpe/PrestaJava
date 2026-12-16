#!/usr/bin/env bash
# Local PrestaShop for development and integration tests (default 8.2.9, the entity baseline).
#
#   dev/shop.sh up      start (first run installs the shop, ~2-4 min) and configure the API
#   dev/shop.sh status  show whether the API answers
#   dev/shop.sh logs    last 200 log lines of the shop and database containers
#   dev/shop.sh down    stop and delete everything (containers, database)
#
# Shop:  http://localhost:8080   Admin: http://localhost:8080/adminABACATE (admin-dev on 9.x)
#        (demo@prestashop.com / prestashop_demo)
# API key: $PRESTASHOP_API_KEY, or the fixed local-only dev key below.
#
# Other versions, or several shops side by side, via environment variables:
#   PS_VERSION=9.2.1 SHOP_PORT=8090 MYSQL_PORT=3390 dev/shop.sh up
#   PS_VERSION      prestashop/prestashop image tag (default 8.2.9)
#   MYSQL_VERSION   mysql image tag (default 5.7)
#   SHOP_PORT       shop port on 127.0.0.1 (default 8080)
#   MYSQL_PORT      MySQL port on 127.0.0.1 (default 3307)
#   ADMIN_FOLDER    back-office folder (default adminABACATE; admin-dev on 9.x, whose
#                   installer only accepts that name)
# Each PS_VERSION gets its own Compose project, so different versions do not collide.
set -euo pipefail

cd "$(dirname "$0")"
export PS_VERSION="${PS_VERSION:-8.2.9}" MYSQL_VERSION="${MYSQL_VERSION:-5.7}"
export SHOP_PORT="${SHOP_PORT:-8080}" MYSQL_PORT="${MYSQL_PORT:-3307}"
case "$PS_VERSION" in
  9.*) default_admin="admin-dev" ;;
  *)   default_admin="adminABACATE" ;;
esac
export ADMIN_FOLDER="${ADMIN_FOLDER:-$default_admin}"
PROJECT="prestajava-ps-${PS_VERSION//./-}"
COMPOSE=(docker compose -p "$PROJECT" -f docker-compose.yml)
URL="http://localhost:$SHOP_PORT"
KEY="${PRESTASHOP_API_KEY:-WWRRRXXRJSDLSTZ3751CLC4SNABIWRU4}"

api_status() {
  curl -s -o /dev/null -w '%{http_code}' -u "$KEY:" "$URL/api/" || true
}

case "${1:-}" in
  up)
    "${COMPOSE[@]}" up -d
    echo "Waiting for PrestaShop to install itself..."
    restarted=no
    for _ in $(seq 1 120); do
      if [ -z "$("${COMPOSE[@]}" ps -q --status running prestashop)" ]; then
        # PrestaShop 9's installer deletes install/ itself, so the image's own cleanup fails
        # and the container exits once right after a successful install: start it again.
        if [ "$restarted" = no ] && "${COMPOSE[@]}" logs prestashop 2>&1 | grep -qi "installation successful"; then
          echo "Installation finished but the container exited; starting it again."
          "${COMPOSE[@]}" start prestashop >/dev/null
          restarted=yes
          sleep 5
          continue
        fi
        echo "The PrestaShop container stopped during installation:" >&2
        "${COMPOSE[@]}" logs --tail 30 prestashop >&2
        exit 1
      fi
      if "${COMPOSE[@]}" exec -T prestashop test -f /var/www/html/app/config/parameters.php 2>/dev/null \
         && [ "$(curl -s -o /dev/null -w '%{http_code}' "$URL/")" = "200" ]; then
        break
      fi
      sleep 5
    done
    "${COMPOSE[@]}" cp enable-webservice.php prestashop:/tmp/enable-webservice.php
    "${COMPOSE[@]}" exec -T prestashop php /tmp/enable-webservice.php "$KEY" "localhost:$SHOP_PORT"
    status="$(api_status)"
    if [ "$status" != "200" ]; then
      echo "API check failed: GET $URL/api/ returned HTTP $status" >&2
      exit 1
    fi
    echo "Ready: PrestaShop $PS_VERSION at $URL/api/ (key $KEY)"
    ;;
  status)
    echo "GET $URL/api/ -> HTTP $(api_status)"
    ;;
  logs)
    "${COMPOSE[@]}" logs --tail 200
    ;;
  down)
    "${COMPOSE[@]}" down -v
    ;;
  *)
    echo "usage: $0 up|status|logs|down" >&2
    exit 2
    ;;
esac
