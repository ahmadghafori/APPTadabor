package ir.app.tadabor.data.Cermany;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

import ir.app.tadabor.API.Service.Cermany.MediaCermonyType;
import ir.app.tadabor.API.UrlList.UrlService;
import ir.app.tadabor.data.General.Tag;
import ir.app.tadabor.data.Winner.Winners;
import ir.app.tadabor.program.Media.Media;

public class CermanyDetails
{
    private  int ID;
    private  int ID_Cermany;
    private  int CermonyMatchType;
    private int Status;
    private  String Title;
    private  String Description;
    private  String CermanyDate;
    private  String Body;
    private  boolean Favorite;
    private  int CountFavorite;
    private  long IDVideo=0;
    private  boolean Archive;
    private String RegisterLink;
    private int RegisterType;
    private ArrayList<Tag> TagList;
    private ArrayList<CermanySlider> SliderList;
    private ArrayList<Winners> winnersList;

    public CermanyDetails(int ID, int ID_Cermany, String title, String description, String cermanyDate, String body, boolean favorite, boolean archive, ArrayList<Tag> tagList, ArrayList<CermanySlider> sliderList) {
        this.ID = ID;
        this.ID_Cermany = ID_Cermany;
        Title = title;
        Description = description;
        CermanyDate = cermanyDate;
        Body = body;
        Favorite = favorite;
        Archive = archive;
        TagList = tagList;
        SliderList = sliderList;
    }

    public CermanyDetails( int ID_Cermany,JSONObject jsonObject,int Status) throws JSONException {
        this.ID = jsonObject.getInt("id");
        this.ID_Cermany = ID_Cermany;
        this.Title = jsonObject.getString("name");
        this.Description = jsonObject.getString("description");
        this.CermanyDate = jsonObject.getString("satrtDate_Shamsi");
        this.Body = jsonObject.getString("description");
        this.Favorite = jsonObject.getBoolean("cermonyLike");
        this.Archive = jsonObject.getBoolean("cermonySave");
        this.CountFavorite = jsonObject.getInt("countLike");
        this.Status = Status;
        //TagList = tagList;

        if(jsonObject.has("RegisterType")) {
            this.RegisterType = jsonObject.getInt("RegisterType");
            this.RegisterLink = jsonObject.getString("RegisterLink");
        }
        else
        {
            this.RegisterLink = "https://elms.tadaborzendegi.ir/";
            this.RegisterType = 1;
        }

        this.SliderList =new ArrayList<>();
        if(jsonObject.has("mediaCermonies")&& !jsonObject.isNull("mediaCermonies")) {
            JSONArray mediaCeremoniesArray = jsonObject.getJSONArray("mediaCermonies");
            if (mediaCeremoniesArray.length() > 0) {
                for (int i = 0; i < mediaCeremoniesArray.length(); i++) {
                    JSONObject IMG = mediaCeremoniesArray.getJSONObject(i);
                    if (IMG.getInt("idmediaCermonyType") == MediaCermonyType.Poster.toInt()) {
                        this.SliderList.add(new CermanySlider(IMG));
                    }
                    else if (IMG.getInt("idmediaCermonyType") == MediaCermonyType.Video.toInt()) {
                        this.IDVideo = IMG.getLong("idmedia");
                    }
                }
            }
        }

        if(jsonObject.has("cermonyMatch")&& !jsonObject.isNull("cermonyMatch")) {
            JSONArray matchlist = jsonObject.getJSONArray("cermonyMatch");
            if (matchlist != null) {
                if (matchlist.length() > 0) {
                    JSONObject match = matchlist.getJSONObject(0);
                    if (match != null) {
                        if (match.getInt("id") > 0) {
                            // 1 یعنی قرعه کشی داره ولی هنوز انجام نشده
                            CermonyMatchType = 1;
                        } else {
                            // 4 یعنی قرعه کشی نداره
                            CermonyMatchType = 4;
                        }
                    }
                }
            }
        }

        if(jsonObject.has("winnersMatch")&& !jsonObject.isNull("winnersMatch")) {
            JSONArray winner = jsonObject.getJSONArray("winnersMatch");
            if (winner != null) {
                this.winnersList = new ArrayList<>();
                if (winner.length() > 0) {
                    //2 یعنی قرعه کشی انجام شده و برنده ها مشخص شدن
                    CermonyMatchType = 2;

                    for (int i = 0; i < winner.length(); i++)
                        this.winnersList.add(new Winners(winner.getJSONObject(i)));
                } else {
                    if (CermonyMatchType != 4) {
                        // 3 یعنی قرعه کشی داره اما هنوز نتیجه نیومده
                        CermonyMatchType = 3;
                    }
                }
            }
        }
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

    public String getRegisterLink() {
        return RegisterLink;
    }

    public int getID() {return ID;}

    public void setID(int ID) {this.ID = ID;}
    public void setCountFavorite(int Count) {this.CountFavorite = Count;}
    public int getCountFavorite() {return CountFavorite;}
    public int getID_Cermany() {return ID_Cermany;}
    public void setID_Cermany(int ID_Cermany) {
        this.ID_Cermany = ID_Cermany;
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
    public Long getIDVideo() {
        return IDVideo;
    }

    public void setDescription(String description) {
        Description = description;
    }
    public String getCermanyDate() {
        return CermanyDate;
    }
    public void setCermanyDate(String cermanyDate) {
        CermanyDate = cermanyDate;
    }
    public String getBody() {
        return Body;
    }
    public void setBody(String body) {
        Body = body;
    }
    public boolean isFavorite() {
        return Favorite;
    }
    public void setFavorite(boolean favorite) {
        Favorite = favorite;
    }

    public boolean isArchive() {
        return Archive;
    }

    public void setArchive(boolean archive) {
        Archive = archive;
    }
    public ArrayList<Tag> getTagList() {
        return TagList;
    }
    public void setTagList(ArrayList<Tag> tagList) {
        TagList = tagList;
    }
    public ArrayList<CermanySlider> getSliderList() {
        return SliderList;
    }
    public void setSliderList(ArrayList<CermanySlider> sliderList) {
        SliderList = sliderList;
    }
}
