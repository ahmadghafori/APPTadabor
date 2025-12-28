package ir.app.tadabor.API.Service.Cermany;

import ir.app.tadabor.API.UrlList.UrlService;

public enum URLCermany
{
    CermanyList("Cermony/CermonyList"),
    CermanyDetails("Cermony/GetDetailsByID"),
    StorySeen("CermonyStoryView/Insert"),
    CermanySaveList("CermonySave/GetByIdUser"),
    CermanyLike("CermonyLike/Insert"),
    CermanySave("CermonySave/Insert"),
    CermanyLikeDelete("CermonyLike/Delete?ID="),
    CermanySaveDelete("CermonySave/Delete?ID="),
    CermanySliderList("MediaCermony/MediaCermonySlider"),
    CermanyStory("Cermony/StoryList");

    private final String roleName;
    URLCermany(String roleName) {
        this.roleName = roleName;
    }

    @Override
    public String toString() {
        return UrlService.Server.toString()+UrlService.Cermany.toString()+roleName;
    }
}
