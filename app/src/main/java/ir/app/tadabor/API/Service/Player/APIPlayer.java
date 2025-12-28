package ir.app.tadabor.API.Service.Player;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CountDownLatch;

import ir.app.tadabor.API.Connection.ITadaborzendegi;
import ir.app.tadabor.API.Connection.Tadaborzendegi;
import ir.app.tadabor.data.Media.Media;
import ir.app.tadabor.data.Media.Person;
import ir.app.tadabor.data.Media.Subject;
import ir.app.tadabor.data.Pipline;

public class APIPlayer
{
    public ArrayList<Person> GetAllArtist()
    {
        final ArrayList<Person> result = new ArrayList<Person>();
        CountDownLatch latch = new CountDownLatch(1);

        try
        {
            Map<String, String> headers = new HashMap<>();
            Tadaborzendegi.sendRequest(URLPlayer.GetAllArtist.toString(), "GET",headers,null, new ITadaborzendegi()
            {
                @Override
                public void onSuccess(String response)
                {
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        JSONArray data = jsonObject.getJSONArray("data");
                        for(int i=0;i<data.length();i++) {
                            result.add(new Person(data.getJSONObject(i)));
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

    public ArrayList<Subject> GetAllFolder()
    {
        final ArrayList<Subject> result = new ArrayList<Subject>();
        CountDownLatch latch = new CountDownLatch(1);

        try
        {
            Map<String, String> headers = new HashMap<>();
            Tadaborzendegi.sendRequest(URLPlayer.GetAllFolder.toString(), "GET",headers,null, new ITadaborzendegi()
            {
                @Override
                public void onSuccess(String response)
                {
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        JSONArray data = jsonObject.getJSONArray("data");
                        for(int i=0;i<data.length();i++) {
                            result.add(new Subject(data.getJSONObject(i)));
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

    public ArrayList<Media> GetAllMedia(int Page)
    {
        final ArrayList<Media> result = new ArrayList<Media>();
        CountDownLatch latch = new CountDownLatch(1);

        try
        {
            Map<String, String> headers = new HashMap<>();
            headers.put("PageNumber",Integer.toString(Page));
            headers.put("RowSize","10");
            headers.put("UserID", Pipline.UserID);

            Tadaborzendegi.sendRequest(URLPlayer.GetExplorer.toString(), "GET",headers,null, new ITadaborzendegi()
            {
                @Override
                public void onSuccess(String response)
                {
                    try
                    {
                        JSONObject jsonObject = new JSONObject(response);
                        JSONArray data = jsonObject.getJSONArray("data");
                        for(int i=0;i<data.length();i++) {
                            result.add(new Media(data.getJSONObject(i)));
                        }

                        latch.countDown();
                    }
                    catch (JSONException e)
                    {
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
