package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import org.telegram.messenger.voip.VoIPService;
public final class wwc extends View {
    public StaticLayout a;
    public final RectF b;
    public final Paint c;
    public final Paint d;
    public String e;
    public final TextPaint f;
    public int h;
    public boolean n;
    public final Drawable r;
    public final tlc s;

    public wwc(Activity activity) {
        super(activity);
        this.b = new RectF();
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        this.d = paint2;
        TextPaint textPaint = new TextPaint(1);
        this.f = textPaint;
        this.h = 4;
        this.n = false;
        this.s = new tlc(this, (byte) 23);
        textPaint.setTextSize(bm.M(15.0f));
        textPaint.setColor(-1);
        paint.setColor(hp2.o(-1, 229));
        paint2.setColor(hp2.o(-1, 102));
        Drawable drawable = activity.getDrawable(2131230921);
        this.r = drawable;
        drawable.setBounds(0, 0, bm.M(24.0f), bm.M(24.0f));
    }

    public final void a() {
        tlc tlcVar = this.s;
        removeCallbacks(tlcVar);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null) {
            return;
        }
        String h0 = bm.h0((int) (sharedInstance.getCallDuration() / 1000), true, false);
        String str = this.e;
        if (str == null || !str.equals(h0)) {
            this.e = h0;
            if (this.a == null) {
                requestLayout();
            }
            String str2 = this.e;
            TextPaint textPaint = this.f;
            this.a = new StaticLayout(str2, textPaint, (int) textPaint.measureText(str2), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        }
        postDelayed(tlcVar, 300L);
        invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        Paint paint;
        StaticLayout staticLayout = this.a;
        int i = 0;
        if (staticLayout == null) {
            M = 0;
        } else {
            M = bm.M(21.0f) + staticLayout.getWidth();
        }
        canvas.save();
        canvas.translate((getMeasuredWidth() - M) / 2.0f, 0.0f);
        canvas.save();
        if (this.n) {
            canvas.translate(-bm.M(7.0f), -bm.M(3.0f));
            this.r.draw(canvas);
        } else {
            canvas.translate(0.0f, (getMeasuredHeight() - bm.M(11.0f)) / 2.0f);
            while (i < 4) {
                int i2 = i + 1;
                if (i2 > this.h) {
                    paint = this.d;
                } else {
                    paint = this.c;
                }
                float f = i;
                float O = bm.O(2.75f);
                RectF rectF = this.b;
                rectF.set(bm.O(4.16f) * f, bm.O(2.75f) * (3 - i), O + (bm.O(4.16f) * f), bm.M(11.0f));
                canvas.drawRoundRect(rectF, bm.O(0.7f), bm.O(0.7f), paint);
                i = i2;
            }
        }
        canvas.restore();
        if (staticLayout != null) {
            canvas.translate(bm.M(21.0f), 0.0f);
            staticLayout.draw(canvas);
        }
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        StaticLayout staticLayout = this.a;
        if (staticLayout != null) {
            setMeasuredDimension(View.MeasureSpec.getSize(i), staticLayout.getHeight());
        } else {
            setMeasuredDimension(View.MeasureSpec.getSize(i), bm.M(15.0f));
        }
    }

    public void setSignalBarCount(int i) {
        this.h = i;
        invalidate();
    }

    @Override
    public void setVisibility(int i) {
        if (getVisibility() != i) {
            if (i == 0) {
                this.e = "00:00";
                String str = this.e;
                TextPaint textPaint = this.f;
                this.a = new StaticLayout(str, textPaint, (int) textPaint.measureText(str), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                a();
            } else {
                this.e = null;
                this.a = null;
            }
        }
        super.setVisibility(i);
    }
}
