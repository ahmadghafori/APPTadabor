package ir.app.tadabor.handler;

import android.content.Context;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Handler;
import android.util.Log;
import android.view.View;

import androidx.annotation.Nullable;

import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.source.ConcatenatingMediaSource;
import com.google.android.exoplayer2.source.ProgressiveMediaSource;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DefaultDataSourceFactory;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import ir.app.tadabor.API.Service.Media.APIMedia;
import ir.app.tadabor.R;
import ir.app.tadabor.adapter.AdapterViewAyehList;
import ir.app.tadabor.cash.AudioCashing;
import ir.app.tadabor.data.Media.UploadFile;
import ir.app.tadabor.data.Tadabor.Quran.Audio;
import ir.app.tadabor.data.Tadabor.Quran.AudioAyeh;
import ir.app.tadabor.data.Tadabor.Quran.AudioWord;

public class PlayAduioWordByWord
{
    private APIMedia apiMedia = new APIMedia();
    private Audio audio;
    private AdapterViewAyehList adb;
    private ConcatenatingMediaSource concatenatingMediaSource;
    private Runnable updateSeekbarRunnable;
    private Handler handler = new Handler();
    private ExoPlayer player;
    private Context context;
    private long mediaId;
    private int totalSegments,currentSegment;
    private int currentIndexAyeh,currentIndexWord;
    private long currentSegmentStartMs;


    public PlayAduioWordByWord(Context context,Audio audio,AdapterViewAyehList adb)
    {
        this.context = context;
        this.audio = audio;
        this.adb = adb;

        mediaId = audio.getLink();
    }

    public void WarmAudio()
    {
        currentIndexAyeh =0 ;
        currentIndexWord=0;

        UploadFile uploadFile = apiMedia.GetMedia(audio.getLink());
        totalSegments = (int) Math.ceil((double) uploadFile.getduration() / 10);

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

                    if(currentIndexAyeh<audio.getAyeh().size())
                    {
                        if(currentIndexAyeh<audio.getAyeh().size())
                        {
                            if(currentIndexWord<audio.getAyeh().get(currentIndexAyeh).getWord().size())
                            {
                                AudioWord w =audio.getAyeh().get(currentIndexAyeh).getWord().get(currentIndexWord);

                                if(currentPosition>=w.getStartTime() && currentPosition<=w.getEndTime())
                                {
                                    adb.SetSelectWord(currentIndexAyeh, currentIndexWord);
                                    currentIndexWord++;
                                }
                            }
                            else
                            {
                                currentIndexWord=0;
                                currentIndexAyeh++;
                            }
                        }
                        else
                        {
                            currentIndexWord=0;
                            currentIndexAyeh++;
                        }
                    }
                }
                handler.postDelayed(this, 0);
            }
        };
        handler.post(updateSeekbarRunnable);
    }
}
