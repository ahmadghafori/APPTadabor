package ir.app.tadabor.viewdesine;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;

import java.util.Random;

public class MusicTimelineView extends View
{
    private Paint activePaint;
    private Paint inactivePaint;
    private int[] barHeights;
    private int progress = 0; // عددی از 0 تا barHeights.length

    public MusicTimelineView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    private void init() {
        activePaint = new Paint();
        activePaint.setColor(Color.parseColor("#FFAA00")); // رنگ فعال

        inactivePaint = new Paint();
        inactivePaint.setColor(Color.parseColor("#444444")); // رنگ غیرفعال

        // چهار سایز دلخواه (dp)
        int[] dpSizes = new int[] {10, 15, 20, 25};

        // محاسبه نسبت dp به pixel بر اساس تراکم صفحه
        float density = getResources().getDisplayMetrics().density;
        int[] pxSizes = new int[dpSizes.length];
        for (int i = 0; i < dpSizes.length; i++) {
            pxSizes[i] = (int) (dpSizes[i] * density);
        }

        // ساخت آرایه‌ی ارتفاع barها
        barHeights = new int[100]; // تعداد barها

        Random random = new Random();
        for (int i = 0; i < barHeights.length; i++) {
            barHeights[i] = pxSizes[random.nextInt(pxSizes.length)];
        }
    }


    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        int totalBars = barHeights.length;
        float maxBarWidth = getWidth() / (float) totalBars;
        float barWidth = maxBarWidth * 0.3f; // عرض کمتر
        float gap = maxBarWidth * 0.7f;

        int centerY = getHeight() / 2;
        int maxHeight = (int)(getHeight() * 0.8f); // حداکثر ارتفاع ۸۰٪ ارتفاع ویو

        for (int i = 0; i < totalBars; i++) {
            Paint paint = i < progress ? activePaint : inactivePaint;

            // نسبت ارتفاع اصلی به بیشترین ارتفاع در barHeights
            int maxBarHeight = 0;
            for (int h : barHeights) {
                if (h > maxBarHeight) maxBarHeight = h;
            }

            // نرمال‌سازی ارتفاع‌ها تا حداکثر ۸۰٪ ارتفاع ویو
            int barHeight = (int)((barHeights[i] / (float) maxBarHeight) * maxHeight);

            float left = i * maxBarWidth + gap / 2;
            float right = left + barWidth;

            canvas.drawRect(
                    left,
                    centerY - barHeight / 2,
                    right,
                    centerY + barHeight / 2,
                    paint
            );
        }
    }

    public void setProgress(int p) {
        progress = Math.min(p, barHeights.length);
        invalidate();
    }
}

