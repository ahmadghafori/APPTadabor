package ir.app.tadabor.API.Service.Stduio;

import ir.app.tadabor.API.UrlList.UrlService;

public enum URLStudio
{
    GetTopNuews("News/GetTopNuews"),
    GetAllCampaign("Campaign/GetAll");
    private final String roleName;
    URLStudio(String roleName) {
        this.roleName = roleName;
    }

    @Override
    public String toString() {
        return UrlService.Server.toString()+UrlService.Studio.toString()+roleName;
    }
}
