package ir.app.tadabor.data.Book;

import org.json.JSONException;
import org.json.JSONObject;

public class InformationSentences
{
    private int id;
    private int idinformation;
    private int idsentence;
    private String value;
    private Information information;

    public InformationSentences(JSONObject object) throws JSONException
    {
        this.id = object.getInt("id");
        this.idinformation = object.getInt("idinformation");
        this.idsentence = object.getInt("idsentence");
        this.value = object.getString("value");
        this.information = new Information(object.getJSONObject("information"));
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdinformation() {
        return idinformation;
    }

    public void setIdinformation(int idinformation) {
        this.idinformation = idinformation;
    }

    public int getIdsentence() {
        return idsentence;
    }

    public void setIdsentence(int idsentence) {
        this.idsentence = idsentence;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public Information getInformation() {
        return information;
    }

    public void setInformation(Information information) {
        this.information = information;
    }
}
