package ir.app.tadabor.API.Service.Book;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CountDownLatch;

import ir.app.tadabor.API.Connection.ITadaborzendegi;
import ir.app.tadabor.API.Connection.Tadaborzendegi;
import ir.app.tadabor.data.Book.Sentences;
import ir.app.tadabor.data.Pipline;
import ir.app.tadabor.data.Tadabor.Quran.Audio;
import ir.app.tadabor.data.Tadabor.Quran.Ayeh;
import ir.app.tadabor.data.Tadabor.Quran.Sureh;
import ir.app.tadabor.data.Tadabor.Quran.SurehItem;

public class APIBook
{
    public ArrayList<Sureh> GetSurehList(int BookID)
    {
        ArrayList<Sureh> surehlist=new ArrayList<>();
        CountDownLatch latch = new CountDownLatch(1);

        Map<String, String> headers = new HashMap<>();
        headers.put("BookID",String.valueOf(BookID));

        Tadaborzendegi.sendRequest(URLBook.SurehList.toString(), "GET",headers,null, new ITadaborzendegi() {
            @Override
            public void onSuccess(String response)
            {
                try {
                    JSONObject jsonObject = new JSONObject(response);
                    JSONArray Data = jsonObject.getJSONArray("data");

                    for (int i = 0; i < Data.length(); i++)
                    {
                        JSONObject sureh = Data.getJSONObject(i);
                        surehlist.add(new Sureh(sureh));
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

        return  surehlist;
    }

    public ArrayList<Sentences> Rezerv(String UserID, String Count)
    {
        String body = "{\"userId\":"+UserID+",\"cermonyId\":2,\"bookId\":2,\"count\":"+Count+"}";
        CountDownLatch latch = new CountDownLatch(1);
        ArrayList<Sentences> rezervlist=new ArrayList<>();

        Tadaborzendegi.sendRequest(URLBook.RezervPuesh.toString(), "POST",null,body, new ITadaborzendegi() {
            @Override
            public void onSuccess(String response)
            {
                try {
                    JSONObject jsonObject = new JSONObject(response);

                    JSONObject Data = jsonObject.getJSONObject("data");
                    int IDR = Data.getInt("id");
                    JSONArray Sentance = Data.getJSONArray("sentences");

                    if(Sentance!=null)
                    {
                        int IDSenNew = -1;
                        int IDSenold = 0;

                        for (int i = 0; i < Sentance.length(); i++)
                        {
                            JSONObject Row = Sentance.getJSONObject(i);

                            IDSenNew = Row.getInt("idseason");
                            if (IDSenold != IDSenNew)
                            {
                                IDSenNew = Row.getInt("idseason");
                                IDSenold = Row.getInt("idseason");

                                rezervlist.add(new Sentences(Row,IDR,true));

                                if(!Row.getString("document").contains("بِسْمِ ٱللَّهِ ٱلرَّحْمَـٰنِ ٱلرَّحِيم"))
                                {
                                    Sentences sentences=new Sentences(0,IDSenNew,0,"بِسْمِ ٱللَّهِ ٱلرَّحْمَـٰنِ ٱلرَّحِيمِ","به نام خداوند بخشنده و مهربان",IDR);
                                    rezervlist.add(sentences);
                                }
                            }
                            //IDSenNew = Row.getInt("idseason");
                            rezervlist.add(new Sentences(Row,IDR));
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

        return  rezervlist;
    }

    public ArrayList<Sentences> Check(String UserID, String Count)
    {
        String body = "{\"userId\":"+UserID+",\"cermonyId\":2,\"bookId\":2,\"count\":"+Count+"}";
        CountDownLatch latch = new CountDownLatch(1);
        ArrayList<Sentences> rezervlist=new ArrayList<>();

        Tadaborzendegi.sendRequest(URLBook.RezervPueshCheck.toString(), "POST",null,body, new ITadaborzendegi() {
            @Override
            public void onSuccess(String response)
            {
                try {
                    JSONObject jsonObject = new JSONObject(response);

                    if(jsonObject.has("data"))
                    {
                        JSONObject Data = jsonObject.getJSONObject("data");
                        int IDR = Data.getInt("id");
                        JSONArray Sentance = Data.getJSONArray("sentences");

                        if(Sentance!=null)
                        {
                            int IDSenNew = -1;
                            int IDSenold = 0;

                            for (int i = 0; i < Sentance.length(); i++)
                            {
                                JSONObject Row = Sentance.getJSONObject(i);

                                IDSenNew = Row.getInt("idseason");
                                if (IDSenold != IDSenNew)
                                {
                                    IDSenNew = Row.getInt("idseason");
                                    IDSenold = Row.getInt("idseason");

                                    rezervlist.add(new Sentences(Row,IDR,true));

                                    if(!Row.getString("document").contains("بِسْمِ ٱللَّهِ ٱلرَّحْمَـٰنِ ٱلرَّحِيم"))
                                    {
                                        Sentences sentences=new Sentences(0,IDSenNew,0,"بِسْمِ ٱللَّهِ ٱلرَّحْمَـٰنِ ٱلرَّحِيمِ","به نام خدواند بخشنده و مهربان",IDR);
                                        rezervlist.add(sentences);
                                    }
                                }
                                rezervlist.add(new Sentences(Row,IDR));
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

        try {
            latch.await();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        return  rezervlist;
    }

    public boolean Read(String IDResrv)
    {
        final boolean[] Status = new boolean[1];
        Status[0]=false;

        CountDownLatch latch = new CountDownLatch(1);

        Map<String, String> headers = new HashMap<>();
        headers.put("ID",String.valueOf(IDResrv));

        Tadaborzendegi.sendRequest(URLBook.UserRead.toString(), "PUT",headers,"{}", new ITadaborzendegi() {
            @Override
            public void onSuccess(String response)
            {
                try {
                    JSONObject jsonObject = new JSONObject(response);
                    if(jsonObject.getInt("statuscode")==200)
                        Status[0] =true;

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

        return  Status[0];
    }

    public ArrayList<Sureh> GetSurehListReport(int BookID)
    {
        ArrayList<Sureh> surehlist=new ArrayList<>();
        CountDownLatch latch = new CountDownLatch(1);

        String Body ="{\"bookID\":"+BookID+",\"userID\":"+ Pipline.UserID +"}";

        Tadaborzendegi.sendRequest(URLBook.SurehListReport.toString(), "POST",null,Body, new ITadaborzendegi() {
            @Override
            public void onSuccess(String response)
            {
                try {
                    JSONObject jsonObject = new JSONObject(response);
                    JSONArray Data = jsonObject.getJSONArray("data");

                    for (int i = 0; i < Data.length(); i++)
                    {
                        JSONObject sureh = Data.getJSONObject(i);
                        surehlist.add(new Sureh(sureh));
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

        return  surehlist;
    }

    public SurehItem GetAyehList(long SurehID, int From, int To, int UserID)
    {
        ArrayList<Ayeh> ayeh=new ArrayList<>();
        ArrayList<Audio> audio =new ArrayList<>();
        CountDownLatch latch = new CountDownLatch(1);

        String Body ="{\"authorID\":1,\"languageID\":"+Pipline.languageIDSureh+",\"seasonID\":"+SurehID+",\"bookID\": 2,\"userID\": "+UserID+",\"fromIndex\": "+From+",\"toIndex\": "+To+"}";

        Tadaborzendegi.sendRequest(URLBook.AyehList.toString(), "POST",null,Body, new ITadaborzendegi() {
            @Override
            public void onSuccess(String response)
            {
                try {
                    JSONObject jsonObject = new JSONObject(response);
                    JSONObject Data = jsonObject.getJSONObject("data");

                    if(Data.has("sentences"))
                    {
                        JSONArray ayehlist = Data.getJSONArray("sentences");
                        for (int i = 0; i < ayehlist.length(); i++)
                        {
                            JSONObject jsonayeh = ayehlist.getJSONObject(i);
                            ayeh.add(new Ayeh(jsonayeh));
                        }

                        if(Data.has("audios"))
                        {
                            JSONArray audiolist = Data.getJSONArray("audios");
                            if(audiolist.length()>0)
                            {
                                audio.add(new Audio(audiolist.getJSONObject(0)));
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

        try {
            latch.await();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        if(audio.size()>0)
            return new SurehItem(ayeh,audio.get(0));
        else
            return new SurehItem(ayeh);
    }

    public void ChangeAtrSureh(long UserID,long ID,boolean Status,int Type)
    {
        CountDownLatch latch = new CountDownLatch(1);

        String Body="";
        String Url = "";

        switch (Type)
        {
            case 1:
                Body = "{\"iduser\": " + UserID + ",\"idseason\": " + ID + ",\"isfavorit\":" + Status + "}";
                Url = URLBook.SurehFavorit.toString();
                break;
            case 2:
                Body = "{\"iduser\": " + UserID + ",\"idseason\": " + ID + ",\"isarchive\":" + Status + "}";
                Url = URLBook.SurehArchive.toString();
                break;
            case 3:
                Body = "{\"iduser\": " + UserID + ",\"idseason\": " + ID + ",\"isseen\":" + Status + "}";
                Url = URLBook.SurehSeen.toString();
                break;
            case 4:
                Body = "{\"iduser\": " + UserID + ",\"idsentence\": " + ID + ",\"isarchive\":" + Status + "}";
                Url = URLBook.AyehArchive.toString();
                break;
            case 5:
                Body = "{\"iduser\": " + UserID + ",\"idsentence\": " + ID + ",\"isfavorit\":" + Status + "}";
                Url = URLBook.AyehFavorit.toString();
                break;
        }

        Tadaborzendegi.sendRequest(Url, "PUT",null,Body, new ITadaborzendegi() {
            @Override
            public void onSuccess(String response)
            {
                latch.countDown();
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
