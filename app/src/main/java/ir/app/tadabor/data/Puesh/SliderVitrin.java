package ir.app.tadabor.data.Puesh;

import org.json.JSONException;
import org.json.JSONObject;

public class SliderVitrin
{
    private  long IDMedia;
    private  int IDPuesh;

    public  SliderVitrin(JSONObject jsonObject) throws JSONException
    {
        this.IDMedia = jsonObject.getLong("IDMedia");
        this.IDPuesh = jsonObject.getInt("IDPuesh");
    }

    public long Get_IDMedia (){return IDMedia;}
    public int Get_IDPuesh (){return IDPuesh;}
}
