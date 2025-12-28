package ir.app.tadabor.data.News;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import ir.app.tadabor.API.Service.Cermany.MediaCermonyType;
import ir.app.tadabor.API.UrlList.UrlService;
import ir.app.tadabor.data.Cermany.CermanyListPerson;
import ir.app.tadabor.data.Cermany.Story;

public class HotNews implements Serializable
{
    private long ID;
    private String Title;
    private String Description;
    private String GroupName;
    private int GroupID;
    private String Cermany_Avatar;
    private String Image;
    private long Date;
    private boolean IsLike;
    private boolean IsSave;
    private boolean IsCommingsoon;

    public HotNews(JSONObject jsonObject) throws JSONException
    {
        this.ID = jsonObject.getInt("id");
        this.Title = jsonObject.getString("title");
        this.Description = jsonObject.getString("description");
        this.GroupID = jsonObject.getInt("idGroupNews");
        this.GroupName = jsonObject.getString("groupName");
        this.Image = UrlService.Image.toString()+jsonObject.getLong("avatar");
        this.Date = jsonObject.getLong("newsDate");
        this.IsLike = jsonObject.getBoolean("isLike");
        this.IsSave = jsonObject.getBoolean("isSave");
    }

    public long getID() {
        return ID;
    }

    public void setID(long ID) {
        this.ID = ID;
    }

    public String getTitle() {
        return Title;
    }

    public void setTitle(String title) {
        Title = title;
    }

    public boolean isCommingsoon() {
        return IsCommingsoon;
    }

    public void setCommingsoon(boolean commingsoon) {
        IsCommingsoon = commingsoon;
    }

    public String getDescription() {
        return Description;
    }

    public void setDescription(String description) {
        Description = description;
    }

    public String getGroupName() {
        return GroupName;
    }

    public void setGroupName(String groupName) {
        GroupName = groupName;
    }

    public int getGroupID() {
        return GroupID;
    }

    public void setGroupID(int groupID) {
        GroupID = groupID;
    }

    public String getCermany_Avatar() {
        return Cermany_Avatar;
    }

    public void setCermany_Avatar(String cermany_Avatar) {
        Cermany_Avatar = cermany_Avatar;
    }

    public String getImage() {
        return Image;
    }

    public void setImage(String image) {
        Image = image;
    }

    public long getDate() {
        return Date;
    }

    public void setDate(long date) {
        Date = date;
    }

    public boolean isLike() {
        return IsLike;
    }

    public void setLike(boolean like) {
        IsLike = like;
    }

    public boolean isSave() {
        return IsSave;
    }

    public void setSave(boolean save) {
        IsSave = save;
    }
}
