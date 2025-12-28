package ir.app.tadabor.data.Media;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.Serializable;

import ir.app.tadabor.API.UrlList.UrlService;

public class Media implements Serializable
{
    private long ID;
    private String Name;
    private String Singer;
    private String Avatar;
    private boolean ISVideo;
    private boolean ISMusic;
    private boolean ISNew;
    private boolean ISSuggestion;

    private boolean ISLike;
    private boolean ISSave;
    private long IDFile;
    private int ViewCount;

    public Media(JSONObject jsonObject) throws JSONException
    {
        this.ID = jsonObject.getLong("id");
        this.Name = jsonObject.getString("name");
        this.ISNew = true;
        this.ISSuggestion = jsonObject.getBoolean("isexplorer");
        this.IDFile = jsonObject.getLong("idMediaFile");
        this.ViewCount = jsonObject.getInt("viewCount");

        if(jsonObject.has("idMediaAvatar"))
            this.Avatar = UrlService.Image.toString()+jsonObject.getString("idMediaAvatar");

        if(jsonObject.has("person") && !jsonObject.isNull("person"))
        {
            JSONObject person = jsonObject.getJSONObject("person");
            if(person.has("name") && person.has("family"))
            {
                this.Singer = person.getString("name") + " " + person.getString("family");
            }
        }

        JSONObject profile = jsonObject.getJSONObject("userProfiler");
        this.ISLike = profile.getBoolean("islike");
        this.ISSave = profile.getBoolean("issave");
    }

    public boolean getISLike() {
        return ISLike;
    }
    public void setISLike(boolean ISLike) {
        this.ISLike = ISLike;
    }

    //========================================================================

    public boolean getISSave() {
        return ISSave;
    }
    public void setISSave(boolean ISSave) {
        this.ISSave = ISSave;
    }

    //========================================================================

    public long getIDFile() {return IDFile;}
    public void setIDFile(long IDFile) {
        this.IDFile = IDFile;
    }

    //========================================================================

    public int getViewCount() {
        return ViewCount;
    }
    public void setViewCount(int ViewCount) {
        this.ViewCount = ViewCount;
    }

    //========================================================================

    public long getID() {
        return ID;
    }

    public void setID(long ID) {
        this.ID = ID;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public String getSinger() {
        return Singer;
    }

    public void setSinger(String singer) {
        Singer = singer;
    }

    public String getAvatar() {
        return Avatar;
    }

    public void setAvatar(String avatar) {
        Avatar = avatar;
    }

    public boolean isISVideo() {
        return ISVideo;
    }

    public void setISVideo(boolean ISVideo) {
        this.ISVideo = ISVideo;
    }

    public boolean isISMusic() {
        return ISMusic;
    }

    public void setISMusic(boolean ISMusic) {
        this.ISMusic = ISMusic;
    }

    public boolean isISNew() {
        return ISNew;
    }

    public void setISNew(boolean ISNew) {
        this.ISNew = ISNew;
    }

    public boolean isISSuggestion() {
        return ISSuggestion;
    }

    public void setISSuggestion(boolean ISSuggestion) {
        this.ISSuggestion = ISSuggestion;
    }
}
