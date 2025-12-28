package ir.app.tadabor;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.DownloadManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Color;
import android.graphics.SweepGradient;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.Settings;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import android.view.animation.DecelerateInterpolator;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

import ir.app.tadabor.API.Service.Person.APIPerson;
import ir.app.tadabor.data.Pipline;
import ir.app.tadabor.data.Update.UpdateInfo;
import ir.app.tadabor.data.User;
import ir.app.tadabor.database.DatabaseHelper;
import ir.app.tadabor.handler.ScreenUtils;
import ir.app.tadabor.program.Login.LoginUser;

public class Splash extends AppCompatActivity
{
    private SplashViewModel viewModel;
    private CircleProgressView circleProgressView;
    private Button DownlaodAPP;
    private TextView TextTitel;


    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        //Load Private Url
        Uri data = getIntent().getData();
        if (data != null) {
            String id = data.getLastPathSegment(); // مثلاً "123"
            String type = data.getQueryParameter("type"); // مثلاً "friend"

            String ss = "id="+id+"-type="+type;

            Toast.makeText(getApplicationContext(),ss,Toast.LENGTH_LONG).show();
        }
        //===================================

        hideSystemUI();

        circleProgressView = findViewById(R.id.circleProgressView);
        circleProgressView.setProgress(0); // تغییر درصد به 30

        Pipline.APPV = "3.9";

        DownlaodAPP = findViewById(R.id.Button_DownloadAPP);
        TextTitel = findViewById(R.id.TextView_TitelDownload);
        DownlaodAPP.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                if(Pipline.URLFile.length()>0)
                {
                    Activity activity = (Activity) v.getContext();
                    ScreenUtils.keepScreenOn(activity);

                    TextTitel.setText("سیستم در حال دانلود نسخه جدید است ...");
                    DownlaodAPP.setEnabled(false);
                    DownlaodAPP.setBackgroundResource(R.drawable.item_button_downloadappdisibale);
                    downloadApk(Pipline.URLFile);
                }
            }
        });

        viewModel = new ViewModelProvider(this).get(SplashViewModel.class);
        viewModel.getUpdateInfo().observe(this, new Observer<UpdateInfo>()
        {
            @Override
            public void onChanged(UpdateInfo updateInfo)
            {
                if(updateInfo!=null)
                {
                    Pipline.URLFile = updateInfo.getUrl();
                    if(updateInfo.getVersion().toString().trim().equals(Pipline.APPV.toString().trim()))
                    {
                        DatabaseHelper db = new DatabaseHelper(getApplicationContext());
                        SQLiteDatabase slb = db.getWritableDatabase();
                        db.onCreate(slb);

                        List<User> userlist = db.getAllUsers();
                        if (userlist != null)
                        {
                            if (userlist.size() > 0)
                            {
                                User userrow = userlist.get(0);

                                APIPerson personapi =new APIPerson();
                                int personID = userrow.getPersonId();

                                Pipline.profile = personapi.GetPerson(Integer.toString(personID));
                                if(Pipline.profile.getId()==personID)
                                {
                                    LoadMain(Integer.toString(userrow.getId()), Integer.toString(userrow.getPersonId()));
                                }
                                else
                                {
                                    LoadLogin();
                                }
                            } else {
                                LoadLogin();
                            }
                        } else {
                            LoadLogin();
                        }
                    }
                    else
                    {
                        DownlaodAPP.setVisibility(View.VISIBLE);
                        TextTitel.setVisibility(View.VISIBLE);
                    }
                }
            }
        });

        viewModel.GetDataUpdate();
    }

    @Override
    protected void onResume()
    {
        super.onResume();
        hideSystemUI();
    }

    private void hideSystemUI()
    {
        View decorView = getWindow().getDecorView();
        decorView.setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
                        | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                        | View.SYSTEM_UI_FLAG_FULLSCREEN
                        | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
                        | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                        | View.SYSTEM_UI_FLAG_LAYOUT_STABLE
        );
    }

    private void downloadApk(String downloadUrl)
    {
        new Thread(() ->
        {
            try
            {
                URL url = new URL(downloadUrl);
                HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                connection.connect();

                int fileLength = connection.getContentLength();

                File apkFile = new File(getExternalFilesDir(null), "update.apk");
                InputStream input = new BufferedInputStream(url.openStream());
                OutputStream output = new FileOutputStream(apkFile);

                byte[] data = new byte[4096];
                long total = 0;
                int count;

                while ((count = input.read(data)) != -1)
                {
                    total += count;
                    if (fileLength > 0)
                    {
                        int progress = (int) (total * 100 / fileLength);
                        runOnUiThread(() ->
                        {
                            circleProgressView.setProgress(progress);
                        });
                    }
                    output.write(data, 0, count);
                }

                output.flush();
                output.close();
                input.close();

                runOnUiThread(() -> {
                    ScreenUtils.allowScreenSleep(Splash.this);
                    installApk(apkFile);
                });
            }
            catch (Exception e)
            {
                e.printStackTrace();
            }
        }).start();
    }

    private void installApk(File apkFile)
    {
        Intent intent = new Intent(Intent.ACTION_VIEW);
        Uri apkUri = FileProvider.getUriForFile(this, getPackageName() + ".provider", apkFile);
        intent.setDataAndType(apkUri, "application/vnd.android.package-archive");
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_GRANT_READ_URI_PERMISSION);
        startActivity(intent);

        finishAffinity();
    }

    private void LoadLogin(){
        Intent intent = new Intent(getApplicationContext(), LoginUser.class);
        intent.putExtra("UserID","");
        Pipline.UserID = "";
        startActivity(intent);
        finish();
    }

    private void LoadMain(String UserID,String PersonID)
    {
        Intent intent = new Intent(getApplicationContext(), MainActivity.class);

        intent.putExtra("UserID",  UserID);
        intent.putExtra("PersonID",  PersonID);

        Pipline.UserID = UserID;
        Pipline.PersonID = PersonID;

        startActivity(intent);
        finish();
    }

}
