package ir.app.tadabor.API.Service.Cermany;

import ir.app.tadabor.API.UrlList.UrlService;

public enum MediaCermonyType
{
    Poster("1"),
    Video("3"),
    Story("4");

    private final String roleName;
    MediaCermonyType(String roleName) {
        this.roleName = roleName;
    }

    @Override
    public String toString() {
        return roleName;
    }

    public int toInt() {
        return Integer.parseInt(roleName);
    }
}
