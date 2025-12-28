package ir.app.tadabor.data.Update;

import org.json.JSONException;
import org.json.JSONObject;

public class UpdateInfo
{
    private String name;
    private String version;
    private String url;

    public UpdateInfo(JSONObject object) throws JSONException {
        this.name = object.getString("name");
        this.version = object.getString("version");
        this.url = object.getString("url");
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }
}
