package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class zr extends LinearLayout implements ptb {
    public static final int h = 0;
    public Paint a;
    public Paint b;
    public yr c;
    public TextView d;
    public float e;
    public boolean f;

    public final void a(float f) {
        this.e = f;
        this.f = true;
        TextView textView = this.d;
        int w0 = xtb.w0(null, xtb.G6, false);
        int i = xtb.I6;
        textView.setTextColor(lo2.f(f, w0, xtb.w0(null, i, false)));
        Paint paint = this.a;
        paint.setColor(lo2.f(f, lo2.o(xtb.w0(null, xtb.M6, false), 63), xtb.w0(null, i, false)));
        paint.setStrokeWidth(Math.max(2, ol.M(ol.S1(0.5f, 2.0f, f))));
        invalidate();
    }

    public final void b(boolean z, boolean z2) {
        float f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float f2 = this.e;
        if (f == f2 && z2) {
            return;
        }
        if (z2) {
            ValueAnimator duration = ValueAnimator.ofFloat(f2, f).setDuration(250L);
            duration.setInterpolator(fv3.e);
            duration.addUpdateListener(new g0(this, (byte) 6));
            duration.start();
            return;
        }
        a(f);
    }

    @Override
    public final void draw(Canvas canvas) {
        Paint paint = this.a;
        float strokeWidth = paint.getStrokeWidth();
        RectF rectF = ol.P;
        yr yrVar = this.c;
        rectF.set(yrVar.getLeft() + strokeWidth, yrVar.getTop() + strokeWidth, yrVar.getRight() - strokeWidth, yrVar.getBottom() - strokeWidth);
        canvas.drawRoundRect(rectF, ol.M(18.0f), ol.M(18.0f), this.b);
        super.draw(canvas);
        canvas.drawRoundRect(rectF, ol.M(18.0f), ol.M(18.0f), paint);
    }

    @Override
    public final void updateColors() {
        try {
            if (this.f && this.d != null) {
                a(this.e);
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
