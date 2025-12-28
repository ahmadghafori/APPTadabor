package ir.app.tadabor.API.Service.CallOfTheDay;

import ir.app.tadabor.API.UrlList.UrlService;

public enum URLCallOfTheDay
{
    GetDaily("/CallOfTheDay/GetDaily?UserID=");

    private final String roleName;
    URLCallOfTheDay(String roleName) {
        this.roleName = roleName;
    }

    @Override
    public String toString() {
        return UrlService.Server.toString()+UrlService.UserManagement.toString()+roleName;
    }
}
