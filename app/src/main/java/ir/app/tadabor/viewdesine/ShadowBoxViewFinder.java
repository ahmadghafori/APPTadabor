package ir.app.tadabor.viewdesine;

import android.content.Context;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;

import androidx.core.content.ContextCompat;

import ir.app.tadabor.R;

public class ShadowBoxViewFinder extends View
{

    private Paint shadowPaint;
    private Paint boxPaint;

    public ShadowBoxViewFinder(Context context) {
        super(context);
        init();
    }

    public ShadowBoxViewFinder(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public ShadowBoxViewFinder(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

    private void init() {
        // فعال کردن لایه نرم‌افزاری برای سایه‌زنی
        setLayerType(LAYER_TYPE_SOFTWARE, null);
        int backgroundbox = ContextCompat.getColor(getContext(), R.color.white);

        // تنظیمات Paint برای سایه
        shadowPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        shadowPaint.setAntiAlias(true);
        shadowPaint.setColor(backgroundbox); // این رنگ در وسط باکس اعمال نمی‌شود
        shadowPaint.setStyle(Paint.Style.FILL);

        // اعمال سایه با بلور ملایم به اطراف باکس


        // تنظیمات Paint برای داخل باکس (رنگ سفید پررنگ)
        boxPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        boxPaint.setColor(backgroundbox); // رنگ سفید داخل باکس
        boxPaint.setStyle(Paint.Style.FILL);
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        int shadowbox = ContextCompat.getColor(getContext(), R.color.yellow);

        // رسم مستطیل با سایه (فیلد جستجو)
        float left = 20;
        float top =2;
        float right = getWidth() - 20;
        float bottom = getHeight() - 20;

        // رسم سایه و اطراف باکس

        RectF shadowRect = new RectF(left, top, right, bottom); // مستطیل برای سایه
        RectF boxRect = new RectF(left + 10, top , right - 10, bottom - 10); // مستطیل برای داخل باکس

        // رسم سایه با لبه‌های گرد
        shadowPaint.setShadowLayer(10, 0, 0,shadowbox); // تنظیم سایه ملایم
        canvas.drawRoundRect(shadowRect, 30, 30, shadowPaint);

        shadowPaint.setShadowLayer(10, 0, 8, shadowbox);
        canvas.drawRoundRect(shadowRect, 30, 30, shadowPaint);

        // رسم داخل باکس (سفید) با لبه‌های گرد
        canvas.drawRoundRect(boxRect, 30, 30, boxPaint);
    }
}
