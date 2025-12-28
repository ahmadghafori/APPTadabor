package ir.app.tadabor.API.Service.Charity;

import ir.app.tadabor.API.UrlList.UrlService;
public enum URLCharity
{
    CharityList("Charity/GetAllActive"),
    CharityRandom("Charity/RandomCharity");
    private final String roleName;
    URLCharity(String roleName) {
        this.roleName = roleName;
    }

    @Override
    public String toString() {
        return UrlService.Server.toString()+UrlService.Charity.toString()+roleName;
    }
}
