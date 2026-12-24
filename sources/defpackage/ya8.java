package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
public final class ya8 extends un9 implements gx3 {
    public static final Paint L;
    public static final Paint M;
    public static final TextPaint N;
    public static final TextPaint O;
    public static final TextPaint P;
    public static final TextPaint Q;
    public static final TextPaint R;
    public static final TextPaint S;
    public static final DecelerateInterpolator T;
    public String H;
    public String I;
    public String J;
    public String K;
    public long a;
    public float b;
    public float c;
    public long d;
    public float e;
    public float f;
    public boolean h;
    public View n;
    public fi7 r;
    public int s;
    public boolean w;
    public boolean x;
    public Drawable y;

    static {
        Paint paint = new Paint();
        L = paint;
        Paint paint2 = new Paint(1);
        M = paint2;
        TextPaint textPaint = new TextPaint(1);
        N = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        O = textPaint2;
        TextPaint textPaint3 = new TextPaint(1);
        P = textPaint3;
        TextPaint textPaint4 = new TextPaint(1);
        Q = textPaint4;
        TextPaint textPaint5 = new TextPaint(1);
        R = textPaint5;
        TextPaint textPaint6 = new TextPaint(1);
        S = textPaint6;
        T = new DecelerateInterpolator();
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint.setColor(-14209998);
        textPaint.setColor(-1);
        textPaint2.setColor(-1);
        textPaint3.setColor(-10327179);
        textPaint4.setColor(-10327179);
        textPaint5.setColor(-1);
        textPaint6.setColor(-1);
        textPaint.setTypeface(cn.o());
        textPaint2.setTypeface(cn.o());
        textPaint4.setTypeface(cn.o());
        textPaint5.setTypeface(cn.o());
        textPaint6.setTypeface(cn.o());
    }

    @Override
    public final void G(boolean z) {
        a();
    }

    @Override
    public final void S(String str) {
        b(true, 1.0f);
        a();
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ya8.a():void");
    }

    public final void b(boolean z, float f) {
        if (!z) {
            this.e = f;
            this.c = f;
        } else {
            this.c = this.e;
        }
        this.K = String.format("%d%%", Integer.valueOf((int) (100.0f * f)));
        if (f != 1.0f) {
            this.f = 1.0f;
        }
        this.b = f;
        this.d = 0L;
        this.a = System.currentTimeMillis();
        this.n.invalidate();
    }

    @Override
    public final void draw(Canvas canvas) {
        String str;
        TextPaint textPaint;
        String str2;
        TextPaint textPaint2;
        String str3;
        TextPaint textPaint3;
        String M0;
        int M2;
        TextPaint textPaint4;
        String str4;
        TextPaint textPaint5;
        Rect bounds = getBounds();
        int width = bounds.width();
        int height = bounds.height();
        canvas.save();
        canvas.translate(bounds.left, bounds.top);
        canvas.drawRect(0.0f, 0.0f, width, height, L);
        int E = j19.E(240.0f, height, 2);
        int E2 = j19.E(48.0f, width, 2);
        Drawable drawable = this.y;
        drawable.setBounds(E2, E, cn.M(48.0f) + E2, cn.M(48.0f) + E);
        drawable.draw(canvas);
        canvas.drawText(this.H, (width - ((int) Math.ceil(textPaint.measureText(str)))) / 2, cn.M(31.0f) + E, N);
        canvas.drawText(this.I, (width - ((int) Math.ceil(textPaint2.measureText(str2)))) / 2, cn.M(96.0f) + E, O);
        canvas.drawText(this.J, (width - ((int) Math.ceil(textPaint3.measureText(str3)))) / 2, cn.M(125.0f) + E, P);
        if (this.x) {
            M0 = xo6.M0(2131747368, null);
            textPaint4 = S;
            M2 = 0;
        } else {
            if (this.w) {
                M0 = xo6.M0(2131752532, null).toUpperCase();
            } else {
                M0 = xo6.M0(2131743704, null);
            }
            M2 = cn.M(28.0f);
            textPaint4 = Q;
        }
        canvas.drawText(M0, (width - ((int) Math.ceil(textPaint4.measureText(M0)))) / 2, dg9.w(235.0f, E, M2), textPaint4);
        if (this.h) {
            if (this.K != null) {
                canvas.drawText(this.K, (width - ((int) Math.ceil(textPaint5.measureText(str4)))) / 2, cn.M(210.0f) + E, R);
            }
            int E3 = j19.E(240.0f, width, 2);
            int M3 = cn.M(232.0f) + E;
            Paint paint = M;
            paint.setColor(-10327179);
            paint.setAlpha((int) (this.f * 255.0f));
            float f = M3;
            canvas.drawRect(((int) (cn.M(240.0f) * this.e)) + E3, f, cn.M(240.0f) + E3, cn.M(2.0f) + M3, paint);
            paint.setColor(-1);
            paint.setAlpha((int) (this.f * 255.0f));
            float f2 = E3;
            canvas.drawRect(f2, f, (cn.M(240.0f) * this.e) + f2, cn.M(2.0f) + M3, paint);
            long currentTimeMillis = System.currentTimeMillis();
            long j = currentTimeMillis - this.a;
            this.a = currentTimeMillis;
            float f3 = this.e;
            if (f3 != 1.0f) {
                float f4 = this.b;
                if (f3 != f4) {
                    float f5 = this.c;
                    float f6 = f4 - f5;
                    if (f6 > 0.0f) {
                        long j2 = this.d + j;
                        this.d = j2;
                        if (j2 >= 300) {
                            this.e = f4;
                            this.c = f4;
                            this.d = 0L;
                        } else {
                            this.e = (T.getInterpolation(((float) j2) / 300.0f) * f6) + f5;
                        }
                    }
                    this.n.invalidate();
                }
            }
            int i = (this.e > 1.0f ? 1 : (this.e == 1.0f ? 0 : -1));
            if (i >= 0 && i == 0) {
                float f7 = this.f;
                if (f7 != 0.0f) {
                    float f8 = f7 - (((float) j) / 200.0f);
                    this.f = f8;
                    if (f8 <= 0.0f) {
                        this.f = 0.0f;
                    }
                    this.n.invalidate();
                }
            }
        }
        canvas.restore();
    }

    @Override
    public final int getIntrinsicHeight() {
        return this.n.getMeasuredHeight();
    }

    @Override
    public final int getIntrinsicWidth() {
        return this.n.getMeasuredWidth();
    }

    @Override
    public final int getMinimumHeight() {
        return this.n.getMeasuredHeight();
    }

    @Override
    public final int getMinimumWidth() {
        return this.n.getMeasuredWidth();
    }

    @Override
    public final int getObserverTag() {
        return this.s;
    }

    @Override
    public final int getOpacity() {
        return -1;
    }

    @Override
    public final void i(long j, long j2) {
        if (!this.h) {
            a();
        }
        b(true, Math.min(1.0f, ((float) j) / ((float) j2)));
    }

    @Override
    public final void setAlpha(int i) {
        Drawable drawable = this.y;
        if (drawable != null) {
            drawable.setAlpha(i);
        }
        L.setAlpha(i);
        N.setAlpha(i);
        O.setAlpha(i);
        P.setAlpha(i);
        Q.setAlpha(i);
        R.setAlpha(i);
        S.setAlpha(i);
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }

    @Override
    public final void n(long j, long j2) {
    }
}
