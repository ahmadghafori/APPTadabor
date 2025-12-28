package ir.app.tadabor.API.Connection;

import android.os.Build;

import androidx.annotation.RequiresApi;

import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

import kotlin.Unit;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;


public class Tadaborzendegi
{
    private static final MediaType JSON = MediaType.parse("application/json; charset=utf-8");
    private static final OkHttpClient client = new OkHttpClient.Builder().cookieJar(new CookieManager()).build();

    public static void sendRequest(String url, String method, Map<String, String> headers, String requestBody, ITadaborzendegi callback)
    {
        Request.Builder requestBuilder = new Request.Builder().url(url);
        if (headers != null)
        {
            for (Map.Entry<String, String> entry : headers.entrySet())
            {
                requestBuilder.addHeader(entry.getKey(), entry.getValue());
            }
        }

        RequestBody body = requestBody != null ? RequestBody.create(requestBody, JSON) : null;
        switch (method.toUpperCase()) {
            case "GET":
                requestBuilder.get();
                break;
            case "POST":
                requestBuilder.post(body);
                break;
            case "PUT":
                requestBuilder.put(body);
                break;
            case "DELETE":
                requestBuilder.delete(body);
                break;
            default:
                throw new IllegalArgumentException("متد درخواست نامعتبر است: " + method);
        }

        Request request = requestBuilder.build();

        client.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                callback.onFailure(e);
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                if (response.isSuccessful()) {
                    String responseData = response.body().string();
                    callback.onSuccess(responseData);
                } else {
                    callback.onFailure(new IOException("خطا در پاسخ: " + response.code()));
                }
            }
        });
    }
}
