package ir.app.tadabor.handler;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import android.view.View;
import android.widget.ImageView;

import androidx.annotation.RequiresApi;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.request.RequestOptions;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.SimpleExoPlayer;
import com.google.android.exoplayer2.ui.PlayerView;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import de.hdodenhof.circleimageview.CircleImageView;
import ir.app.tadabor.API.UrlList.UrlService;
import ir.app.tadabor.R;
import ir.app.tadabor.data.Pipline;
import jp.wasabeef.glide.transformations.RoundedCornersTransformation;

public class ImageLoader
{
    private  final ExecutorService executorService = Executors.newFixedThreadPool(3);
    private  final Handler mainHandler = new Handler(Looper.getMainLooper());

    private  final ImageCache imageCache =new ImageCache();

    private  void saveToDisk(Context context, long IDMedia, Bitmap bitmap)
    {
        try
        {
            File cacheFile = getCacheFile(context, IDMedia);
            FileOutputStream fos = new FileOutputStream(cacheFile);
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, fos);
            fos.close();
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }

    private  File getCacheFile(Context context, long IDMedia)
    {
        File cacheDir = context.getCacheDir();
        return new File(cacheDir, "img_" + IDMedia + ".png");
    }

    private  File getCacheFileAduio(Context context, long IDMedia)
    {
        File cacheDir = context.getCacheDir();
        return new File(cacheDir, "aduio_" + IDMedia + ".mp3");
    }

    public String loadAduiAsync(long IDMedia, Context context)
    {
        File cacheFile = getCacheFileAduio(context, IDMedia);
        if (cacheFile.exists())
        {
            return cacheFile.getAbsolutePath();
        }

        ASIImage aduio = new ASIImage();
        File vfile = aduio.DownloadFile(context,(UrlService.AudioFull.toString()+Long.toString(IDMedia)));
        return  vfile.getAbsolutePath();
    }

    public void loadImageAsync(long IDMedia, Context context, ImageView imageView,boolean back)
    {
        loadImageAsync(IDMedia,context,imageView,back,0);
    }

    private void LoadImageByGlide(Context context,Bitmap image,ImageView imageView,int type)
    {
        switch (type)
        {
            case  0:
                Glide.with(context).load(image).into(imageView);
                break;
            case 1:
                float corners =  context.getResources().getDimension(R.dimen.border_corners_news);

                Glide.with(context).load(image).apply(new RequestOptions()
                        .transform(new CenterCrop(), new RoundedCornersTransformation((int)corners, 1))
                        .placeholder(R.drawable.image_logo).diskCacheStrategy(DiskCacheStrategy.ALL)).into(imageView);
                break;
        }
    }

    public void loadImageAsync(long IDMedia, Context context, ImageView imageView, boolean back, int Type)
    {
        Bitmap cachedBitmap = imageCache.getFromCache(IDMedia);
        if (cachedBitmap != null)
        {
            LoadImageByGlide(context, cachedBitmap, imageView, Type);
            return;
        }

        File cacheFile = getCacheFile(context, IDMedia);
        if (cacheFile.exists())
        {
            Bitmap imagedisk = BitmapFactory.decodeFile(cacheFile.getAbsolutePath());
            LoadImageByGlide(context, imagedisk, imageView, Type);
            return;
        }

        Runnable loadTask = () -> {
            ASIImage img = new ASIImage();
            Bitmap bitmap = img.GetImage(IDMedia);
            if (bitmap != null)
            {
                imageCache.saveToCache(IDMedia, bitmap);
                saveToDisk(context, IDMedia, bitmap);
                mainHandler.post(() -> LoadImageByGlide(context, bitmap, imageView, Type));
            }
        };

        if (back)
            executorService.execute(loadTask);
        else
            new Thread(loadTask).start(); // همچنان در بک‌گراند ولی بدون صف executorService
    }

    public static void LoadAvatar(Context context, View view)
    {
         ImageView imageView = view.findViewById(R.id.image_navigation_profile);
        if(Pipline.Avatar.length()==0) {
            float corners = 100;

            Glide.with(context).load(R.drawable.tadaboriconsplash).apply(new RequestOptions()
                    .transform(new CenterCrop(), new RoundedCornersTransformation((int) corners, 1))
                    .placeholder(R.drawable.image_logo).diskCacheStrategy(DiskCacheStrategy.ALL)).into(imageView);
        }
    }

}
