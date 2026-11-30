package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;
public final class zj8 extends x5b {
    public boolean a = false;
    public final Paint b = new Paint(1);
    public final int c = wec.t0;
    public long d = 0;
    public boolean e = false;
    public final RectF f = new RectF();
    public float g;
    public final boolean h;
    public final trb i;

    public zj8(trb trbVar, boolean z) {
        this.h = z;
        this.i = trbVar;
    }

    @Override
    public final void c(boolean z) {
        this.a = z;
    }

    @Override
    public final void d() {
        this.d = System.currentTimeMillis();
        this.e = true;
        invalidateSelf();
    }

    @Override
    public final void draw(Canvas canvas) {
        int i;
        float f;
        int i2;
        int M = hl.M(10.0f);
        int M2 = ((hl.M(18.0f) - M) / 2) + getBounds().top;
        if (!this.a) {
            M2 += hl.M(1.0f);
        }
        int i3 = M2;
        boolean z = this.h;
        if (z) {
            i = xrb.p9;
        } else {
            i = xrb.pa;
        }
        int v0 = xrb.v0(i, this.i);
        Paint paint = this.b;
        paint.setColor(v0);
        RectF rectF = this.f;
        rectF.set(0.0f, i3, M, i3 + M);
        float f2 = this.g;
        float f3 = 0.5f;
        if (f2 < 0.5f) {
            f = jl9.e(f2, 0.5f, 1.0f, 35.0f);
        } else {
            f = ((f2 - 0.5f) * 35.0f) / 0.5f;
        }
        int i4 = (int) f;
        int i5 = 0;
        while (i5 < 3) {
            int M3 = hl.M(9.2f);
            float f4 = f3;
            float f5 = this.g;
            float M4 = (M3 + (hl.M(5.0f) * i5)) - (hl.M(5.0f) * f5);
            if (i5 == 2) {
                paint.setAlpha(Math.min(255, (int) ((f5 * 255.0f) / f4)));
            } else if (i5 == 0) {
                if (f5 > f4) {
                    paint.setAlpha((int) ((1.0f - ((f5 - f4) / f4)) * 255.0f));
                } else {
                    paint.setAlpha(255);
                }
            } else {
                paint.setAlpha(255);
            }
            canvas.drawCircle(M4, (M / 2) + i3, hl.M(1.2f), paint);
            i5++;
            f3 = f4;
        }
        paint.setAlpha(255);
        canvas.drawArc(rectF, i4, 360 - (i4 << 1), true, paint);
        if (z) {
            i2 = xrb.d6;
        } else {
            i2 = xrb.s8;
        }
        paint.setColor(xrb.w0(null, i2, false));
        canvas.drawCircle(hl.M(4.0f), ((M / 2) + i3) - hl.M(2.0f), hl.M(1.0f), paint);
        f();
    }

    @Override
    public final void e() {
        this.g = 0.0f;
        this.e = false;
    }

    public final void f() {
        if (this.e) {
            if (!lq7.f(this.c).g()) {
                long currentTimeMillis = System.currentTimeMillis();
                long j = currentTimeMillis - this.d;
                this.d = currentTimeMillis;
                if (j > 50) {
                    j = 50;
                }
                float f = this.g;
                if (f >= 1.0f) {
                    f = 0.0f;
                    this.g = 0.0f;
                }
                float f2 = (((float) j) / 300.0f) + f;
                this.g = f2;
                if (f2 > 1.0f) {
                    this.g = 1.0f;
                }
                a();
                return;
            }
            hl.e3(new a68(this, (byte) 29), 100L);
        }
    }

    @Override
    public final int getIntrinsicHeight() {
        return hl.M(18.0f);
    }

    @Override
    public final int getIntrinsicWidth() {
        return hl.M(20.0f);
    }

    @Override
    public final int getOpacity() {
        return -2;
    }

    @Override
    public final void setAlpha(int i) {
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
