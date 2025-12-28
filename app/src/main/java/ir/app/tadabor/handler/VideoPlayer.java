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

import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.source.ConcatenatingMediaSource;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.ProgressiveMediaSource;
import com.google.android.exoplayer2.ui.PlayerView;
import com.google.android.exoplayer2.upstream.DefaultDataSource;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import ir.app.tadabor.API.Service.Media.APIMedia;
import ir.app.tadabor.R;
import ir.app.tadabor.data.Part;

public class VideoPlayer extends AppCompatActivity {

    /* -------------------- UI -------------------- */
    private PlayerView playerView;
    private SeekBar seekBar;
    private ImageView btnPlay, btnBack, btnLike, logoThumb;

    /* -------------------- Player -------------------- */
    private ExoPlayer player;
    private ConcatenatingMediaSource mediaSource;
    private DefaultDataSource.Factory dataSourceFactory; // ساخته می‌شود در onCreate

    /* -------------------- Data -------------------- */
    private long mediaId;
    private boolean isStory;
    private final APIMedia apiMedia = new APIMedia();

    private final List<Part> parts = new ArrayList<>();
    private int totalParts;
    private long totalDurationMs;
    private long[] windowStartMs; // شروع هر پارت بر حسب ms

    /* -------------------- Memory Window -------------------- */
    private int currentWindow = 0; // پنجره‌ای که در حال پخش است
    private static final int PRELOAD_AHEAD = 2;
    private static final int KEEP_BEHIND = 2;

    /* -------------------- Thread -------------------- */
    private ExecutorService executor;
    private final Handler mainHandler = new Handler();
    private final Handler seekHandler = new Handler();
    private final Runnable seekUpdater = new Runnable() {
        @Override
        public void run() {
            if (player != null && player.isPlaying()) {
                long pos = player.getCurrentPosition() + windowStartMs[currentWindow];
                seekBar.setProgress((int) pos);
                seekHandler.postDelayed(this, 200);
            }
        }
    };

    /* -------------------- Life-Cycle -------------------- */
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.d("VideoPlayer", ">>> onCreate reached <<<");
        setContentView(R.layout.activity_video_player);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);

        /* ---- Intent ---- */
        mediaId = getIntent().getLongExtra("Media_ID", 0L);
        isStory = getIntent().getBooleanExtra("Story", false);
        if (mediaId == 0) {
            Toast.makeText(this, "خطا: ID مدیا ارسال نشده!", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        /* ---- Orientation ---- */
        if (isStory) setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
        else setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE);

        /* ---- Views ---- */
        playerView = findViewById(R.id.playerView);
        seekBar = findViewById(R.id.customSeekBar);
        btnPlay = findViewById(R.id.Imageview_StatusPlayeVideo);
        btnBack = findViewById(R.id.imageview_backvideo);
        btnLike = findViewById(R.id.imageview_likevideo);
        logoThumb = findViewById(R.id.thumbnailvideo);

        /* ---- Player ---- */
        dataSourceFactory = new DefaultDataSource.Factory(this);
        executor = Executors.newSingleThreadExecutor();
        player = new ExoPlayer.Builder(this).build();
        playerView.setPlayer(player);
        mediaSource = new ConcatenatingMediaSource();
        player.setMediaSource(mediaSource);
        player.prepare();

        /* ---- Listeners ---- */
        btnPlay.setOnClickListener(v -> togglePlay());
        btnBack.setOnClickListener(v -> finish());
        playerView.setOnClickListener(v -> togglePlay());

        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            boolean fromUser;
            @Override public void onStartTrackingTouch(SeekBar s) { fromUser = true; }
            @Override public void onStopTrackingTouch(SeekBar s) {
                if (!fromUser) return;
                long targetMs = s.getProgress();
                int part = findPartIndex(targetMs);
                seekToPart(part, targetMs - windowStartMs[part]);
            }
            @Override public void onProgressChanged(SeekBar s, int progress, boolean fromUser) {}
        });

        /* ---- Start ---- */
        loadPartsList();
    }

    /* ========== ۱) دریافت لیست پارت‌ها ========== */
    private void loadPartsList() {
        executor.execute(() -> {
            try {
                List<Part> list = apiMedia.getVideoParts(mediaId);
                if (list == null || list.isEmpty()) throw new Exception("لیست خالی است");
                parts.clear();
                parts.addAll(list);
                totalParts = parts.size();

                windowStartMs = new long[totalParts];
                long sum = 0;
                for (int i = 0; i < totalParts; i++) {
                    windowStartMs[i] = sum;
                    sum += parts.get(i).getdurationSec() * 1000L;
                }
                totalDurationMs = sum;

                mainHandler.post(() -> {
                    seekBar.setMax((int) totalDurationMs);
                    preloadAndPlay(0);
                    seekHandler.post(seekUpdater);
                });

            } catch (Exception e) {
                Log.e("VideoPlayer", "خطا در دریافت لیست پارت‌ها", e);
                mainHandler.post(() -> {
                    Toast.makeText(this, "خطا در دریافت اطلاعات ویدیو", Toast.LENGTH_SHORT).show();
                    finish();
                });
            }
        });
    }

    /* ========== ۲) پیدا کردن شماره پارت ========== */
    private int findPartIndex(long ms) {
        for (int i = 0; i < totalParts - 1; i++)
            if (ms < windowStartMs[i + 1]) return i;
        return totalParts - 1;
    }

    /* ========== ۳) preload & play از پارت مشخص ========== */
    private void preloadAndPlay(int startPart) {
        currentWindow = startPart;
        mediaSource.clear();
        int from = Math.max(0, startPart - KEEP_BEHIND);
        int to = Math.min(totalParts - 1, startPart + PRELOAD_AHEAD);
        for (int i = from; i <= to; i++) mediaSource.addMediaSource(buildSource(i));
        player.prepare();
        player.seekTo(startPart - from, 0);
        player.play();
        animateControlsOut();
    }

    /* ========== ۴) seek دقیق به هر نقطه ========== */
    private void seekToPart(int partIndex, long msInPart) {
        int windowIndex = partIndex - Math.max(0, partIndex - KEEP_BEHIND);
        if (windowIndex < 0 || windowIndex >= mediaSource.getSize()) {
            preloadAndPlay(partIndex);
        }
        player.seekTo(windowIndex, msInPart);
    }

    /* ========== ۵) ساخت منبع یک پارت ========== */
    private MediaSource buildSource(int partIndex) {
        String url = "https://api.tadaborzendegi.ir/mediaapi/api/File/DownloadFilePartVideo?IDMedia="
                + mediaId + "&index=" + partIndex;
        return new ProgressiveMediaSource.Factory(dataSourceFactory)
                .createMediaSource(MediaItem.fromUri(url));
    }

    /* ========== ۶) toggle play/pause ========== */
    private void togglePlay() {
        if (player.isPlaying()) {
            player.pause();
            btnPlay.setImageResource(R.drawable.icon_playvideos);
        } else {
            player.play();
            btnPlay.setImageResource(R.drawable.icon_stopvideo);
        }
    }

    /* ========== ۷) محو کردن لایه‌ها بعد از شروع پخش ========== */
    private void animateControlsOut() {
        logoThumb.animate().alpha(0f).setDuration(500).withEndAction(() -> logoThumb.setVisibility(View.GONE));
    }

    /* ========== ۸) آزادسازی منابع ========== */
    @Override
    public void finish() {
        setResult(RESULT_OK, new Intent().putExtra("liked", false));
        super.finish();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        seekHandler.removeCallbacks(seekUpdater);
        if (player != null) player.release();
        if (executor != null) executor.shutdown();
        getWindow().clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
    }
}