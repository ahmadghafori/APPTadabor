package ir.app.tadabor.API.Service.Charity;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;

import ir.app.tadabor.API.Connection.ITadaborzendegi;
import ir.app.tadabor.API.Connection.Tadaborzendegi;
import ir.app.tadabor.data.General.Slider;
import ir.app.tadabor.data.Handsel.Handsel;
import ir.app.tadabor.data.Handsel.HandselSlider;

public class APICharity
{
    public HandselSlider GetCharityList()
    {
        HandselSlider result =new HandselSlider();

        ArrayList<Handsel> Charitylist=new ArrayList<>();
        ArrayList<Slider> SliderList=new ArrayList<>();
        CountDownLatch latch = new CountDownLatch(1);

        try
        {
            Tadaborzendegi.sendRequest(URLCharity.CharityList.toString(), "GET",null,null, new ITadaborzendegi() {
                @Override
                public void onSuccess(String response)
                {
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        JSONArray Data = jsonObject.getJSONArray("data");

                        for (int i = 0; i < Data.length(); i++)
                        {
                            JSONObject charity = Data.getJSONObject(i);
                            Charitylist.add(new Handsel(charity));


                            if(!charity.isNull("mediacharity")) {
                                JSONArray SliderJSON = charity.getJSONArray("mediacharity");
                                if (SliderJSON != null) {
                                    for (int j = 0; j < SliderJSON.length(); j++) {
                                        SliderList.add(new Slider(SliderJSON.getJSONObject(j)));
                                    }
                                }
                            }
                        }

                        result.setHandsel(Charitylist);
                        result.setSlider(SliderList);

                        latch.countDown();
                    } catch (JSONException e) {
                        latch.countDown();
                    }
                }

                @Override
                public void onFailure(Throwable t)
                {
                    Charitylist.add(new Handsel(12,"قرار گاه تست","130012"));
                    result.setHandsel(Charitylist);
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

        return  result;
    }

    public Handsel GetCharityRandom()
    {
        final Handsel[] charity = new Handsel[1];
        CountDownLatch latch = new CountDownLatch(1);

        Tadaborzendegi.sendRequest(URLCharity.CharityRandom.toString(), "GET",null,null, new ITadaborzendegi() {
            @Override
            public void onSuccess(String response)
            {
                try {
                    JSONObject jsonObject = new JSONObject(response);
                    JSONObject Data = jsonObject.getJSONObject("data");

                    charity[0] = new Handsel(Data);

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

        try {
            latch.await();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        return charity[0];
    }
}
