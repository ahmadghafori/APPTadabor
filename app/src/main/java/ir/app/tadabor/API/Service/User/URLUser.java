package ir.app.tadabor.API.Service.User;

import ir.app.tadabor.API.UrlList.UrlService;

public enum URLUser
{
    Login("Login/LoginPhone"),
    Register("Login/Register"),
    CreateSession("Login/CreateSession"),
    LoginCode("Login/LoginPhoneAcept");
    private final String roleName;
    URLUser(String roleName) {
        this.roleName = roleName;
    }

    @Override
    public String toString() {
        return UrlService.Server.toString()+UrlService.UserManagement.toString()+roleName;
    }
}
