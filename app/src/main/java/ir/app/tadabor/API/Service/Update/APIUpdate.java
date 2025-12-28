package ir.app.tadabor.API.Service.Update;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CountDownLatch;

import ir.app.tadabor.API.Connection.ITadaborzendegi;
import ir.app.tadabor.API.Connection.Tadaborzendegi;
import ir.app.tadabor.API.Service.Person.URLPerson;
import ir.app.tadabor.data.Update.UpdateInfo;
import ir.app.tadabor.data.Usermanagement.PersonProfile;

public class APIUpdate
{
    public UpdateInfo GetLastUpdate()
    {
        final UpdateInfo[] result = new UpdateInfo[1];
        CountDownLatch latch = new CountDownLatch(1);

        try
        {
            Tadaborzendegi.sendRequest(URLUpdate.GetLastUpdate.toString(), "GET",null,null, new ITadaborzendegi()
            {
                @Override
                public void onSuccess(String response)
                {
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        if(jsonObject.has("data"))
                        {
                            JSONObject data = jsonObject.getJSONObject("data");
                            result[0] = new UpdateInfo(data);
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
            return result[0];
        }

        try {
            latch.await();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        return result[0];
    }
}
