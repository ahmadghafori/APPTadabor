package ir.app.tadabor.handler;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.widget.Toast;

import ir.app.tadabor.API.UrlList.UrlService;

public class ShareHelper {

    private final Context context;

    public ShareHelper(Context context) {
        this.context = context;
    }

    public String ShareLinkCermany(int IDCermany)
    {
        return UrlService.Share.toString()+"?type=cermany&id="+String.valueOf(IDCermany);
    }

    public void share(String title, String message, String customLink)
    {
        message = message.replace("\n\n", "\n");

        String shareText =  message + "\n" + customLink;

        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_SUBJECT, title);
        shareIntent.putExtra(Intent.EXTRA_TEXT, shareText);

        // نمایش مودال انتخاب برنامه سفارشی
        Intent chooser = Intent.createChooser(shareIntent, "اشتراک‌گذاری با...");
        context.startActivity(chooser);
    }

    // بررسی نصب بودن اپ خاص
    public boolean isAppInstalled(String packageName)
    {
        PackageManager pm = context.getPackageManager();
        try
        {
            pm.getPackageInfo(packageName, PackageManager.GET_ACTIVITIES);
            return true;
        }
        catch (PackageManager.NameNotFoundException e)
        {
            return false;
        }
    }

    // اجرای لینک اختصاصی اپ در صورت نصب
    public void openCustomAppLink(String link)
    {
        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(link));
        if (intent.resolveActivity(context.getPackageManager()) != null)
        {
            context.startActivity(intent);
        }
        else
        {
            Toast.makeText(context, "اپ موردنظر نصب نیست.", Toast.LENGTH_SHORT).show();
        }
    }
}
