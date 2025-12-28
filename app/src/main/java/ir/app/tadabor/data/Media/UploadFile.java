package ir.app.tadabor.data.Media;

import org.json.JSONException;
import org.json.JSONObject;

public class UploadFile
{
    private long id;
    private int idMediaType;
    private String fileName;
    private int partSize;
    private int duration;

    public UploadFile() {
    }

    public UploadFile(long id, int idMediaType, String fileName, int partSize,int duration) {
        this.id = id;
        this.idMediaType = idMediaType;
        this.fileName = fileName;
        this.partSize = partSize;
        this.duration = duration;
    }

    public UploadFile(JSONObject object) throws JSONException {
        this.id = object.getLong("id");
        this.idMediaType = object.getInt("idMediaType");
        this.fileName = object.getString("fileName");
        this.partSize = object.getInt("partSize");
        this.duration = object.getInt("duration");
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public int getIdMediaType() {
        return idMediaType;
    }

    public void setIdMediaType(int idMediaType) {
        this.idMediaType = idMediaType;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public int getPartSize() {
        return partSize;
    }

    public void setPartSize(int partSize) {
        this.partSize = partSize;
    }

    public int getduration() {
        return duration;
    }

    public void setduration(int duration) {
        this.duration = duration;
    }
}
