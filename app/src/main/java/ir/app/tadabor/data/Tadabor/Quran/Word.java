package ir.app.tadabor.data.Tadabor.Quran;

import org.json.JSONException;
import org.json.JSONObject;

public class Word
{
    private long ID;
    private String Key;

    public Word(long ID, String key) {
        this.ID = ID;
        this.Key = key;
    }

    public Word(JSONObject object) throws JSONException
    {
        this.ID = object.getInt("id");
        this.Key = object.getString("value");
    }

    public long getID() {
        return ID;
    }

    public void setID(long ID) {
        this.ID = ID;
    }

    public String getKey() {
        return Key;
    }

    public void setKey(String key) {
        this.Key = key;
    }
}
