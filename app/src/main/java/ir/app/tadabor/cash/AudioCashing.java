package ir.app.tadabor.cash;

import android.content.Context;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.net.HttpURLConnection;
import java.net.URL;

import ir.app.tadabor.handler.ImageLoader;

public class AudioCashing {
    Context context;

    public AudioCashing(Context context) {
        this.context = context;
    }
    public String DownloadAudio(long idmedia)
    {
        ImageLoader loaderfile=new ImageLoader();
        return loaderfile.loadAduiAsync(idmedia,context);
    }

}
