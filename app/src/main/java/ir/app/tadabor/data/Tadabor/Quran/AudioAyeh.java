package ir.app.tadabor.data.Tadabor.Quran;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

public class AudioAyeh
{
    private long ID;
    private int StartTime;
    private int EndTime;
    private int Duration;
    private ArrayList<AudioWord> Word;

    public AudioAyeh(long ID, int startTime, int endTime, int duration, ArrayList<AudioWord> word) {
        this.ID = ID;
        StartTime = startTime;
        EndTime = endTime;
        Duration = duration;
        Word = word;
    }

    public AudioAyeh(JSONObject object) throws JSONException {
        this.ID = object.getInt("id");
        this.StartTime = 0;
        this.EndTime = 0;
        this.Duration = object.getInt("duration");

        this.Word = new ArrayList<>();
        if(object.has("audioWords"))
        {
            JSONArray wordlist = object.getJSONArray("audioWords");
            if(wordlist.length()>0)
            {
                for (int i=0;i<wordlist.length();i++)
                {
                    this.Word.add(new AudioWord(wordlist.getJSONObject(i)));
                }
            }
        }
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

    public int getDuration() {
        return Duration;
    }

    public void setDuration(int duration) {
        Duration = duration;
    }

    public ArrayList<AudioWord> getWord() {
        return Word;
    }

    public void setWord(ArrayList<AudioWord> word) {
        Word = word;
    }
}
