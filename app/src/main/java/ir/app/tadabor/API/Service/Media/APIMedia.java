package ir.app.tadabor.API.Service.Media;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;

import ir.app.tadabor.API.Connection.ITadaborzendegi;
import ir.app.tadabor.API.Connection.Tadaborzendegi;
import ir.app.tadabor.data.Media.UploadFile;
import ir.app.tadabor.data.Part;

public class APIMedia
{
    public UploadFile GetMedia(long IDMedia)
    {
        ArrayList<UploadFile> uploadFiles =new ArrayList<>();

        CountDownLatch latch = new CountDownLatch(1);

        Map<String, String> headers = new HashMap<>();
        headers.put("IDMedia",String.valueOf(IDMedia));

        try
        {
            Tadaborzendegi.sendRequest(URLMedia.GetMedia.toString(), "GET",headers,null, new ITadaborzendegi()
            {
                @Override
                public void onSuccess(String response)
                {
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        JSONObject Data = jsonObject.getJSONObject("data");

                        uploadFiles.add(new UploadFile(Data));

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

        }

        try {
            latch.await();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        if(uploadFiles.size()>0)
            return  uploadFiles.get(0);

        return null;
    }

    public String GetMediaPart(long IDMedia,int Index)
    {
        ArrayList<String> uploadFiles =new ArrayList<>();

        CountDownLatch latch = new CountDownLatch(1);

        Map<String, String> headers = new HashMap<>();
        headers.put("IDMedia",String.valueOf(IDMedia));
        headers.put("Index",String.valueOf(Index));

        try
        {
            Tadaborzendegi.sendRequest(URLMedia.GetMediaPart.toString(), "GET",headers,null, new ITadaborzendegi()
            {
                @Override
                public void onSuccess(String response)
                {
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        JSONObject Data = jsonObject.getJSONObject("data");

                        uploadFiles.add(Data.getString("partFile"));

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

        }

        try {
            latch.await();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        if(uploadFiles.size()>0)
            return  uploadFiles.get(0);

        return null;
    }

    public List<Part> getVideoParts(long IDMedia)
    {
        ArrayList<Part> parts =new ArrayList<>();

        CountDownLatch latch = new CountDownLatch(1);

        Map<String, String> headers = new HashMap<>();
        headers.put("IDMedia",String.valueOf(IDMedia));

        try
        {
            Tadaborzendegi.sendRequest(URLMedia.GetMedia.toString(), "GET",headers,null, new ITadaborzendegi()
            {
                @Override
                public void onSuccess(String response)
                {
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        JSONObject Data = jsonObject.getJSONObject("data");

                        parts.add(new Part(Data));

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

        }

        try {
            latch.await();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        return parts;
    }
}
