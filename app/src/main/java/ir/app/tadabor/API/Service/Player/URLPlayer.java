package ir.app.tadabor.API.Service.Player;

import ir.app.tadabor.API.UrlList.UrlService;

public enum URLPlayer
{
    GetExplorer("File/GetLast"),
    GetAllFolder("Folder/GetAll"),
    GetAllArtist("Artist/GetAll");
    private final String roleName;
    URLPlayer(String roleName) {
        this.roleName = roleName;
    }

    @Override
    public String toString() {
        return UrlService.Server.toString()+UrlService.Player.toString()+roleName;
    }
}
