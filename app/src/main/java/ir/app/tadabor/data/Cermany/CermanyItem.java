package ir.app.tadabor.data.Cermany;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

import ir.app.tadabor.API.Service.Cermany.MediaCermonyType;
import ir.app.tadabor.API.UrlList.UrlService;

public class CermanyItem
{
    private  int ID;
    private  String Title;
    private  String Description;
    private  String Startdate;
    private  String StartTime;
    private  boolean Favorite;
    private  boolean Archive;
    private  boolean Commingsoon;
    private  boolean Live;
    private  String Image;
    private long ImageID;

    private String RegisterLink;
    private int RegisterType;
    private ArrayList<CermanyListPerson> Personlist;

    public CermanyItem(int ID, String title, String description, String startdate, String startTime, boolean favorite, boolean archive, boolean commingsoon, boolean live, String image, ArrayList<CermanyListPerson> personlist) {
        this.ID = ID;
        Title = title;
        Description = description;
        Startdate = startdate;
        StartTime = startTime;
        Favorite = favorite;
        Archive = archive;
        Commingsoon = commingsoon;
        Image = image;
        Live = live;
        Personlist = personlist;
    }

    public CermanyItem(JSONObject jsonObject,boolean Live,boolean Commingsoon) throws JSONException
    {
        this.ID = jsonObject.getInt("id");
        this.Title = jsonObject.getString("name");
        this.Description = jsonObject.getString("description");
        this.Startdate = jsonObject.getString("satrtDate_Shamsi");
        this.StartTime = jsonObject.getString("startTime_Shamsi");
        this.Favorite = jsonObject.getBoolean("cermonyLike");
        this.Archive = jsonObject.getBoolean("cermonySave");

        this.Live = Live;
        this.Commingsoon = Commingsoon;

        if(jsonObject.has("RegisterType")) {
            this.RegisterType = jsonObject.getInt("RegisterType");
            this.RegisterLink = jsonObject.getString("RegisterLink");
        }
        else
        {
            RegisterLink = "https://elms.tadaborzendegi.ir/";
            this.RegisterType = 1;
        }

        JSONArray mediaCeremoniesArray = jsonObject.getJSONArray("mediaCermonies");
        if(mediaCeremoniesArray.length()>0)
        {
           for (int i=0;i<mediaCeremoniesArray.length();i++)
           {
               JSONObject IMG = mediaCeremoniesArray.getJSONObject(i);
               if(IMG.getInt("idmediaCermonyType") == MediaCermonyType.Poster.toInt())
               {
                   if(IMG.getString("idmedia").toLowerCase()!="null" && IMG.getString("idmedia").length()>0)
                   {
                       this.Image = UrlService.Image.toString() + IMG.getString("idmedia");
                       this.ImageID = Long.parseLong(IMG.getString("idmedia"));
                   }
                   break;
               }
           }
        }

        this.Personlist = new ArrayList<CermanyListPerson>();
        JSONArray ceremonyAgentsArray = jsonObject.getJSONArray("cermonyAgents");
        for (int i = 0; i < ceremonyAgentsArray.length(); i++) {
            this.Personlist.add(new CermanyListPerson(ceremonyAgentsArray.getJSONObject(i)));
        }
    }

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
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

    public long getImageID() {
        return ImageID;
    }

    public void setDescription(String description) {
        Description = description;
    }

    public String getStartdate() {
        return Startdate;
    }

    public void setStartdate(String startdate) {
        Startdate = startdate;
    }

    public String getStartTime() {
        return StartTime;
    }

    public String getRegisterLink() {
        return RegisterLink;
    }

    public void setStartTime(String startTime) {
        StartTime = startTime;
    }

    public boolean isFavorite() {
        return Favorite;
    }

    public void setFavorite(boolean favorite) {
        Favorite = favorite;
    }

    public boolean isRegister()
    {
        switch (RegisterType)
        {
            case 1:
                return true;
            case 2:
                return false;
            case 3:
                return false;
            default:
                return false;
        }
    }

    public boolean isArchive() {
        return Archive;
    }

    public void setArchive(boolean archive) {
        Archive = archive;
    }

    public boolean isCommingsoon() {
        return Commingsoon;
    }

    public void setCommingsoon(boolean commingsoon) {
        Commingsoon = commingsoon;
    }

    public String getImage() {
        return Image;
    }

    public void setImage(String image) {
        Image = image;
    }

    public boolean isLive() {
        return Live;
    }

    public void setLive(boolean live) {
        Live = live;
    }

    public ArrayList<CermanyListPerson> getPersonList() {
        return Personlist;
    }

    public void setPersonLIst(ArrayList<CermanyListPerson> personlist) {
        Personlist = personlist;
    }
}
