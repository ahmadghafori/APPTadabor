package ir.app.tadabor.data.Tadabor.Quran;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

import ir.app.tadabor.API.UrlList.UrlService;

public class Audio
{
    private long ID;
    private long Link;
    private String Type;
    private int AduioTime;
    private ArrayList<AudioAyeh> Ayeh;

    public Audio(long ID, long link, String type, int aduioTime, ArrayList<AudioAyeh> ayeh) {
        this.ID = ID;
        Link = link;
        Type = type;
        AduioTime = aduioTime;
        Ayeh = ayeh;
    }

    public Audio(JSONObject object) throws JSONException
    {
        this.ID = object.getInt("id");
        this.Link =  object.getInt("idmedia");
        this.Type = "";
        this.AduioTime = object.getInt("totalTime");

        if(object.has("audioSentences"))
        {
            this.Ayeh = new ArrayList<>();
            JSONArray arrayayeh = object.getJSONArray("audioSentences");
            if(arrayayeh.length()>0)
            {
                for (int i=0;i<arrayayeh.length();i++)
                {
                    this.Ayeh.add(new AudioAyeh(arrayayeh.getJSONObject(i)));
                }
            }
        }
    }

    public long getID() {
        return ID;
    }

    public void setID(long ID) {
        this.ID = ID;
    }

    public long getLink() {
        return Link;
    }

    public String LinkAduio(){
        return  UrlService.AudioFull .toString() + Long.toString(Link);
    }

    public void setLink(long link) {
        Link = link;
    }

    public String getType() {
        return Type;
    }

    public void setType(String type) {
        Type = type;
    }

    public int getAduioTime() {
        return AduioTime;
    }

    public void setAduioTime(int aduioTime) {
        AduioTime = aduioTime;
    }

    public ArrayList<AudioAyeh> getAyeh() {
        return Ayeh;
    }

    public void setAyeh(ArrayList<AudioAyeh> ayeh) {
        Ayeh = ayeh;
    }
}
