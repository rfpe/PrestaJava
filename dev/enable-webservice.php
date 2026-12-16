<?php
// Run inside the PrestaShop container (see shop.sh). Idempotent.
// Enables the WebService API and gives the key in $argv[1] every method on every resource.
$_SERVER['REQUEST_METHOD'] = 'GET';
$_SERVER['HTTP_HOST'] = $argv[2] ?? 'localhost:8080';
$_SERVER['REQUEST_URI'] = '/';
require '/var/www/html/config/config.inc.php';
// WebserviceKey::add() logs the change under the current employee; use the admin (id 1)
Context::getContext()->employee = new Employee(1);

$key = $argv[1];
Configuration::updateValue('PS_WEBSERVICE', 1);

$id = (int) Db::getInstance()->getValue('SELECT id_webservice_account FROM ' . _DB_PREFIX_
    . 'webservice_account WHERE `key` = "' . pSQL($key) . '"');
if (!$id) {
    $account = new WebserviceKey();
    $account->key = $key;
    $account->description = 'PrestaJava dev';
    $account->active = 1;
    $account->add();
    $id = (int) $account->id;
}

$permissions = [];
foreach (array_keys(WebserviceRequest::getResources()) as $resource) {
    foreach (['GET', 'POST', 'PUT', 'PATCH', 'DELETE', 'HEAD'] as $method) {
        $permissions[$resource][$method] = 1;
    }
}
WebserviceKey::setPermissionForAccount($id, $permissions);
echo "WebService enabled, key account #$id with " . count($permissions) . " resources\n";
