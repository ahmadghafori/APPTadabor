package ir.app.tadabor.data.Usermanagement;

import org.json.JSONObject;

public class PersonProfile
{
    private int id;
    private String Name;
    private String Family;
    private int errorCode;
    private String systemMessage;
    private  String message;

    public PersonProfile(){}
    public PersonProfile(JSONObject jsonObject)
    {
        this.errorCode = jsonObject.optInt("erroCode");
        this.systemMessage = jsonObject.optString("systemMessage");
        this.message = jsonObject.optString("message");

        JSONObject dataObject = jsonObject.optJSONObject("data");
        if (dataObject != null) {
            this.id = dataObject.optInt("id");
            this.Name = dataObject.optString("name");
            this.Family = dataObject.optString("family");
        }
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public String getFamily() {
        return Family;
    }

    public void setFamily(String family) {
        Family = family;
    }
}
