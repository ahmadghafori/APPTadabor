package ir.app.tadabor.data.Book;

import org.json.JSONException;
import org.json.JSONObject;

public class Information
{
    private int id;
    private String value;

    public Information(JSONObject object) throws JSONException
    {
        this.id = object.getInt("id");
        this.value = object.getString("value");
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }
}
