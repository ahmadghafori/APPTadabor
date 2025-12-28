package ir.app.tadabor.data.Studio;

import org.json.JSONException;
import org.json.JSONObject;

import ir.app.tadabor.API.UrlList.UrlService;

public class Campaign
{
    private int ID;
    private String Name;
    private boolean Status;
    private String BanerIdMedia;
    private String IconIdMedia;

    public Campaign(JSONObject jsonObject) throws JSONException
    {
        this.ID = jsonObject.getInt("id");
        this.Name = jsonObject.getString("name");
        this.Status = jsonObject.getBoolean("status");
        this.BanerIdMedia = UrlService.Image.toString()+ Long.toString(jsonObject.getLong("banerIdMedia"));
        this.IconIdMedia = UrlService.Image.toString()+ Long.toString(jsonObject.getLong("iconIdMedia"));
    }

    public  String GetBanerMedia() {return this.BanerIdMedia;}

}
