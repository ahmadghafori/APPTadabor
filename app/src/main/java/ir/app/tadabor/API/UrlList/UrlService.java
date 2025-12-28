package ir.app.tadabor.API.UrlList;

public enum UrlService
{

    //http://46.100.167.20:81
    //https://api.tadaborzendegi.ir
    Share("https://api.tadaborzendegi.ir/Webpage/RedirectShareApp.html"),
    Image("https://api.tadaborzendegi.ir/mediaapi/api/File/DownloadFile?IDMedia="),

    AudioFull("https://api.tadaborzendegi.ir/mediaapi/api/File/DownloadFile?IDMedia="),
    Server("https://api.tadaborzendegi.ir/"),

    //====================================================================

    Cermany("Cermonyapi/"),
    User("userapi/"),
    Studio("studioapi/"),
    UserManagement("usermanagement/"),
    Payment("paymentapi/"),
    Charity("charityapi/"),
    Media("mediaapi/"),
    Player("playerapi/"),
    Book("bookapi/");


    private final String roleName;
    UrlService(String roleName) {
        this.roleName = roleName;
    }

    @Override
    public String toString() {
        return roleName;
    }
}
