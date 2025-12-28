package ir.app.tadabor.data;

import org.json.JSONException;
import org.json.JSONObject;

public class Part
{
    int index;
    int durationSec;

    public Part(JSONObject object) throws JSONException
    {
        this.index = object.getInt("partNumber");
        this.durationSec = object.getInt("durationPart");
    }

    public  void setIndex(int index) {this.index=index;}
    public  int getsetIndex(){return this.index;}

    public  void setdurationSec(int durationSec) {this.durationSec=durationSec;}
    public  int getdurationSec(){return this.durationSec;}
}
