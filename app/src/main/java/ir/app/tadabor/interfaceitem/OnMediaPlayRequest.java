package ir.app.tadabor.interfaceitem;

import android.animation.ObjectAnimator;
import android.view.View;

import ir.app.tadabor.data.Media.Media;
import ir.app.tadabor.viewdesine.MusicTimelineView;

public interface OnMediaPlayRequest
{
    void onPlay(Media media, MusicTimelineView seekBar, View playButton, int position, ObjectAnimator rotationAnimator);

    void LoadFragmentMusic(ir.app.tadabor.data.Media.Media media, int position);
}
