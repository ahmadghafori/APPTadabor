package ir.app.tadabor.viewdesine;

import android.content.Context;

import androidx.recyclerview.widget.LinearSmoothScroller;

public class SlowScrollerSlider extends LinearSmoothScroller
{
    public SlowScrollerSlider(Context context) {
        super(context);
    }

    @Override
    protected int calculateTimeForScrolling(int dx) {
        return super.calculateTimeForScrolling(dx) * 2;
    }
}
