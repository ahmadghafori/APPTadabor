package ir.app.tadabor.API.Service.User;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CountDownLatch;

import ir.app.tadabor.API.Connection.ITadaborzendegi;
import ir.app.tadabor.API.Connection.Tadaborzendegi;
import ir.app.tadabor.data.Usermanagement.LoginUserPhone;

public class APILogin
{
    public void CreateSession()
    {
        CountDownLatch latch = new CountDownLatch(1);

        try
        {
            Tadaborzendegi.sendRequest(URLUser.CreateSession.toString(), "GET",null,"{}", new ITadaborzendegi()
            {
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
        }
        catch (Exception ex) {}

        try {
            latch.await();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public LoginUserPhone LoginUser(String Phone)
    {
        final LoginUserPhone[] result = new LoginUserPhone[1];
        CountDownLatch latch = new CountDownLatch(1);

        try
        {
            Map<String, String> headers = new HashMap<>();
            headers.put("Phone",String.valueOf(Phone));

            Tadaborzendegi.sendRequest(URLUser.Login.toString(), "POST",headers,"{}", new ITadaborzendegi()
            {
                @Override
                public void onSuccess(String response)
                {
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        result[0] = new LoginUserPhone(jsonObject);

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

    public LoginUserPhone LoginUserCode(String Phone,String Code)
    {
        final LoginUserPhone[] result = new LoginUserPhone[1];
        CountDownLatch latch = new CountDownLatch(1);

        try
        {
            Map<String, String> headers = new HashMap<>();
            headers.put("Phone",String.valueOf(Phone));
            headers.put("Code",String.valueOf(Code));

            Tadaborzendegi.sendRequest(URLUser.LoginCode.toString(), "POST",headers,"{}", new ITadaborzendegi()
            {
                @Override
                public void onSuccess(String response)
                {
                    try
                    {
                        JSONObject jsonObject = new JSONObject(response);
                        result[0] = new LoginUserPhone(jsonObject);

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

    public LoginUserPhone RegisterUser(String Name,String Family,String Phone)
    {
        final LoginUserPhone[] result = new LoginUserPhone[1];
        CountDownLatch latch = new CountDownLatch(1);

        try
        {

            String Body = "{\"phone\":\""+Phone+"\",\"name\":\""+Name+"\",\"family\":\""+Family+"\"}";

            Tadaborzendegi.sendRequest(URLUser.Register.toString(), "POST",null,Body, new ITadaborzendegi()
            {
                @Override
                public void onSuccess(String response)
                {
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        result[0] = new LoginUserPhone(jsonObject);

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
