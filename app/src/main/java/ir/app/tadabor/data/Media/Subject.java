package ir.app.tadabor.data.Media;

import org.json.JSONException;
import org.json.JSONObject;

import ir.app.tadabor.API.UrlList.UrlService;

public class Subject
{
    private int ID;
    private String Name;
    private String Avatar;
    private boolean ISGold;

    public Subject(int ID, String name, String avatar, boolean ISGold) {
        this.ID = ID;
        Name = name;
        Avatar = avatar;
        this.ISGold = ISGold;
    }

    public Subject(JSONObject jsonObject) throws JSONException
    {
        this.ID = jsonObject.getInt("id");
        this.Name = jsonObject.getString("name");

        if(jsonObject.has("idMedia"))
            this.Avatar = UrlService.Image.toString()+jsonObject.getString("idMedia");

        this.ISGold = jsonObject.getBoolean("isgolden");
    }

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public String getAvatar() {
        return Avatar;
    }

    public void setAvatar(String avatar) {
        Avatar = avatar;
    }

    public boolean isISGold() {
        return ISGold;
    }

    public void setISGold(boolean ISGold) {
        this.ISGold = ISGold;
    }
}
