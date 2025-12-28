package ir.app.tadabor.data.Media;

import org.json.JSONException;
import org.json.JSONObject;

import ir.app.tadabor.API.UrlList.UrlService;

public class Person
{
    private int ID;
    private String Name;
    private String Type;
    private String Avatar;
    private boolean ISGold;

    public Person(int ID, String name, String type, String avatar, boolean ISGold) {
        this.ID = ID;
        Name = name;
        Type = type;
        Avatar = avatar;
        this.ISGold = ISGold;
    }

    public Person(JSONObject jsonObject) throws JSONException
    {
        JSONObject per = jsonObject.getJSONObject("person");


        this.Name = per.getString("name") + " " + per.getString("family");

        if(per.has("avatar"))
            this.Avatar = per.getString("avatar");

        this.Type = "";
        this.ID = jsonObject.getInt("id");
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

    public String getType() {
        return Type;
    }

    public void setType(String type) {
        Type = type;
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
