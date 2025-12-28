package ir.app.tadabor.program.Media.ui.music;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.request.RequestOptions;

import ir.app.tadabor.R;
import ir.app.tadabor.data.Media.Media;
import ir.app.tadabor.interfaceitem.OnMediaPlayRequest;
import ir.app.tadabor.viewdesine.MusicTimelineView;
import jp.wasabeef.blurry.Blurry;
import jp.wasabeef.glide.transformations.RoundedCornersTransformation;


public class MediaMusicFragment extends Fragment
{
    private Media media;
    private int position;
    private MusicTimelineView seek;
    private OnMediaPlayRequest callback;
    private ObjectAnimator rotationAnimator;

    @Override
    public void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);

        if (getArguments() != null) {
            media = (Media) getArguments().getSerializable("media_key");
            position = getArguments().getInt("position");
        }
    }

    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState)
    {
        seek = view.findViewById(R.id.musicTimeline_music);
        ImageView playaduio = view.findViewById(R.id.imageview_mdeia_music_status);
        ImageView avatar = view.findViewById(R.id.imageview_mdeia_music_image);

        ImageView background = view.findViewById(R.id.imageview_background_blur_background);

        TextView textview_titel = view.findViewById(R.id.textview_mdeia_music_name);
        TextView textview_name = view.findViewById(R.id.textview_mdeia_music_singer);


        Glide.with(this).load(media.getAvatar()).circleCrop().into(avatar);
        rotationAnimator = ObjectAnimator.ofFloat(avatar, "rotation", 0f, 360f);
        rotationAnimator.setDuration(20000); // مدت زمان یک دور چرخش به میلی‌ثانیه (20 ثانیه)
        rotationAnimator.setRepeatCount(ObjectAnimator.INFINITE);
        rotationAnimator.setInterpolator(new LinearInterpolator()); // چرخش یکنواخت و صاف


        //rotationAnimator.start();
        //rotationAnimator.cancel();

        Glide.with(getContext()).load(media.getAvatar()).into(background);

        textview_titel.setText(media.getName());
        textview_name.setText(media.getSinger());

        playaduio.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                callback.onPlay(media, seek, playaduio, position,rotationAnimator);
            }
        });

        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            callback.onPlay(media, seek, playaduio, position,rotationAnimator);
        }, 300);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,Bundle savedInstanceState)
    {
        return inflater.inflate(R.layout.fragment_media_music, container, false);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();

        if (requireActivity() instanceof ir.app.tadabor.program.Media.Media) {
            ((ir.app.tadabor.program.Media.Media) requireActivity()).stopAudioIfPlaying();
        }
    }

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        if (context instanceof OnMediaPlayRequest) {
            callback = (OnMediaPlayRequest) context;
        } else {
            throw new RuntimeException("Parent activity must implement OnMediaPlayRequest");
        }
    }


}