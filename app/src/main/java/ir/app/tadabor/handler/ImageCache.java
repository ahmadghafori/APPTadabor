package ir.app.tadabor.handler;

import android.graphics.Bitmap;
import android.util.LruCache;
import java.util.HashMap;

public class ImageCache
{
    private Object cache;
    private final HashMap<Long, Bitmap> fallbackCache = new HashMap<>();

    public ImageCache()
    {
        try
        {
            int cacheSize = (int) (Runtime.getRuntime().maxMemory() / 8);
            cache = new LruCache<Long, Bitmap>(cacheSize)
            {
                @Override
                protected int sizeOf(Long key, Bitmap value)
                {
                    return value.getByteCount() / 1024;
                }
            };
        }
        catch (NoClassDefFoundError e)
        {
            cache = null;
        }
    }

    public Bitmap getFromCache(long IDMedia)
    {
        if (cache instanceof LruCache)
        {
            return ((LruCache<Long, Bitmap>) cache).get(IDMedia);
        }
        else
        {
            return fallbackCache.get(IDMedia);
        }
    }

    public void saveToCache(long IDMedia, Bitmap bitmap) {
        if (cache instanceof LruCache) {
            ((LruCache<Long, Bitmap>) cache).put(IDMedia, bitmap);
        } else {
            fallbackCache.put(IDMedia, bitmap);
        }
    }
}
