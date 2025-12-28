package ir.app.tadabor.program.Media;

import android.animation.ObjectAnimator;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;

import ir.app.tadabor.R;
import ir.app.tadabor.handler.PlayerAudio;
import ir.app.tadabor.interfaceitem.OnMediaPlayRequest;
import ir.app.tadabor.program.Media.ui.archive.MediaArchiveFragment;
import ir.app.tadabor.program.Media.ui.media.MediaMediaFragment;
import ir.app.tadabor.program.Media.ui.music.MediaMusicFragment;
import ir.app.tadabor.program.Media.ui.person.MediaPersonFragment;
import ir.app.tadabor.program.Media.ui.subjects.MediaSubjectsFragment;
import ir.app.tadabor.viewdesine.MusicTimelineView;

public class Media extends AppCompatActivity implements OnMediaPlayRequest
{
    private BottomNavigationView bottomnavview;
    private int IDItemActive;
    private int IDFragmentLoad;
    private boolean StatusAudio = false;
    MediaViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_media);

        viewModel = new ViewModelProvider(this).get(MediaViewModel.class);
        bottomnavview = findViewById(R.id.menu_view_media);

        if (savedInstanceState == null)
        {
            ChnageFragment(4);
            bottomnavview.setSelectedItemId(R.id.menu_media_media);
        }

        bottomnavview.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener()
        {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item)
            {
                if(item.getItemId()!=IDItemActive)
                {
                    IDItemActive=item.getItemId();
                    switch (item.getItemId())
                    {
                        case R.id.menu_media_person:
                            ChnageFragment(1);
                            bottomnavview.setSelectedItemId(R.id.menu_media_person);
                            break;
                        case R.id.menu_media_titel:
                            ChnageFragment(2);
                            bottomnavview.setSelectedItemId(R.id.menu_media_titel);
                            break;
                        case R.id.menu_media_archive:
                            ChnageFragment(3);
                            bottomnavview.setSelectedItemId(R.id.menu_media_archive);
                            break;
                        case R.id.menu_media_media:
                            ChnageFragment(4);
                            bottomnavview.setSelectedItemId(R.id.menu_media_media);
                            break;
                        case R.id.menu_media_back:
                            if(IDFragmentLoad==4)
                            {
                                finish();
                            }
                            else {
                                ChnageFragment(4);
                                bottomnavview.setSelectedItemId(R.id.menu_media_media);
                            }
                            break;
                    }
                }
                return true;
            }
        });
    }

    private  void ChnageFragment(int ID,int position)
    {

        IDFragmentLoad = ID;
        Fragment fragment=new MediaPersonFragment() ;
        switch (ID)
        {
            case 1:
                fragment=new MediaPersonFragment() ;
                break;
            case 2:
                fragment=new MediaSubjectsFragment();
                break;
            case 3:
                fragment=new MediaArchiveFragment();
                break;
            case 4:
                fragment=new MediaMediaFragment();
                break;
        }

        getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragment_layout_media, fragment)
                .addToBackStack(null)
                .commitAllowingStateLoss();
    }

    private  void ChnageFragment(int ID)
    {
        ChnageFragment(ID,0);
    }

    //==============================================================

    private PlayerAudio audioword;
    private View lastPlayButton;
    private int lastPosition = -1;
    private MusicTimelineView lastSeekBar;

    @Override
    public void onPlay(ir.app.tadabor.data.Media.Media media, MusicTimelineView seekBar, View playButton, int position, ObjectAnimator rotationAnimator)
    {
        try {
            if (audioword != null) {
                audioword.Stop();
                if(rotationAnimator!=null)
                {
                    rotationAnimator.cancel();
                }
            }

            if (lastPosition == position && audioword != null && !audioword.Status())
            {
                if(!StatusAudio) {
                    playButton.setBackgroundResource(R.drawable.icon_stop_media);
                    audioword.Play();
                    StatusAudio = true;
                    if(rotationAnimator!=null)
                    {
                        rotationAnimator.start();
                    }
                }
                else
                {
                    playButton.setBackgroundResource(R.drawable.icon_play_media);
                    audioword.Stop();
                    StatusAudio = false;
                    if(rotationAnimator!=null)
                    {
                        rotationAnimator.cancel();
                    }
                }
                return;
            }

            if (lastPlayButton != null && lastPosition != position)
            {
                lastPlayButton.setBackgroundResource(R.drawable.icon_play_media);
            }

            playButton.setBackgroundResource(R.drawable.icon_stop_media);
            audioword = new PlayerAudio(this, media.getIDFile(), seekBar);
            audioword.WarmAudio();
            audioword.Play();
            StatusAudio = true;

            if(rotationAnimator!=null)
            {
                rotationAnimator.start();
            }

            lastPlayButton = playButton;
            lastPosition = position;
            lastSeekBar = seekBar;

        } catch (Exception ex) {
            Toast.makeText(this, "برای پخش صوت مشکلی پیش آمده", Toast.LENGTH_LONG).show();
        }
    }

    @Override
    public void LoadFragmentMusic(ir.app.tadabor.data.Media.Media media, int position) {
        Bundle args = new Bundle();
        args.putSerializable("media_key", media);
        args.putInt("position",position);
        MediaMusicFragment fragment = new MediaMusicFragment();
        fragment.setArguments(args);

        IDItemActive=5;

        getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragment_layout_media, fragment)
                .addToBackStack(null)
                .commitAllowingStateLoss();
    }

    public void stopAudioIfPlaying() {
        if (audioword != null) {
            audioword.Stop();
            audioword = null;
        }

        if (lastPlayButton != null) {
            lastPlayButton.setBackgroundResource(R.drawable.icon_play_media);
            lastPlayButton = null;
        }

        lastSeekBar = null;
        lastPosition = -1;
    }
}