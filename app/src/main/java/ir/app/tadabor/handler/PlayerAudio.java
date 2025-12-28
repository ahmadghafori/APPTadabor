package ir.app.tadabor.handler;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;

import androidx.annotation.Nullable;

import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.source.ConcatenatingMediaSource;
import com.google.android.exoplayer2.source.ProgressiveMediaSource;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DefaultDataSourceFactory;

import ir.app.tadabor.API.Service.Media.APIMedia;
import ir.app.tadabor.data.Media.UploadFile;
import ir.app.tadabor.viewdesine.MusicTimelineView;

public class PlayerAudio
{
    private APIMedia apiMedia = new APIMedia();
    private Context context;
    public long mediaId;
    private int totalSegments,currentSegment;
    private long currentSegmentStartMs;
    private long duration;
    private ConcatenatingMediaSource concatenatingMediaSource;
    private Runnable updateSeekbarRunnable;
    private ExoPlayer player;
    private Handler handler = new Handler();
    private MusicTimelineView seek;
    //=====================================================================

    public PlayerAudio(Context context, long mediaId, MusicTimelineView seek)
    {
        this.context = context;
        this.mediaId = mediaId;
        this.seek = seek;
    }

    public void WarmAudio()
    {
        UploadFile uploadFile = apiMedia.GetMedia(mediaId);

        totalSegments = (int) Math.ceil((double) uploadFile.getduration() / 10);
        duration = uploadFile.getduration();

        concatenatingMediaSource = new ConcatenatingMediaSource();
        player = new ExoPlayer.Builder(context).build();
        player.setMediaSource(concatenatingMediaSource);

        currentSegment = 0;

        if(totalSegments>=currentSegment)
        {
            AddVideoPart(currentSegment, GetVideo(mediaId, currentSegment), false);
            currentSegment++;
        }

        if(totalSegments>=currentSegment)
        {
            AddVideoPart(currentSegment, GetVideo(mediaId, currentSegment), false);
            currentSegment++;
        }

        player.prepare();

        player.addListener(new Player.Listener()
        {
            @Override
            public void onMediaItemTransition(@Nullable MediaItem mediaItem, int reason)
            {
                if(totalSegments>=currentSegment)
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
        });

        player.setPlayWhenReady(false);
        player.seekTo(0);
        startSeekbarUpdater();
    }

    public void AddVideoPart(int partIndex, ProgressiveMediaSource value, boolean status)
    {
        if (concatenatingMediaSource.getSize() == partIndex)
        {
            concatenatingMediaSource.addMediaSource(value);
        }
        else
        {
            concatenatingMediaSource.removeMediaSource(partIndex);
            concatenatingMediaSource.addMediaSource(partIndex, value);
        }
    }

    private ProgressiveMediaSource GetVideo(long mediaId,int index)
    {
        String videoUrl = "https://api.tadaborzendegi.ir/mediaapi/api/File/DownloadFilePartAudio?IDMedia=";
        videoUrl += mediaId;
        videoUrl += "&index=" + index;

        Uri nextVideoUri = Uri.parse(videoUrl);

        DataSource.Factory dataSourceFactory = new DefaultDataSourceFactory(context, "user-agent");
        ProgressiveMediaSource mediaSource = new ProgressiveMediaSource.Factory(dataSourceFactory).createMediaSource(MediaItem.fromUri(nextVideoUri));

        return mediaSource;
    }

    public void Play()
    {
        player.play();
    }

    public void Stop()
    {
        player.pause();
    }

    public Boolean Status()
    {
        return  player.isPlaying();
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
                    long currentPosition = (int) (currentSegmentStartMs+currentSegmentPosition);

                    int totalBars = 100;
                    float Dur = (duration*1000);
                    int currentBar = (int)((currentPosition / (float)(duration*1000)) * totalBars);
                    seek.setProgress(currentBar);
                }
                handler.postDelayed(this, 0);
            }
        };
        handler.post(updateSeekbarRunnable);
    }
}
