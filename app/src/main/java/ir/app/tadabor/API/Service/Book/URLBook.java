package ir.app.tadabor.API.Service.Book;

import ir.app.tadabor.API.UrlList.UrlService;

public enum URLBook
{
    Booklist("Book/ActiveReport"),
    RezervPuesh("Convention/Reservation"),
    RezervPueshCheck("Convention/Get"),
    UserRead("Convention/UserRead"),
    SurehListReport("Season/SeasonReport"),
    SurehFavorit("UserSeason/UpdateIsFavorit"),
    SurehSeen("UserSeason/UpdateIsSeen"),
    SurehArchive("UserSeason/UpdateIsArchive"),
    AyehFavorit("UserSentence/UpdateIsFavorit"),
    AyehArchive("UserSentence/UpdateIsArchive"),
    AyehListReport("Sentence/GetByIdSeason"),
    AyehList("Season/SeasonInquiry"),
    SurehList("Season/GetByIdBook");

    private final String roleName;
    URLBook(String roleName) { this.roleName = roleName; }
    @Override
    public String toString() { return UrlService.Server.toString()+UrlService.Book.toString()+roleName;}
}
