package com.esposte.prestajava.entities;

import com.esposte.prestajava.core.PSEntity;
import com.esposte.prestajava.core.XmlHelper;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * Generated entity for the PrestaShop 'guests' resource.
 * Tested against PrestaShop 8.x. Re-generate with prestajava-codegen if the schema changes.
 */
public class Guest implements PSEntity {

    private Integer id;
    private Integer idCustomer;
    private Integer idOperatingSystem;
    private Integer idWebBrowser;
    private String javascript;
    private String screenResolutionX;
    private String screenResolutionY;
    private String screenColor;
    private String sunJava;
    private String adobeFlash;
    private String adobeDirector;
    private String appleQuicktime;
    private String realPlayer;
    private String windowsMedia;
    private String acceptLanguage;
    private String mobileTheme;

    @Override
    public String resourceName() { return "guests"; }

    @Override
    public Integer getId() { return id; }

    @Override
    public void setId(Integer id) { this.id = id; }

    @Override
    public Element toXml(Document doc) {
        Element el = doc.createElement("guest");
        XmlHelper.writeInt(el, "id", id);
        XmlHelper.writeInt(el, "id_customer", idCustomer);
        XmlHelper.writeInt(el, "id_operating_system", idOperatingSystem);
        XmlHelper.writeInt(el, "id_web_browser", idWebBrowser);
        XmlHelper.writeString(el, "javascript", javascript);
        XmlHelper.writeString(el, "screen_resolution_x", screenResolutionX);
        XmlHelper.writeString(el, "screen_resolution_y", screenResolutionY);
        XmlHelper.writeString(el, "screen_color", screenColor);
        XmlHelper.writeString(el, "sun_java", sunJava);
        XmlHelper.writeString(el, "adobe_flash", adobeFlash);
        XmlHelper.writeString(el, "adobe_director", adobeDirector);
        XmlHelper.writeString(el, "apple_quicktime", appleQuicktime);
        XmlHelper.writeString(el, "real_player", realPlayer);
        XmlHelper.writeString(el, "windows_media", windowsMedia);
        XmlHelper.writeString(el, "accept_language", acceptLanguage);
        XmlHelper.writeString(el, "mobile_theme", mobileTheme);
        return el;
    }

    @Override
    public void fromXml(Element el) {
        this.id = XmlHelper.readInt(el, "id");
        this.idCustomer = XmlHelper.readInt(el, "id_customer");
        this.idOperatingSystem = XmlHelper.readInt(el, "id_operating_system");
        this.idWebBrowser = XmlHelper.readInt(el, "id_web_browser");
        this.javascript = XmlHelper.readString(el, "javascript");
        this.screenResolutionX = XmlHelper.readString(el, "screen_resolution_x");
        this.screenResolutionY = XmlHelper.readString(el, "screen_resolution_y");
        this.screenColor = XmlHelper.readString(el, "screen_color");
        this.sunJava = XmlHelper.readString(el, "sun_java");
        this.adobeFlash = XmlHelper.readString(el, "adobe_flash");
        this.adobeDirector = XmlHelper.readString(el, "adobe_director");
        this.appleQuicktime = XmlHelper.readString(el, "apple_quicktime");
        this.realPlayer = XmlHelper.readString(el, "real_player");
        this.windowsMedia = XmlHelper.readString(el, "windows_media");
        this.acceptLanguage = XmlHelper.readString(el, "accept_language");
        this.mobileTheme = XmlHelper.readString(el, "mobile_theme");
    }

    /**
     * Validates required fields and max-size constraints before sending to the API.
     * @throws IllegalStateException if validation fails
     */
    public void validate() {
        if (acceptLanguage != null && acceptLanguage.length() > 8) throw new IllegalStateException("'accept_language' exceeds max length of 8");
    }

    public Integer getIdCustomer() { return idCustomer; }

    public void setIdCustomer(Integer idCustomer) { this.idCustomer = idCustomer; }

    public Integer getIdOperatingSystem() { return idOperatingSystem; }

    public void setIdOperatingSystem(Integer idOperatingSystem) { this.idOperatingSystem = idOperatingSystem; }

    public Integer getIdWebBrowser() { return idWebBrowser; }

    public void setIdWebBrowser(Integer idWebBrowser) { this.idWebBrowser = idWebBrowser; }

    public String getJavascript() { return javascript; }

    public void setJavascript(String javascript) { this.javascript = javascript; }

    public String getScreenResolutionX() { return screenResolutionX; }

    public void setScreenResolutionX(String screenResolutionX) { this.screenResolutionX = screenResolutionX; }

    public String getScreenResolutionY() { return screenResolutionY; }

    public void setScreenResolutionY(String screenResolutionY) { this.screenResolutionY = screenResolutionY; }

    public String getScreenColor() { return screenColor; }

    public void setScreenColor(String screenColor) { this.screenColor = screenColor; }

    public String getSunJava() { return sunJava; }

    public void setSunJava(String sunJava) { this.sunJava = sunJava; }

    public String getAdobeFlash() { return adobeFlash; }

    public void setAdobeFlash(String adobeFlash) { this.adobeFlash = adobeFlash; }

    public String getAdobeDirector() { return adobeDirector; }

    public void setAdobeDirector(String adobeDirector) { this.adobeDirector = adobeDirector; }

    public String getAppleQuicktime() { return appleQuicktime; }

    public void setAppleQuicktime(String appleQuicktime) { this.appleQuicktime = appleQuicktime; }

    public String getRealPlayer() { return realPlayer; }

    public void setRealPlayer(String realPlayer) { this.realPlayer = realPlayer; }

    public String getWindowsMedia() { return windowsMedia; }

    public void setWindowsMedia(String windowsMedia) { this.windowsMedia = windowsMedia; }

    public String getAcceptLanguage() { return acceptLanguage; }

    public void setAcceptLanguage(String acceptLanguage) { this.acceptLanguage = acceptLanguage; }

    public String getMobileTheme() { return mobileTheme; }

    public void setMobileTheme(String mobileTheme) { this.mobileTheme = mobileTheme; }

}
