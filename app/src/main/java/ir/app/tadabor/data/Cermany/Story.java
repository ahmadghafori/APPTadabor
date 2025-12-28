package ir.app.tadabor.data.Cermany;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.Serializable;

import ir.app.tadabor.API.Service.Media.APIMedia;
import ir.app.tadabor.API.UrlList.UrlService;
import ir.app.tadabor.data.Media.UploadFile;

public class Story implements Serializable
{
    private int ID;
    private int CermanyID;
    private String Image;
    private long ImageID;
    private boolean Seen;
    private boolean video;
    private String Name;
    private String Date;
    private String CemanyImage;
    private long CemanyImageID;

    private boolean Save;
    private boolean Like;

    public Story(int ID, String image, boolean seen,String Name,String Date) {
        this.ID = ID;
        Image = image;
        Seen = seen;
        video = false;
        this.Name = Name;
        this.Date = Date;
    }

    public Story(JSONObject jsonObject) throws JSONException {
        this.ID = jsonObject.getInt("id");
        this.Image = UrlService.Image.toString()+jsonObject.getString("idmedia");
        this.ImageID = Long.parseLong(jsonObject.getString("idmedia"));
        this.Seen = jsonObject.getBoolean("isView");
        video = false;
    }

    public Story(JSONObject jsonObject,String Name,String Date,String CemanyImage,long IDMedia,int CermanyID) throws JSONException
    {
        this.ID = jsonObject.getInt("id");
        this.Image = UrlService.Image.toString()+jsonObject.getString("idmedia");
        this.ImageID = Long.parseLong(jsonObject.getString("idmedia"));
        this.Seen = jsonObject.getBoolean("isView");
        this.Name = Name;
        this.Date = Date;
        this.CemanyImage = CemanyImage;
        this.CemanyImageID = IDMedia;
        this.Save = false;
        this.Like = false;
        this.CermanyID = CermanyID;

        APIMedia api = new APIMedia();
        UploadFile mediatype = api.GetMedia(this.ImageID);
        if(mediatype!=null)
        {
            if(ID==30071)
            {
                String ss ="";
            }
            if(mediatype.getIdMediaType()==10004)
                video = true;
            else
                video = false;
        }

    }

    public boolean isSave() {
        return this.Save;
    }
    public void setSave(boolean Save) {this.Save = Save;}

    public boolean isLike() {
        return this.Like;
    }
    public void setLike(boolean Like) {this.Like = Like;}


    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public int getCermanyID() {
        return CermanyID;
    }

    public void setVideo(boolean status) {
        this.video = status;
    }

    public boolean isVideo() {
        return video;
    }
    public String getImage() {
        return Image;
    }
    public long getImageID() {
        return ImageID;
    }
    public void setImage(String image) {
        Image = image;
    }
    public boolean isSeen() {
        return Seen;
    }
    public void setSeen(boolean seen) {
        Seen = seen;
    }
    public void setName(String name) {
        Name = name;
    }
    public String getName() {
        return Name;
    }
    public void setDate(String date) {
        Date = date;
    }
    public String getDate() {
        return Date;
    }
    public void setCermonyImgae(String cermanyimage) {
        CemanyImage = cermanyimage;
    }
    public String getCermonyImgae() {
        return CemanyImage;
    }
    public long getCermonyImgaeID() {
        return CemanyImageID;
    }
}
