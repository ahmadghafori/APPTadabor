package ir.app.tadabor.API.Service.Update;

import ir.app.tadabor.API.UrlList.UrlService;

public enum URLUpdate
{
    GetLastUpdate("Update/GetLastUpdate");
    private final String roleName;
    URLUpdate(String roleName) {
        this.roleName = roleName;
    }

    @Override
    public String toString() {
        return UrlService.Server.toString()+UrlService.UserManagement.toString()+roleName;
    }
}
