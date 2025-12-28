package ir.app.tadabor.API.Service.Calender;

import ir.app.tadabor.API.UrlList.UrlService;

public enum URLCalender
{
    Hadis("Calender/GetHadis"),
    Event("Calender/GetEvent"),;
    private final String roleName;
    URLCalender(String roleName) {
        this.roleName = roleName;
    }

    @Override
    public String toString() {
        return UrlService.Server.toString()+UrlService.UserManagement.toString()+roleName;
    }
}
