package ir.app.tadabor.data.Handsel;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import ir.app.tadabor.API.UrlList.UrlService;

public class Handsel
{
    private int ID;
    private String Name;
    private String Avatar;
    private double Price;
    private int Type;

    public Handsel(int ID, String name, String avatar) {
        this.ID = ID;
        Name = name;
        Avatar = UrlService.Image.toString()+avatar;
        Price = 0;
    }

    public Handsel(JSONObject jsonObject) throws JSONException {
        this.ID = jsonObject.getInt("id");
        this.Name = jsonObject.getString("name");
        this.Type = jsonObject.getInt("idCharityType");

        if(jsonObject.has("mediacharity") && !jsonObject.isNull("mediacharity"))
        {
            JSONArray media = jsonObject.getJSONArray("mediacharity");
            if(media.length()>0)
            {
                this.Avatar = UrlService.Image.toString()+media.getJSONObject(0).getLong("idMedia");
            }
        }

        //if(jsonObject.has("priceDefaults") && !jsonObject.isNull("priceDefaults"))
          //  this.Price = jsonObject.getDouble("price");
    }

    public long getID() {
        return ID;
    }

    public double getPrice() {
        return Price;
    }

    public void setPrice(double Price) {
        this.Price = Price;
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

    public int getType() {
        return Type;
    }
}
