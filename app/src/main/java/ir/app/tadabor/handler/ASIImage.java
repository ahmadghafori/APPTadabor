package ir.app.tadabor.handler;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.MediaMetadataRetriever;
import android.util.Base64;

import com.google.android.exoplayer2.ui.PlayerView;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

import ir.app.tadabor.API.Service.Media.APIMedia;
import ir.app.tadabor.API.UrlList.UrlService;
import ir.app.tadabor.data.Media.UploadFile;

public class ASIImage
{
    public File DownloadFile(Context context, String fileUrl)
    {
        File audioFile = null;
        try {
            URL url = new URL(fileUrl);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.connect();

            // بررسی موفق بودن اتصال
            if (connection.getResponseCode() != HttpURLConnection.HTTP_OK) {
                return null;
            }

            // ایجاد فایل در حافظه کش
            String fileName = "downloaded_audio_" + System.currentTimeMillis() + ".mp3";
            audioFile = new File(context.getCacheDir(), fileName);

            // نوشتن جریان ورودی در فایل
            InputStream inputStream = connection.getInputStream();
            FileOutputStream outputStream = new FileOutputStream(audioFile);

            byte[] buffer = new byte[4096];
            int bytesRead;
            while ((bytesRead = inputStream.read(buffer)) != -1) {
                outputStream.write(buffer, 0, bytesRead);
            }

            outputStream.close();
            inputStream.close();
            connection.disconnect();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return audioFile;
    }

    public static Bitmap DownloadBitmap(String imageUrl)
    {
        try {
            // باز کردن اتصال به URL
            URL url = new URL(imageUrl);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setDoInput(true);
            connection.connect();

            // دریافت تصویر
            InputStream inputStream = connection.getInputStream();
            Bitmap bitmap = BitmapFactory.decodeStream(inputStream);

            return  bitmap;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public Bitmap GetImage(long IDMedia)
    {
        return  DownloadBitmap(UrlService.Image.toString()+IDMedia);
    }
}
