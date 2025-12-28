package ir.app.tadabor.data.Tadabor.Quran;

import org.json.JSONException;
import org.json.JSONObject;

public class AudioWord
{
    private long ID;
    private int StartTime;
    private int EndTime;

    public AudioWord(long ID, int startTime, int endTime) {
        this.ID = ID;
        StartTime = startTime;
        EndTime = endTime;
    }

    public AudioWord(JSONObject object) throws JSONException
    {
        this.ID = object.getInt("id");
        this.StartTime = object.getInt("startPage");
        this.EndTime = object.getInt("endPage");
    }

    public long getID() {
        return ID;
    }

    public void setID(long ID) {
        this.ID = ID;
    }

    public int getStartTime() {
        return StartTime;
    }

    public void setStartTime(int startTime) {
        StartTime = startTime;
    }

    public int getEndTime() {
        return EndTime;
    }

    public void setEndTime(int endTime) {
        EndTime = endTime;
    }
}
