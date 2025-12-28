package ir.app.tadabor.data.Cermany;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

import ir.app.tadabor.API.UrlList.UrlService;

public class CermanySlider
{
    private int ID;
    private String Image;
    private String Title;
    private  String Description;

    public CermanySlider(int ID, String image, String title, String description) {
        this.ID = ID;
        Image = image;
        Title = title;
        Description = description;
    }

    public CermanySlider(JSONObject jsonObject) throws JSONException
    {
        this.ID = jsonObject.getInt("id");
        this.Title = jsonObject.getString("title");
        this.Description = jsonObject.getString("description");
        this.Image = jsonObject.getString("idmedia");
    }


    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public String getImage() {
        return UrlService.Image.toString()+Image;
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
