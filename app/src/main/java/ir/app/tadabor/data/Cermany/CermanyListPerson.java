package ir.app.tadabor.data.Cermany;

import org.json.JSONException;
import org.json.JSONObject;

import ir.app.tadabor.API.Service.Cermany.URLCermany;
import ir.app.tadabor.API.UrlList.UrlService;

public class CermanyListPerson
{
    private int ID;
    private String DisplayName;
    private String Position;
    private String Avatar;

    public CermanyListPerson(int ID, String displayName, String position, String avatar) {
        this.ID = ID;
        DisplayName = displayName;
        Position = position;
        Avatar = avatar;
    }

    public CermanyListPerson(JSONObject jsonObject) throws JSONException {
        this.ID = jsonObject.getInt("id");
        this.DisplayName = jsonObject.getString("personName");
        this.Position = jsonObject.getString("sideTitle");
        this.Avatar = UrlService.Image.toString()+ jsonObject.getString("avatar");
    }

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public String getDisplayName() {
        return DisplayName;
    }

    public void setDisplayName(String displayName) {
        DisplayName = displayName;
    }

    public String getPosition() {
        return Position;
    }

    public void setPosition(String position) {
        Position = position;
    }

    public String getAvatar() {
        return Avatar;
    }

    public void setAvatar(String avatar) {
        Avatar = avatar;
    }
}
