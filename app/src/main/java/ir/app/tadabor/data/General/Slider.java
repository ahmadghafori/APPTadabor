package ir.app.tadabor.data.General;

import org.json.JSONException;
import org.json.JSONObject;

import ir.app.tadabor.API.UrlList.UrlService;

public class Slider
{
    private int ID;
    private String Image;
    private String Title;
    private  String Description;

    public Slider(int ID, String image, String title, String description) {
        this.ID = ID;
        Image = image;
        Title = title;
        Description = description;
    }

    public Slider(JSONObject jsonObject) throws JSONException
    {
        this.ID = jsonObject.getInt("id");

        if(jsonObject.has("title") && !jsonObject.isNull("title"))
            this.Title = jsonObject.getString("title");

        if(jsonObject.has("description") && !jsonObject.isNull("description"))
            this.Description = jsonObject.getString("description");

        this.Image = UrlService.Image.toString() + jsonObject.getLong("idMedia");
    }

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public String getImage() {
        return Image;
    }

    public void setImage(String image) {
        Image = image;
    }

    public String getTitle() {
        return Title;
    }

    public void setTitle(String title) {
        Title = title;
    }

    public String getDescription() {
        return Description;
    }

    public void setDescription(String description) {
        Description = description;
    }
}
