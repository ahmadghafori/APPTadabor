package ir.app.tadabor.data.Book;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

import ir.app.tadabor.data.Tadabor.Quran.Word;

public class Sentences
{
    private int IDrez;
    private int id;
    private int idseason;
    private int index;
    private String document;
    private String translateDocumnt;
    private String seasonName;
    private String Media;
    private ArrayList<InformationSentences> informationSentences;
    private ArrayList<Word> words =new ArrayList<>();

    public Sentences(JSONObject data,JSONArray info) throws JSONException
    {
        this.id = data.getInt("id");
        this.idseason = data.getInt("idseason");
        this.index = data.getInt("index");
        this.document = data.getString("document");
        this.translateDocumnt = data.getString("translateDocumnt");
        this.seasonName = data.getString("seasonName");
        this.IDrez = IDrez;

        if(data.has("words"))
        {
            if(!data.isNull("words"))
            {
                JSONArray wordlist = data.getJSONArray("words");
                for(int i=0;i<wordlist.length();i++)
                {
                    Word w= new Word(wordlist.getJSONObject(i));
                    this.words.add(w);
                }
            }
        }

        informationSentences = new ArrayList<>();
        for(int i=0;i<info.length();i++)
        {
            InformationSentences infosen= new InformationSentences(info.getJSONObject(i));

            if(infosen.getInformation().getId()==32)
            {
                this.Media = infosen.getValue();
            }
            this.informationSentences.add(infosen);
        }
    }

    public Sentences(int id,int idseason,int index,String document,String translateDocumnt,int IDrez)
    {
        this.id=id;
        this.idseason=idseason;
        this.index = index;
        this.document = document;
        this.translateDocumnt=translateDocumnt;
        this.IDrez = IDrez;
    }

    public Sentences(JSONObject object,int IDrez) throws JSONException {
        this.id = object.getInt("id");
        this.idseason = object.getInt("idseason");
        this.index = object.getInt("index");
        this.document = object.getString("document");
        this.translateDocumnt = object.getString("translateDocumnt");
        this.seasonName = object.getString("seasonName");
        this.IDrez = IDrez;

        if(object.has("words"))
        {
            if(!object.isNull("words"))
            {
                JSONArray wordlist = object.getJSONArray("words");
                for(int i=0;i<wordlist.length();i++)
                {
                    Word w= new Word(wordlist.getJSONObject(i));
                    this.words.add(w);
                }
            }
        }
    }

    public Sentences(JSONObject object,int IDrez,boolean status) throws JSONException {
        if(status)
        {
            this.id=1;
            this.idseason = 0;
            this.seasonName = object.getString("seasonName");
        }
        else
        {
            this.id = object.getInt("id");
            this.idseason = object.getInt("idseason");
            this.index = object.getInt("index");
            this.document = object.getString("document");
            this.translateDocumnt = object.getString("translateDocumnt");
            this.seasonName = object.getString("seasonName");
            this.IDrez = IDrez;

            if(object.has("words"))
            {
                if(!object.isNull("words"))
                {
                    JSONArray wordlist = object.getJSONArray("words");
                    for(int i=0;i<wordlist.length();i++)
                    {
                        Word w= new Word(wordlist.getJSONObject(i));
                        this.words.add(w);
                    }
                }
            }
        }
    }



    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdseason() {
        return idseason;
    }

    public void setIdseason(int idseason) {
        this.idseason = idseason;
    }

    public int getIndex() {
        return index;
    }

    public void setWordList(ArrayList<Word> wordlist) {
        this.words = wordlist;
    }

    public ArrayList<Word> getWordList() {
        return words;
    }

    public void setIndex(int index) {
        this.index = index;
    }

    public String getDocument() {
        return document;
    }

    public void setDocument(String document) {
        this.document = document;
    }

    public int getIDrez() {
        return IDrez;
    }

    public void setIDrez(int IDrez) {
        this.IDrez = IDrez;
    }

    public String getTranslateDocumnt() {
        return translateDocumnt;
    }

    public void setTranslateDocumnt(String translateDocumnt) {
        this.translateDocumnt = translateDocumnt;
    }

    public String getseasonName() {
        return seasonName;
    }

    public void setseasonName(String seasonName) {
        this.seasonName = seasonName;
    }

    public String getMedia() {
        return Media;
    }

    public void setMedia(String media) {
        Media = media;
    }
}
