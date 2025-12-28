package ir.app.tadabor.API.Service.Cermany;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CountDownLatch;

import ir.app.tadabor.API.Connection.ITadaborzendegi;
import ir.app.tadabor.API.Connection.Tadaborzendegi;
import ir.app.tadabor.data.Cermany.CermanyDetails;
import ir.app.tadabor.data.Cermany.CermanyItem;
import ir.app.tadabor.data.Cermany.CermanySlider;
import ir.app.tadabor.data.Cermany.HotCermany;
import ir.app.tadabor.data.Pipline;

public class APICermany
{
    public ArrayList<CermanyItem>  GetCermanyList()
    {
        ArrayList<CermanyItem> cermanylist=new ArrayList<>();
        CountDownLatch latch = new CountDownLatch(1);

        Map<String, String> headers = new HashMap<>();
        headers.put("UserID",String.valueOf(Pipline.UserID));

        Tadaborzendegi.sendRequest(URLCermany.CermanyList.toString(), "GET",headers,null, new ITadaborzendegi() {
            @Override
            public void onSuccess(String response)
            {
                try {
                    JSONObject jsonObject = new JSONObject(response);
                    JSONObject Data = jsonObject.getJSONObject("data");
                    JSONArray ActiveCermony = Data.getJSONArray("activeCermony");
                    JSONArray FutureCermony = Data.getJSONArray("futureCermony");
                    JSONArray PassedCermony = Data.getJSONArray("passedCermony");

                    for (int i = 0; i < FutureCermony.length(); i++)
                    {
                        JSONObject cermanyF = FutureCermony.getJSONObject(i);
                        cermanylist.add(new CermanyItem(cermanyF,false,true));
                    }

                    for (int i = 0; i < ActiveCermony.length(); i++)
                    {
                        JSONObject cermanyA = ActiveCermony.getJSONObject(i);
                        cermanylist.add(new CermanyItem(cermanyA,true,false));
                    }

                    for (int i = 0; i < PassedCermony.length(); i++)
                    {
                        JSONObject cermanyP = PassedCermony.getJSONObject(i);
                        cermanylist.add(new CermanyItem(cermanyP,false,false));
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

        try {
            latch.await();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        return  cermanylist;
    }

    public ArrayList<CermanyItem>  GetCermanySaveList()
    {
        ArrayList<CermanyItem> cermanylist=new ArrayList<>();
        CountDownLatch latch = new CountDownLatch(1);

        Map<String, String> headers = new HashMap<>();
        headers.put("UserID",String.valueOf(Pipline.UserID));

        Tadaborzendegi.sendRequest(URLCermany.CermanySaveList.toString(), "GET",headers,null, new ITadaborzendegi() {
            @Override
            public void onSuccess(String response)
            {
                try {
                    JSONObject jsonObject = new JSONObject(response);
                    JSONObject Data = jsonObject.getJSONObject("data");
                    JSONArray ActiveCermony = Data.getJSONArray("activeCermony");
                    JSONArray FutureCermony = Data.getJSONArray("futureCermony");
                    JSONArray PassedCermony = Data.getJSONArray("passedCermony");

                    for (int i = 0; i < FutureCermony.length(); i++)
                    {
                        JSONObject cermanyF = FutureCermony.getJSONObject(i);
                        cermanylist.add(new CermanyItem(cermanyF,false,true));
                    }

                    for (int i = 0; i < ActiveCermony.length(); i++)
                    {
                        JSONObject cermanyA = ActiveCermony.getJSONObject(i);
                        cermanylist.add(new CermanyItem(cermanyA,true,false));
                    }

                    for (int i = 0; i < PassedCermony.length(); i++)
                    {
                        JSONObject cermanyP = PassedCermony.getJSONObject(i);
                        cermanylist.add(new CermanyItem(cermanyP,false,false));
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

        try {
            latch.await();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        return  cermanylist;
    }

    public CermanyDetails GetCermanyDetails(int CermanyID,int Status)
    {
        ArrayList<CermanyDetails> details = new ArrayList<>();
        CountDownLatch latch = new CountDownLatch(1);

        Map<String, String> headers = new HashMap<>();
        headers.put("ID",String.valueOf(CermanyID));
        headers.put("UserID",String.valueOf(Pipline.UserID));

        Tadaborzendegi.sendRequest(URLCermany.CermanyDetails.toString(), "GET",headers,null, new ITadaborzendegi() {
            @Override
            public void onSuccess(String response)
            {
                try {
                    JSONObject jsonObject = new JSONObject(response);
                    JSONObject Data = jsonObject.getJSONObject("data");

                    details.add(new CermanyDetails(CermanyID,Data,Status));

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

        return details.get(0);
    }

    public  ArrayList<CermanySlider>  GetCermanySliderList()
    {
        ArrayList<CermanySlider> sliderlist = new ArrayList<>();
        CountDownLatch latch = new CountDownLatch(1);

        Map<String, String> headers = new HashMap<>();
        headers.put("UserID",String.valueOf(Pipline.UserID));

        Tadaborzendegi.sendRequest(URLCermany.CermanySliderList.toString(), "GET",headers,null, new ITadaborzendegi() {
            @Override
            public void onSuccess(String response)
            {
                try {
                    JSONObject jsonObject = new JSONObject(response);


                    if(!jsonObject.isNull("data"))
                    {
                        JSONArray Data = jsonObject.getJSONArray("data");
                        for (int i = 0; i < Data.length(); i++)
                        {
                            JSONObject slider = Data.getJSONObject(i);
                            sliderlist.add(new CermanySlider(slider));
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

        try {
            latch.await();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        return sliderlist;
    }

    public  void  SeenStory(int Story)
    {
        CountDownLatch latch = new CountDownLatch(1);

        Map<String, String> headers = new HashMap<>();
        headers.put("UserID",String.valueOf(Pipline.UserID));

        String Body = "{\"iduser\":"+String.valueOf(Pipline.UserID)+",\"idmediaCermony\":"+Integer.toString(Story)+"}";

        Tadaborzendegi.sendRequest(URLCermany.StorySeen.toString(), "POST",headers,Body, new ITadaborzendegi() {
            @Override
            public void onSuccess(String response)
            {
                try {
                    JSONObject jsonObject = new JSONObject(response);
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
    }

    public  ArrayList<HotCermany>  GetStoryList(int UserID)
    {
        ArrayList<HotCermany> storylist = new ArrayList<>();
        CountDownLatch latch = new CountDownLatch(1);

        Map<String, String> headers = new HashMap<>();
        headers.put("UserID",String.valueOf(Pipline.UserID));

        Tadaborzendegi.sendRequest(URLCermany.CermanyStory.toString(), "GET",headers,null, new ITadaborzendegi() {
            @Override
            public void onSuccess(String response)
            {
                try {
                    JSONObject jsonObject = new JSONObject(response);
                    JSONArray Data = jsonObject.getJSONArray("data");

                    for (int i = 0; i < Data.length(); i++)
                    {
                        JSONObject story = Data.getJSONObject(i);
                        storylist.add(new HotCermany(story));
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

        try {
            latch.await();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        return storylist;
    }

    public void CermanyLike(int IDCermany,boolean Status)
    {
        String Body = "{\"iduser\":"+Pipline.UserID+",\"status\":"+Status+",\"idcermony\":"+Integer.toString(IDCermany)+"}";

        CountDownLatch latch = new CountDownLatch(1);

        Map<String, String> headers = new HashMap<>();
        headers.put("UserID",String.valueOf(Pipline.UserID));

        String URL = URLCermany.CermanyLike.toString();
        String Method = "POST";

        if(!Status)
        {
            URL = URLCermany.CermanyLikeDelete.toString();
            Method = "DELETE";
        }

        Tadaborzendegi.sendRequest(URL, Method,headers,Body, new ITadaborzendegi() {
            @Override
            public void onSuccess(String response)
            {
                try {
                    JSONObject jsonObject = new JSONObject(response);
                    JSONObject Data = jsonObject.getJSONObject("data");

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
    }

    public void CermanySave(int IDCermany,boolean Status)
    {
        String Body = "{\"iduser\":"+Pipline.UserID+",\"status\":"+Status+",\"idcermony\":"+Integer.toString(IDCermany)+"}";

        CountDownLatch latch = new CountDownLatch(1);

        Map<String, String> headers = new HashMap<>();
        headers.put("UserID",String.valueOf(Pipline.UserID));

        String URL = URLCermany.CermanySave.toString();
        String Method = "POST";

        if(!Status)
        {
            URL = URLCermany.CermanySaveDelete.toString();
            Method = "DELETE";
        }

        Tadaborzendegi.sendRequest(URL, Method,headers,Body, new ITadaborzendegi() {
                    @Override
                    public void onSuccess(String response)
                    {
                        try {
                            JSONObject jsonObject = new JSONObject(response);
                            JSONObject Data = jsonObject.getJSONObject("data");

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
    }
}
