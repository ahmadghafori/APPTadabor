package ir.app.tadabor.API.Service.Calender;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CountDownLatch;

import ir.app.tadabor.API.Connection.ITadaborzendegi;
import ir.app.tadabor.API.Connection.Tadaborzendegi;
import ir.app.tadabor.API.Service.Person.URLPerson;
import ir.app.tadabor.data.Calender.Event;
import ir.app.tadabor.data.Usermanagement.PersonProfile;

public class APIClender
{
    public ArrayList<Event> GetEvent()
    {
        final ArrayList<Event> result = new ArrayList<>();
        CountDownLatch latch = new CountDownLatch(1);

        try
        {
            Tadaborzendegi.sendRequest(URLCalender.Event.toString(), "GET",null,null, new ITadaborzendegi()
            {
                @Override
                public void onSuccess(String response)
                {
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        if(jsonObject.has("data"))
                        {
                            if(!jsonObject.isNull("data"))
                            {
                                JSONArray data = jsonObject.getJSONArray("data");
                                for(int i=0;i<data.length();i++)
                                {
                                    result.add(new Event(data.getJSONObject(i)));
                                }
                            }
                        }

                        latch.countDown();
                    } catch (JSONException e) {
                        latch.countDown();
                    }
                }

                @Override
                public void onFailure(Throwable t)
                {
                    latch.countDown();
                }
            });
        }
        catch (Exception ex)
        {
            return result;
        }

        try {
            latch.await();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        return result;
    }
}
