package ir.app.tadabor.API.Service.Person;

import ir.app.tadabor.API.UrlList.UrlService;

public enum URLPerson
{
    GetPerson("Person/Get");
    private final String roleName;
    URLPerson(String roleName) {
        this.roleName = roleName;
    }

    @Override
    public String toString() {
        return UrlService.Server.toString()+UrlService.UserManagement.toString()+roleName;
    }
}
