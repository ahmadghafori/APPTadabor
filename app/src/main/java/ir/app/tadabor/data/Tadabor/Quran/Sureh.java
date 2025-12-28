package ir.app.tadabor.data.Tadabor.Quran;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

import ir.app.tadabor.API.Service.Book.APIBook;
import ir.app.tadabor.data.Pipline;

public class Sureh
{
    private long ID;
    private int Number;
    private String Name;
    private String Arabic_Name;
    private String English_Name;
    private String Persian_Name;
    private String Finglish_Name;
    private int Ayeh_Count;
    private boolean ISseen;
    private boolean ISFavourite;
    private boolean ISSave;
    private String VideoLink;
    private SurehLoc Loc;
    private long IDVideo;
    private APIBook api =new APIBook();
    public Sureh(long ID, int number, String name, String arabic_Name, String english_Name, String persian_Name, String finglish_Name, int ayeh_Count, boolean ISseen, boolean ISFavourite, boolean ISSave,String VideoLink ,SurehLoc loc, ArrayList<Ayeh> listayeh) {
        this.ID = ID;
        Number = number;
        Name = name;
        Arabic_Name = arabic_Name;
        English_Name = english_Name;
        Persian_Name = persian_Name;
        Finglish_Name = finglish_Name;
        Ayeh_Count = ayeh_Count;
        this.ISseen = ISseen;
        this.ISFavourite = ISFavourite;
        this.ISSave = ISSave;
        this.VideoLink = VideoLink;
        Loc = loc;
    }

    public Sureh(JSONObject jsonObject) throws JSONException
    {
        this.ID = jsonObject.getLong("id");
        this.Number = jsonObject.getInt("index");
        this.Name = jsonObject.getString("name");

        this.Arabic_Name = jsonObject.getString("name");

        if(jsonObject.has("seasonTranslateInfo"))
        {
            JSONArray translate = jsonObject.getJSONArray("seasonTranslateInfo");
            if(translate.length()>0)
            {
                JSONObject trobject = translate.getJSONObject(0);
                this.English_Name = trobject.getString("description");
                this.Persian_Name = trobject.getString("name");
                this.Finglish_Name = trobject.getString("description");
            }
            else
            {
                this.English_Name = jsonObject.getString("name");
                this.Persian_Name = jsonObject.getString("name");
                this.Finglish_Name = jsonObject.getString("name");
            }
        }
        else
        {
            this.English_Name = jsonObject.getString("name");
            this.Persian_Name = jsonObject.getString("name");
            this.Finglish_Name = jsonObject.getString("name");
        }

        if(jsonObject.has("sentenceCount")) {
            this.Ayeh_Count = jsonObject.getInt("sentenceCount");
        }

        this.ISseen = jsonObject.getBoolean("seasonSeen");

        this.ISFavourite = jsonObject.getBoolean("seasonFavorite");
        this.ISSave = jsonObject.getBoolean("seasonArchive");

        if(jsonObject.has("mediaSeason"))
        {
            JSONArray videojs=jsonObject.getJSONArray("mediaSeason");
            if(videojs.length()>0)
            {
                this.IDVideo = videojs.getJSONObject(0).getLong("idmedia");
            }
            else {
                this.IDVideo = 0;
            }
        }

        if(jsonObject.has("informationSeasonDTO"))
        {
            JSONArray info=jsonObject.getJSONArray("informationSeasonDTO");
            if(info.length()>0)
            {
                JSONObject infoloc = info.getJSONObject(0);

                int ID = infoloc.getInt("id");
                String NameLoc = infoloc.getString("value");
                String persianloc = NameLoc.equals("makkah") ? "مکی" : NameLoc.equals("madinah") ? "مدینه" : NameLoc;
                String englishloc = NameLoc;
                String arabicloc = NameLoc.equals("makkah") ? "المكرمة" : NameLoc.equals("madinah") ? "المدينة" : NameLoc;
                this.Loc = new SurehLoc(ID,NameLoc,persianloc,englishloc,arabicloc);
            }
        }
    }

    public long getID() {
        return ID;
    }

    public void setID(long ID) {
        this.ID = ID;
    }

    public int getNumber() {
        return Number;
    }

    public void setNumber(int number) {
        Number = number;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public long getVideo()
    {
        return this.IDVideo;
    }

    public String getArabic_Name() {
        return Arabic_Name;
    }

    public void setArabic_Name(String arabic_Name) {
        Arabic_Name = arabic_Name;
    }

    public String getEnglish_Name() {
        return English_Name;
    }

    public void setEnglish_Name(String english_Name) {
        English_Name = english_Name;
    }

    public String getPersian_Name() {
        return Persian_Name;
    }

    public void setPersian_Name(String persian_Name) {
        Persian_Name = persian_Name;
    }

    public String getFinglish_Name() {
        return Finglish_Name;
    }

    public void setFinglish_Name(String finglish_Name) {
        Finglish_Name = finglish_Name;
    }

    public int getAyeh_Count() {
        return Ayeh_Count;
    }

    public void setAyeh_Count(int ayeh_Count)
    {
        Ayeh_Count = ayeh_Count;
    }

    public boolean isISseen()
    {
        return ISseen;
    }

    public void setISseen(boolean ISseen)
    {
        api.ChangeAtrSureh(Long.parseLong(Pipline.UserID),this.ID,ISseen,3);
        this.ISseen = ISseen;
    }

    public boolean isISFavourite() {
        return ISFavourite;
    }

    public void setISFavourite(boolean ISFavourite) {
        api.ChangeAtrSureh(Long.parseLong(Pipline.UserID),this.ID,ISFavourite,1);
        this.ISFavourite = ISFavourite;
    }

    public boolean isISSave() {
        return ISSave;
    }

    public void setISSave(boolean ISSave) {
        api.ChangeAtrSureh(Long.parseLong(Pipline.UserID),this.ID,ISSave,2);
        this.ISSave = ISSave;
    }

    public String getVideioLink() {
        return VideoLink;
    }
    public void setVideoLink(String VideoLink) {
        this.VideoLink = VideoLink;
    }

    public SurehLoc getLoc() {
        return Loc;
    }

    public void setLoc(SurehLoc loc) {
        Loc = loc;
    }
}
