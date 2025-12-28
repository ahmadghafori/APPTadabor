package ir.app.tadabor.API.Service.Person;

import org.json.JSONException;
import org.json.JSONObject;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import ir.app.tadabor.API.Connection.ITadaborzendegi;
import ir.app.tadabor.API.Connection.Tadaborzendegi;
import ir.app.tadabor.data.Usermanagement.PersonProfile;

public class APIPerson
{
    public PersonProfile GetPerson(String PersonID)
    {
        final PersonProfile[] result = new PersonProfile[1];
        CountDownLatch latch = new CountDownLatch(1);

        try
        {
            Map<String, String> headers = new HashMap<>();
            headers.put("ID",String.valueOf(PersonID));

            Tadaborzendegi.sendRequest(URLPerson.GetPerson.toString(), "GET",headers,null, new ITadaborzendegi()
            {
                @Override
                public void onSuccess(String response)
                {
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        result[0] = new PersonProfile(jsonObject);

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
