package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class zs extends LinearLayout implements tie {
    public static final int h = 0;
    public Paint a;
    public Paint b;
    public ys c;
    public TextView d;
    public float e;
    public boolean f;

    public final void a(float f) {
        this.e = f;
        this.f = true;
        TextView textView = this.d;
        int v0 = aje.v0(null, aje.A6, false);
        int i = aje.C6;
        textView.setTextColor(ro2.f(f, v0, aje.v0(null, i, false)));
        Paint paint = this.a;
        paint.setColor(ro2.f(f, ro2.p(aje.v0(null, aje.G6, false), 63), aje.v0(null, i, false)));
        paint.setStrokeWidth(Math.max(2, nm.M(nm.V1(0.5f, 2.0f, f))));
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
            duration.setInterpolator(sw3.e);
            duration.addUpdateListener(new f0(this, (byte) 8));
            duration.start();
            return;
        }
        a(f);
    }

    @Override
    public final void draw(Canvas canvas) {
        Paint paint = this.a;
        float strokeWidth = paint.getStrokeWidth();
        RectF rectF = nm.P;
        ys ysVar = this.c;
        rectF.set(ysVar.getLeft() + strokeWidth, ysVar.getTop() + strokeWidth, ysVar.getRight() - strokeWidth, ysVar.getBottom() - strokeWidth);
        canvas.drawRoundRect(rectF, nm.M(18.0f), nm.M(18.0f), this.b);
        super.draw(canvas);
        canvas.drawRoundRect(rectF, nm.M(18.0f), nm.M(18.0f), paint);
    }

    @Override
    public final void updateColors() {
        try {
            if (this.f && this.d != null) {
                a(this.e);
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
