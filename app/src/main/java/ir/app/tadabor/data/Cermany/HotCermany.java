package ir.app.tadabor.data.Cermany;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

import ir.app.tadabor.API.Service.Media.APIMedia;
import ir.app.tadabor.API.UrlList.UrlService;
import ir.app.tadabor.data.Media.UploadFile;

public class HotCermany
{
    private int ID;
    private String Name;
    private String Avatar;
    private long IDAvatar;
    private String Date;
    private boolean Seen;
    private ArrayList<Story> StoryList;

    public HotCermany(int ID, String name, String avatar, String date, boolean seen, ArrayList<Story> storyList)
    {
        this.ID = ID;
        Name = name;
        Avatar = avatar;
        Date = date;
        Seen = seen;
        StoryList = storyList;
    }

    public HotCermany(JSONObject jsonObject) throws JSONException {
        this.ID = jsonObject.getInt("id");
        if(jsonObject.has("cermony"))
        {
            if(!jsonObject.isNull("cermony"))
            {
                JSONObject cermony = jsonObject.getJSONObject("cermony");
                JSONArray media = jsonObject.getJSONArray("media");

                this.ID = cermony.getInt("id");
                this.Name = cermony.getString("name");
                this.Date = cermony.getString("timeStart_Shamsi").split(" ")[0];
                this.Seen = false;

                if(media.length()>0)
                {
                    JSONObject M1 = media.getJSONObject(0);
                    if(M1!=null)
                    {
                        this.Avatar = UrlService.Image.toString() + M1.getString("idmedia");
                        this.IDAvatar = Long.parseLong(M1.getString("idmedia"));
                    }

                    StoryList = new ArrayList<>();
                    for (int i=0;i<media.length();i++)
                    {
                        JSONObject mediastory = media.getJSONObject(i);
                        this.Seen = mediastory.getBoolean("isView");

                        Story story = new Story(mediastory,this.Name,this.Date,this.Avatar,this.IDAvatar,this.ID);
                        StoryList.add(story);
                    }
                }
            }
        }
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

    public long getIDAvatar() {
        return IDAvatar;
    }

    public void setAvatar(String avatar) {
        Avatar = avatar;
    }

    public String getDate() {
        return Date;
    }

    public void setDate(String date) {
        Date = date;
    }

    public boolean isSeen() {
        return Seen;
    }

    public void setSeen(boolean seen) {
        Seen = seen;
    }

    public ArrayList<Story> getStoryList() {
        return StoryList;
    }

    public void setStoryList(ArrayList<Story> storyList) {
        StoryList = storyList;
    }
}
