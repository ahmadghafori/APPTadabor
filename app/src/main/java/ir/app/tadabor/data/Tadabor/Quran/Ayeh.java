package ir.app.tadabor.data.Tadabor.Quran;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

import ir.app.tadabor.API.Service.Book.APIBook;
import ir.app.tadabor.data.Pipline;

public class Ayeh
{
    private int ID;
    private int Number;
    private long NextID;
    private long BeforID;
    private String From_SiyaghNumber;
    private String To_SiyaghNumber;
    private boolean ISFavourite;
    private boolean ISSave;
    private String Link;
    private int IDTranslateType;
    private String Translate;
    private ArrayList<Word> words;

    public Ayeh(int ID, int number, long nextID, long beforID, String from_SiyaghNumber, String to_SiyaghNumber, boolean ISFavourite, boolean ISSave, String link, int IDTranslateType, String translate, ArrayList<Word> words) {
        this.ID = ID;
        Number = number;
        NextID = nextID;
        BeforID = beforID;
        From_SiyaghNumber = from_SiyaghNumber;
        To_SiyaghNumber = to_SiyaghNumber;
        this.ISFavourite = ISFavourite;
        this.ISSave = ISSave;
        Link = link;
        this.IDTranslateType = IDTranslateType;
        Translate = translate;
        this.words = words;
    }

    public Ayeh(JSONObject ayeh) throws JSONException
    {
        this.ID = ayeh.getInt("id");
        this.Number = ayeh.getInt("index");
        NextID = this.Number+1;
        BeforID = this.Number-1;
        From_SiyaghNumber = "سیاق";
        this.ISFavourite = ayeh.getBoolean("sentenceFavorite");
        this.ISSave = ayeh.getBoolean("sentenceArchive");
        Link = "";
        this.IDTranslateType = 1;
        this.Translate = ayeh.getString("translateDocumnt");

        this.To_SiyaghNumber = "";
        if(ayeh.has("informationSentence"))
        {
            JSONArray info = ayeh.getJSONArray("informationSentence");

            for (int i = 0; i < info.length(); i++)
            {
                JSONObject infoayeh = info.getJSONObject(i);
                if(infoayeh.getInt("idinformation")==4)
                {
                    this.To_SiyaghNumber = infoayeh.getString("value");
                }
            }
        }

        if(ayeh.has("words"))
        {
            JSONArray wordjson = ayeh.getJSONArray("words");
            this.words = new ArrayList<>();
            for (int i = 0; i < wordjson.length(); i++)
            {
                JSONObject wordobject = wordjson.getJSONObject(i);
                this.words.add(new Word(wordobject));
            }
        }
    }

    public long getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public int getNumber() {
        return Number;
    }

    public void setNumber(int number) {
        Number = number;
    }

    public long getNextID() {
        return NextID;
    }

    public void setNextID(long nextID) {
        NextID = nextID;
    }

    public long getBeforID() {
        return BeforID;
    }

    public void setBeforID(long beforID) {
        BeforID = beforID;
    }

    public String getFrom_SiyaghNumber() {
        return From_SiyaghNumber;
    }

    public void setFrom_SiyaghNumber(String from_SiyaghNumber) {
        From_SiyaghNumber = from_SiyaghNumber;
    }

    public String getTo_SiyaghNumber() {
        return To_SiyaghNumber;
    }

    public void setTo_SiyaghNumber(String to_SiyaghNumber) {
        To_SiyaghNumber = to_SiyaghNumber;
    }

    public boolean isISFavourite() {
        return ISFavourite;
    }

    public void setISFavourite(boolean ISFavourite) {
        this.ISFavourite = ISFavourite;
    }

    public boolean isISSave() {
        return ISSave;
    }

    public void setISSave(boolean ISSave) {
        this.ISSave = ISSave;
    }

    public String getLink() {
        return Link;
    }

    public void setLink(String link) {
        Link = link;
    }

    public int getIDTranslateType() {
        return IDTranslateType;
    }

    public void setIDTranslateType(int IDTranslateType) {
        this.IDTranslateType = IDTranslateType;
    }

    public String getTranslate() {
        return Translate;
    }

    public void setTranslate(String translate) {
        Translate = translate;
    }

    public ArrayList<Word> getWords() {
        return words;
    }

    public void setWords(ArrayList<Word> words) {
        this.words = words;
    }
}
