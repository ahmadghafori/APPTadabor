package ir.app.tadabor.program.Story;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.ui.AspectRatioFrameLayout;
import com.google.android.exoplayer2.ui.PlayerView;
import java.util.ArrayList;
import de.hdodenhof.circleimageview.CircleImageView;
import ir.app.tadabor.API.Service.Cermany.APICermany;
import ir.app.tadabor.R;
import ir.app.tadabor.data.Cermany.Story;
import ir.app.tadabor.handler.ImageLoader;

public class ShowStroy extends AppCompatActivity
{
    private boolean isCancelledanimation=false;
    private ArrayList<Story> stories;
    private ProgressBar[] progressBars;
    private ImageView imagestory,SaveImage,FaworitImage;
    private CircleImageView imagecermany;
    private TextView Nametextview,Discripttextview;
    private PlayerView videoplayer;
    private LinearLayout progressBarContainer,SaveStory,FaworitStory;
    private ObjectAnimator animation;
    private View NextStory,BackStory;
    private FrameLayout loadingProgressBar;



    @SuppressLint("NotifyDataSetChanged")
    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        stories = (ArrayList<Story>) getIntent().getSerializableExtra("storylist");
        setContentView(R.layout.activity_showstory);

        imagestory = findViewById(R.id.imageViewstory);
        Nametextview = findViewById(R.id.textview_story_storyname);
        Discripttextview = findViewById(R.id.textview_story_storydes);
        imagecermany = findViewById(R.id.imageview_story_cermanyimage);
        SaveStory = findViewById(R.id.story_saveuser);
        FaworitStory = findViewById(R.id.story_faworituser);
        SaveImage = findViewById(R.id.story_image_saveuser);
        FaworitImage = findViewById(R.id.story_image_faworituser);
        NextStory = findViewById(R.id.NextStoryRight);
        BackStory = findViewById(R.id.NextStoryLeft);
        progressBarContainer = findViewById(R.id.progressBarContainer);
        videoplayer = findViewById(R.id.videoViewstory);
        videoplayer.setResizeMode(AspectRatioFrameLayout.RESIZE_MODE_ZOOM);

        loadingProgressBar = findViewById(R.id.loadingProgressBar);

        ShowStoryCermany();
    }

    public void ShowStoryCermany()
    {
        SetupProgressBars(stories.size());
        LoadStory(-1,0,1);
    }

    private void SetupProgressBars(int count)
    {
        progressBars = new ProgressBar[count];
        progressBarContainer.removeAllViews();

        for (int i = 0; i < count; i++)
        {
            ProgressBar progressBar = new ProgressBar(this, null, android.R.attr.progressBarStyleHorizontal);
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(0, 8, 1);
            params.setMargins(4, 0, 4, 0);
            progressBar.setLayoutParams(params);
            progressBar.setMax(100);
            progressBar.setProgress(0);
            progressBar.setProgressDrawable(ContextCompat.getDrawable(this, R.drawable.progress_bar_style));
            progressBars[i] = progressBar;
            progressBarContainer.addView(progressBar);
        }
    }

    public void LoadStory(int index_Lates,int index_now,int index_last)
    {
        if(index_now<0 || index_now >= stories.size())
        {
            finish();
        }
        else
        {
            NextStory.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    ProgressFul(index_now);
                    if(stories.get(index_now).isVideo())
                    {
                        videoplayer.getPlayer().stop();
                        videoplayer.getPlayer().seekTo(0);
                    }
                    LoadStory(index_now,index_last,index_last+1);
                }
            });

            BackStory.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    ProgressStart(index_now);
                    ProgressStart(index_Lates);
                    if(stories.get(index_now).isVideo())
                    {
                        videoplayer.getPlayer().stop();
                        videoplayer.getPlayer().seekTo(0);
                    }
                    LoadStory(index_Lates-1,index_Lates,index_now);
                }
            });

            SaveStory.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Story story = stories.get(index_now);
                    APICermany cermany =new APICermany();
                    if(story.isSave())
                    {
                        SaveImage.setBackgroundResource(R.drawable.icon_archivegold);
                        stories.get(index_now).setSave(false);
                        cermany.CermanySave(story.getCermanyID(),false);
                    }
                    else
                    {
                        SaveImage.setBackgroundResource(R.drawable.icon_archivefillgold);
                        stories.get(index_now).setSave(true);
                        cermany.CermanySave(story.getCermanyID(),true);
                    }
                }
            });

            FaworitStory.setOnClickListener(new View.OnClickListener()
            {
                @Override
                public void onClick(View v)
                {
                    APICermany cermany =new APICermany();
                    Story story = stories.get(index_now);
                    if(story.isLike())
                    {
                        FaworitImage.setBackgroundResource(R.drawable.icon_faworitgold);
                        stories.get(index_now).setLike(false);
                        cermany.CermanyLike(story.getCermanyID(),false);
                    }
                    else
                    {
                        FaworitImage.setBackgroundResource(R.drawable.icon_faworitfillgold);
                        stories.get(index_now).setLike(true);
                        cermany.CermanyLike(story.getCermanyID(),true);
                    }
                }
            });

            animateProgressBar(index_Lates,index_now, index_last,10000);
        }
    }


    private void animateProgressBar(int index_Lates,int index_now,int index_last,int Duration)
    {
        if (index_now >= progressBars.length) return;


        loadingProgressBar.setVisibility(View.VISIBLE);

        ProgressBar progressBar = progressBars[index_now];
        animation = ObjectAnimator.ofInt(progressBar, "progress", 0, 100);
        animation.setDuration(Duration);
        animation.setInterpolator(new LinearInterpolator());
        isCancelledanimation = false;
        animation.start();

        final Handler handler = new Handler(Looper.getMainLooper());
        handler.post(() ->
        {
            int Type = GetMedia(index_now);
            loadingProgressBar.setVisibility(View.GONE);
            handler.postDelayed(() ->
            {
                if (!isCancelledanimation && progressBar.getProgress() < 100)
                {
                    Seen(index_now);
                    if(Type==2)
                    {
                        videoplayer.getPlayer().addListener(new Player.Listener()
                        {
                            @Override
                            public void onPlayerError(PlaybackException error)
                            {
                                ProgressFul(index_now);
                            }

                            @Override
                            public void onPlaybackStateChanged(int state)
                            {
                                if (state == Player.STATE_READY)
                                {
                                    long durationMs = videoplayer.getPlayer().getDuration();
                                    if (durationMs != C.TIME_UNSET)
                                    {
                                        int DUR =(int)durationMs;
                                        if(DUR>60000)
                                        {
                                            DUR = 60000;
                                        }
                                        progressBar.setProgress(0);
                                        animation.setDuration(DUR);
                                        animation.start();
                                    }
                                }
                            }
                        });
                    }
                    else
                    {
                        progressBar.setProgress(0);
                        animation.setDuration(Duration);
                        animation.start();
                    }
                }
            }, 100);
        });

        animation.addUpdateListener(new ValueAnimator.AnimatorUpdateListener()
        {
            @Override
            public void onAnimationUpdate(ValueAnimator animation)
            {
                int progress = (int) animation.getAnimatedValue();

                if (isCancelledanimation) return;

                if(progress==100)
                {
                    if(stories.get(index_now).isVideo())
                    {
                        if(videoplayer.getPlayer().isPlaying())
                        {
                            videoplayer.getPlayer().stop();
                            videoplayer.getPlayer().seekTo(0);
                        }
                    }
                    LoadStory(index_now, index_last, index_last + 1);
                }
            }
        });
    }

    public int GetMedia(int index)
    {
        ImageLoader imageLoader =new ImageLoader();
        Story story = stories.get(index);
        imageLoader.loadImageAsync(story.getCermonyImgaeID(), getApplicationContext(), imagecermany,true);
        Nametextview.setText(story.getName());
        Discripttextview.setText(story.getDate());
        return LoadMediaStory(story);
    }

    public int LoadMediaStory(Story story)
    {
        ImageLoader imageLoader=new ImageLoader();
        if(story.isVideo())
        {
            imagestory.setVisibility(View.GONE);
            videoplayer.setVisibility(View.VISIBLE);
            //imageLoader.loadImageAsync(story.getImageID(), getApplicationContext(), videoplayer,false);
            videoplayer.setKeepScreenOn(true);
            return 2;
        }
        else
        {
            imagestory.setVisibility(View.VISIBLE);
            videoplayer.setVisibility(View.GONE);
            imageLoader.loadImageAsync(story.getImageID(), getApplicationContext(), imagestory,false);
            imagestory.setKeepScreenOn(true);
            return 1;
        }
    }

    private void ProgressStart(int index)
    {
        if(index>-1 && index<progressBars.length)
        {
            ProgressBar progressBar = progressBars[index];
            if (animation != null) {
                if (animation.isRunning()) {
                    animation.cancel();
                    isCancelledanimation = true;
                }
                progressBar.setProgress(0);
            }
        }
    }

    private void ProgressFul(int index)
    {
        if(index>-1 && index<progressBars.length)
        {
            ProgressBar progressBar = progressBars[index];
            if (animation != null) {
                if (animation.isRunning()) {
                    animation.cancel();
                    isCancelledanimation = true;
                }
                progressBar.setProgress(100);
            }
        }
    }

    private void Seen(int StoryID)
    {
        Story index = stories.get(StoryID);
        if(!index.isSeen())
        {
            APICermany api = new APICermany();
            api.SeenStory(index.getID());
        }
    }

    @Override
    protected void onDestroy()
    {
        if (animation != null)
        {
            if (animation.isRunning())
            {
                animation.cancel();
            }
            animation = null;
        }

        if (videoplayer != null && videoplayer.getPlayer() != null)
        {
            if (videoplayer.getPlayer().isPlaying())
            {
                videoplayer.getPlayer().stop();
                videoplayer.getPlayer().seekTo(0);
            }
            videoplayer.getPlayer().release();
            videoplayer = null;
        }

        super.onDestroy();
    }

}
