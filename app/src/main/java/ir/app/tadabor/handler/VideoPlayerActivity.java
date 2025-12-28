package ir.app.tadabor.handler;


import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.source.ClippingMediaSource;
import com.google.android.exoplayer2.source.ConcatenatingMediaSource;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.ProgressiveMediaSource;
import com.google.android.exoplayer2.ui.AspectRatioFrameLayout;
import com.google.android.exoplayer2.ui.PlayerView;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DefaultDataSource;
import com.google.android.exoplayer2.upstream.DefaultDataSourceFactory;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import ir.app.tadabor.API.Service.Cermany.APICermany;
import ir.app.tadabor.API.Service.Media.APIMedia;
import ir.app.tadabor.R;
import ir.app.tadabor.data.Cermany.CermanyDetails;
import ir.app.tadabor.data.Media.UploadFile;
import ir.app.tadabor.interfaceitem.OnItemClick;
import ir.app.tadabor.interfaceitem.OnLikeClick;
import ir.app.tadabor.program.Cermany.CermanyViewModel;

public class VideoPlayerActivity extends AppCompatActivity
{
    private SeekBar seekBar;
    private Handler handler = new Handler();
    private Runnable updateSeekbarRunnable;
    private long totalVideoDurationMs = 60000;
    private long currentSegmentStartMs = 0;


    private ExoPlayer player;
    private ExecutorService executorService;
    private int currentSegment = 1;
    private long mediaId;
    private int cermanyId;
    private int activityID;
    private int duration;
    private boolean isStory;
    private APIMedia apiMedia = new APIMedia();
    private APICermany apicermany = new APICermany();
    private int totalSegments,position;
    private boolean StatusPlayer =false;
    private boolean StatusLike = false;
    private SeekBar videoSeekBar;
    private ImageView[] Sound=new ImageView[5];
    private ImageView StatusPlayImage,LogoPlayer;
    private PlayerView playerView;
    private boolean isFullScreen = false;
    private CermanyViewModel viewModel;
    private ConcatenatingMediaSource concatenatingMediaSource;

    private boolean needSeek =false;
    private int seekSegment = -1;

    private boolean LoadVideo = true;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);

        ScreenUtils.keepScreenOn(this);

        mediaId = getIntent().getLongExtra("Media_ID", 0L);
        cermanyId = getIntent().getIntExtra("Cermany_ID", 0);
        activityID = getIntent().getIntExtra("Activity_ID", 0);
        position = getIntent().getIntExtra("position", 0);
        isStory = getIntent().getBooleanExtra("Story", false);

        if (mediaId <= 0)
        {
            Toast.makeText(this, "خطا: ID مدیا ارسال نشده!", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        if(activityID==0)
        {
            setContentView(R.layout.activity_video_player);
        }

        FullScreen();

        player = new ExoPlayer.Builder(this).build();

        playerView = findViewById(R.id.playerView);
        LogoPlayer = findViewById(R.id.thumbnailvideo);

        LogoPlayer.setAlpha(1f);
        playerView.setAlpha(0f);

        playerView.setPlayer(player);

        executorService = Executors.newSingleThreadExecutor();

        StatusPlayImage = findViewById(R.id.Imageview_StatusPlayeVideo);
        seekBar = findViewById(R.id.customSeekBar);

        Sound[0] = findViewById(R.id.ImageView_Sound1);
        Sound[1] = findViewById(R.id.ImageView_Sound2);
        Sound[2] = findViewById(R.id.ImageView_Sound3);
        Sound[3] = findViewById(R.id.ImageView_Sound4);
        Sound[4] = findViewById(R.id.ImageView_SoundMute);

        ImageView changesize = findViewById(R.id.ImageView_maxminvideo);
        changesize.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                if(isFullScreen)
                {
                    changesize.setBackgroundResource(R.drawable.icon_maxvideo);
                    playerView.setResizeMode(AspectRatioFrameLayout.RESIZE_MODE_FIT);
                    isFullScreen = false;
                }
                else
                {
                    changesize.setBackgroundResource(R.drawable.icon_minvideo);
                    playerView.setResizeMode(AspectRatioFrameLayout.RESIZE_MODE_FILL);
                    isFullScreen = true;
                }
            }
        });

        ImageView back = findViewById(R.id.imageview_backvideo);
        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        ImageView like = findViewById(R.id.imageview_likevideo);
        if(cermanyId>0)
        {
            CermanyDetails cermany = apicermany.GetCermanyDetails(cermanyId, 0);
            if(cermany.isFavorite())
            {
                like.setBackgroundResource(R.drawable.icon_likevideofill);
                StatusLike = true;
            }
            else
            {
                like.setBackgroundResource(R.drawable.icon_likevideo);
                StatusLike = false;
            }
        }

        viewModel = new ViewModelProvider(this).get(CermanyViewModel.class);

        like.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(StatusLike)
                {
                    like.setBackgroundResource(R.drawable.icon_likevideo);
                    StatusLike = false;
                    if(cermanyId>0) {
                        apicermany.CermanyLike(cermanyId, false);
                    }
                }
                else
                {
                    like.setBackgroundResource(R.drawable.icon_likevideofill);
                    StatusLike = true;
                    if(cermanyId>0) {
                        apicermany.CermanyLike(cermanyId, true);
                    }
                }
                viewModel.setLiked(StatusLike);
            }
        });

        playerView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(StatusPlayer)
                {
                    player.pause();
                    ChnageImageVideoStatus();
                }
                else
                {
                    player.play();
                    ChnageImageVideoStatus();
                }
            }
        });

        fetchVideoMetadata();

        if (isStory)
        {
            setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
            playerView.setResizeMode(AspectRatioFrameLayout.RESIZE_MODE_FILL);
            like.setVisibility(View.GONE);
            changesize.setVisibility(View.GONE);
        }
    }

    private void fetchVideoMetadata()
    {
        executorService.execute(() ->
        {
            try
            {
                UploadFile uploadFile = apiMedia.GetMedia(mediaId);
                //totalSegments = uploadFile.getPartSize();
                totalSegments = (int) Math.ceil((double) uploadFile.getduration() / 10);
                duration = uploadFile.getduration();
                totalVideoDurationMs = (duration*1000);
                seekBar.setMax((int) totalVideoDurationMs);

                seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener()
                {
                    boolean userSeeking = false;

                    @Override
                    public void onStartTrackingTouch(SeekBar seekBar) {
                        userSeeking = true; // کاربر شروع به کشیدن کرد
                    }

                    @Override
                    public void onStopTrackingTouch(SeekBar seekBar)
                    {
                        int milliseconds = seekBar.getProgress();
                        int seconds = milliseconds / 1000;
                        int part = seconds / 10 + 1;

                        LoadVideo = false;
                        //AddVideoPart(currentSegment,GetVideo(mediaId,part),true);
                    }

                    @Override
                    public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                        if (!userSeeking) {
                            // به روزرسانی وضعیت پخش (اگر نیاز دارید)
                        }
                    }
                });

                if (totalSegments > 0)
                {
                    runOnUiThread(this::setupStreaming);
                }
                else
                {
                    runOnUiThread(() -> Toast.makeText(this, "اطلاعات ویدیو نامعتبر است!", Toast.LENGTH_SHORT).show());
                }
            }
            catch (Exception e)
            {
                Log.e("VideoPlayer", "خطا در دریافت متادیتا: " + e.getMessage());
            }
        });
    }

    private void setupStreaming()
    {
        try
        {
            concatenatingMediaSource = new ConcatenatingMediaSource();
            player.setMediaSource(concatenatingMediaSource);

            AddVideoPart(0,GetVideo(mediaId, 0),false);
            AddVideoPart(1,GetVideo(mediaId, 1),false);

            currentSegment = 2;

            player.prepare();
            SeekToPart(0);
            ChnageImageVideoStatus();

            player.addListener(new Player.Listener()
            {
                @Override
                public void onTimelineChanged(Timeline timeline, int reason)
                {
                    if (needSeek && seekSegment >= 0 && seekSegment < timeline.getWindowCount()) {
                        // اطمینان از این که مدیاسورس واقعا توی لیست اومده
                        player.seekTo(seekSegment, 0);
                        player.play();
                        needSeek = false;
                        currentSegment = seekSegment;
                        seekSegment = -1;
                    }
                }

                @Override
                public void onMediaItemTransition(@Nullable MediaItem mediaItem, int reason)
                {
                    if(LoadVideo)
                    {
                        AddVideoPart(currentSegment, GetVideo(mediaId, currentSegment),false);
                        currentSegment++;
                    }
                }

                @Override
                public void onPositionDiscontinuity(Player.PositionInfo oldPosition,Player.PositionInfo newPosition,int reason)
                {
                    if (oldPosition.windowIndex != newPosition.windowIndex)
                    {
                        Timeline.Window window = new Timeline.Window();
                        player.getCurrentTimeline().getWindow(oldPosition.windowIndex, window);

                        long previousDurationMs = window.getDurationMs();
                        currentSegmentStartMs += previousDurationMs;
                    }
                }

                @Override
                public void onPlaybackStateChanged(int state)
                {
                    if (state == Player.STATE_READY && player.getPlayWhenReady())
                    {
                        playerView.animate().alpha(1f).setDuration(1200).start();
                        LogoPlayer.animate().alpha(0f).setDuration(1200).withEndAction(() -> LogoPlayer.setVisibility(View.GONE)).start();

                        startSeekbarUpdater();
                    }
                }
            });

            player.setPlayWhenReady(true);
        }
        catch (Exception e)
        {
            Log.e("VideoPlayer", "خطا در پخش ویدیو: " + e.getMessage());
        }
    }

    public void SeekToPart(int partIndex)
    {
        player.seekTo(partIndex);
        player.play();
    }

    public void AddVideoPart(int partIndex, ProgressiveMediaSource value,boolean status)
    {
        /*while (concatenatingMediaSource.getSize() < partIndex)
        {
            concatenatingMediaSource.addMediaSource(createEmptyMediaSource());
        }*/

        if (concatenatingMediaSource.getSize() == partIndex)
        {
            concatenatingMediaSource.addMediaSource(value);
        }
        else
        {
            concatenatingMediaSource.removeMediaSource(partIndex);
            concatenatingMediaSource.addMediaSource(partIndex, value);
        }

        if(status)
        {
            needSeek = true;
            seekSegment = partIndex;
        }
    }

    private void waitForTimelineUpdateAndSeek(int partIndex)
    {
        currentSegment = concatenatingMediaSource.getSize();
        LoadVideo = true;
        SeekToPart(currentSegment - 1);
    }

    public MediaSource createEmptyMediaSource()
    {
        return new ClippingMediaSource(new ProgressiveMediaSource.Factory(new DefaultDataSource.Factory(getApplicationContext()))
                .createMediaSource(MediaItem.fromUri(Uri.EMPTY)),0,0);
    }

    private ProgressiveMediaSource GetVideo(long mediaId,int index)
    {
        String videoUrl = "https://api.tadaborzendegi.ir/mediaapi/api/File/DownloadFilePartVideo?IDMedia=";
        videoUrl += mediaId;
        videoUrl += "&index=" + index;

        Uri nextVideoUri = Uri.parse(videoUrl);

        DataSource.Factory dataSourceFactory = new DefaultDataSourceFactory(this, "user-agent");
        ProgressiveMediaSource mediaSource = new ProgressiveMediaSource.Factory(dataSourceFactory).createMediaSource(MediaItem.fromUri(nextVideoUri));

        return mediaSource;
    }

    private void ChnageImageVideoStatus()
    {
        if(StatusPlayer)
        {
            runOnUiThread(() ->
            {
                StatusPlayImage.setBackgroundResource(R.drawable.icon_playvideos);
            });
            StatusPlayer = false;
        }
        else
        {
            runOnUiThread(() ->
            {
                StatusPlayImage.setBackgroundResource(R.drawable.icon_stopvideo);
            });
            StatusPlayer = true;
        }
    }

    private void FullScreen()
    {
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,WindowManager.LayoutParams.FLAG_FULLSCREEN);

        if (getSupportActionBar() != null)
        {
            getSupportActionBar().hide();
        }

        View decorView = getWindow().getDecorView();
        decorView.setSystemUiVisibility(View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
                | View.SYSTEM_UI_FLAG_FULLSCREEN
                | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
                | View.SYSTEM_UI_FLAG_LAYOUT_STABLE);
    }

    private void startSeekbarUpdater()
    {
        updateSeekbarRunnable = new Runnable()
        {
            @Override
            public void run()
            {
                if (player != null && player.isPlaying())
                {
                    long currentSegmentPosition = player.getCurrentPosition();

                    seekBar.setProgress((int) (currentSegmentStartMs+currentSegmentPosition));
                }
                handler.postDelayed(this, 100);
            }
        };
        handler.post(updateSeekbarRunnable);
    }

    @Override
    public void onBackPressed() {
        releaseMediaPlayer();
        super.onBackPressed();
    }

    @Override
    protected void onDestroy() {
        releaseMediaPlayer();
        super.onDestroy();
    }

    private void releaseMediaPlayer()
    {
        if (player != null)
        {
            if (player.isPlaying())
            {
                player.stop();
            }
            player.release();
            player = null;
        }
        ScreenUtils.allowScreenSleep(this);
    }

    @Override
    public void finish()
    {
        Intent resultIntent = new Intent();
        resultIntent.putExtra("liked", !StatusLike);
        setResult(RESULT_OK, resultIntent);
        ScreenUtils.allowScreenSleep(this);
        super.finish();
    }
}
