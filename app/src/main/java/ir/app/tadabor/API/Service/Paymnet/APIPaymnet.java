package ir.app.tadabor.API.Service.Paymnet;

import static ir.app.tadabor.data.Pipline.UserID;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;

import ir.app.tadabor.API.Connection.ITadaborzendegi;
import ir.app.tadabor.API.Connection.Tadaborzendegi;
import ir.app.tadabor.API.Service.Book.URLBook;
import ir.app.tadabor.data.Book.Sentences;

public class APIPaymnet
{
    public String PaymentUrl(int Amount,String OrderID)
    {
        String body = "{\"orderId\": \""+OrderID+"\",\"amount\": "+Amount+",\"description\": \"NO desc\",\"gatewayId\": \"zarinpal\"}";
        CountDownLatch latch = new CountDownLatch(1);
        final String[] result = {""};

        Tadaborzendegi.sendRequest(URLPayment.Payment.toString(), "POST",null,body, new ITadaborzendegi()
        {
            @Override
            public void onSuccess(String response)
            {
                try {
                    JSONObject jsonObject = new JSONObject(response);
                    if(jsonObject.has("data"))
                    {
                        JSONObject Data = jsonObject.getJSONObject("data");
                        boolean isSuccess  = Data.getBoolean("isSuccess");
                        if(isSuccess)
                        {
                            result[0] = Data.getString("url");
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

        return result[0];
    }
}
