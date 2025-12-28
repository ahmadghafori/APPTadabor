package ir.app.tadabor;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;

public class CircleProgressView extends View
{
    private Paint progressPaint;
    private Paint emptyCirclePaint;
    private int currentPercentage = 0;
    private int size;

    public CircleProgressView(Context context) {
        super(context);
        init();
    }

    public CircleProgressView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    private void init()
    {
        progressPaint = new Paint();
        progressPaint.setColor(Color.parseColor("#E9C46A"));
        progressPaint.setStyle(Paint.Style.STROKE);
        progressPaint.setStrokeWidth(6); // قطر خط دور
        progressPaint.setAntiAlias(true);

        emptyCirclePaint = new Paint();
        emptyCirclePaint.setColor(Color.TRANSPARENT);
        emptyCirclePaint.setStyle(Paint.Style.STROKE);
        emptyCirclePaint.setStrokeWidth(6); // قطر خط دور
        emptyCirclePaint.setAntiAlias(true);
    }

    @Override
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        size = Math.min(w, h);
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        canvas.drawCircle(size / 2, size / 2, size / 2 - 2, emptyCirclePaint);

        float sweepAngle = 360 * (currentPercentage / 100f);
        canvas.drawArc(2, 2, size - 2, size - 2, -90, sweepAngle, false, progressPaint);
    }
    public void setProgress(int percentage) {
        if (percentage >= 0 && percentage <= 100) {
            currentPercentage = percentage;
            invalidate(); // برای به روز رسانی نمایش
        }
    }
}
