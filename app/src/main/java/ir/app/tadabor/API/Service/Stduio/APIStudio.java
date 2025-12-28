package ir.app.tadabor.API.Service.Stduio;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CountDownLatch;

import ir.app.tadabor.API.Connection.ITadaborzendegi;
import ir.app.tadabor.API.Connection.Tadaborzendegi;
import ir.app.tadabor.data.News.HotNews;
import ir.app.tadabor.data.Pipline;
import ir.app.tadabor.data.Studio.Campaign;

public class APIStudio
{
    public ArrayList<Campaign> GetAllCampaign()
    {
        final ArrayList<Campaign> result = new ArrayList<Campaign>();
        CountDownLatch latch = new CountDownLatch(1);

        try
        {
            Map<String, String> headers = new HashMap<>();

            Tadaborzendegi.sendRequest(URLStudio.GetAllCampaign.toString(), "GET",headers,null, new ITadaborzendegi()
            {
                @Override
                public void onSuccess(String response)
                {
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        JSONArray Campaignlistjson = jsonObject.getJSONArray("data");
                        for(int i=0;i<Campaignlistjson.length();i++) {
                            result.add(new Campaign(Campaignlistjson.getJSONObject(i)));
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

    public ArrayList<HotNews> GetTopNuews()
    {
        final ArrayList<HotNews> result = new ArrayList<HotNews>();
        CountDownLatch latch = new CountDownLatch(1);

        try
        {
            Map<String, String> headers = new HashMap<>();
            headers.put("UserID", Pipline.UserID);
            Tadaborzendegi.sendRequest(URLStudio.GetTopNuews.toString(), "GET",headers,null, new ITadaborzendegi()
            {
                @Override
                public void onSuccess(String response)
                {
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        JSONArray newslist = jsonObject.getJSONArray("data");
                        for(int i=0;i<newslist.length();i++) {
                            result.add(new HotNews(newslist.getJSONObject(i)));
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
