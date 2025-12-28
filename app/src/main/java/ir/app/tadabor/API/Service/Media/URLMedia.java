package ir.app.tadabor.API.Service.Media;

import ir.app.tadabor.API.UrlList.UrlService;

public enum URLMedia
{
    GetMedia("/api/v1/Media/Get"),
    GetMediaPart("/api/v1/ParticleMediaControlle/Get");
    private final String roleName;
    URLMedia(String roleName) {
        this.roleName = roleName;
    }

    @Override
    public String toString() {
        return UrlService.Server.toString()+UrlService.Media.toString()+roleName;
    }
}
