package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;
public final class xi2 extends w7b {
    public final byte a;
    public boolean b;
    public long c;
    public boolean d;
    public float e;
    public int f;
    public final Paint g;
    public final Object h;

    public xi2(boolean z) {
        this.a = (byte) 1;
        this.b = false;
        this.c = 0L;
        this.d = false;
        this.h = new RectF();
        this.f = 255;
        if (z) {
            Paint paint = new Paint(1);
            this.g = paint;
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeWidth(pl.M(2.0f));
        }
    }

    @Override
    public final void b(int i) {
        byte b = this.a;
        Paint paint = this.g;
        switch (b) {
            case 0:
                if (this.f != i) {
                    ((Paint) this.h).setColor(i);
                    paint.setColor(i);
                }
                this.f = i;
                return;
            default:
                if (paint != null) {
                    paint.setColor(i);
                    return;
                }
                return;
        }
    }

    @Override
    public final void c(boolean z) {
        switch (this.a) {
            case 0:
                return;
            default:
                this.b = z;
                return;
        }
    }

    @Override
    public final void d() {
        switch (this.a) {
            case 0:
                this.c = System.currentTimeMillis();
                this.b = true;
                invalidateSelf();
                return;
            default:
                this.c = System.currentTimeMillis();
                this.d = true;
                invalidateSelf();
                return;
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        float f;
        float f2;
        float M;
        float O;
        long j;
        byte b = this.a;
        long j2 = 50;
        Paint paint = this.g;
        float f3 = 2.0f;
        Object obj = this.h;
        switch (b) {
            case 0:
                float min = Math.min(this.e, 1.0f);
                k63 k63Var = k63.i;
                int i = (min > 0.3f ? 1 : (min == 0.3f ? 0 : -1));
                if (i < 0) {
                    f = min / 0.3f;
                } else {
                    f = 1.0f;
                }
                float interpolation = k63Var.getInterpolation(f);
                k63 k63Var2 = k63.g;
                if (i < 0) {
                    f2 = 0.0f;
                } else {
                    f2 = (min - 0.3f) / 0.7f;
                }
                float interpolation2 = k63Var2.getInterpolation(f2);
                if (this.d) {
                    M = en4.z(1.0f, interpolation, pl.M(7.0f) - pl.M(2.1f), pl.M(2.1f) * interpolation);
                    O = (1.0f - k63Var2.getInterpolation(this.e / 2.0f)) * pl.O(1.5f);
                } else {
                    M = ((pl.M(7.0f) - pl.M(2.1f)) * interpolation) + ((1.0f - interpolation) * pl.M(2.1f));
                    O = pl.O(1.5f) * k63.h.getInterpolation(this.e / 2.0f);
                }
                float M2 = pl.M(11.0f) / 2.0f;
                float O2 = pl.O(2.0f);
                float O3 = (pl.O(0.5f) * interpolation) - (pl.O(0.5f) * interpolation2);
                if (paint == null) {
                    paint = wtb.d2;
                }
                Paint paint2 = (Paint) obj;
                if (paint2 == null) {
                    paint2 = wtb.c2;
                }
                if (paint.getStrokeWidth() != pl.M(0.8f)) {
                    paint.setStrokeWidth(pl.M(0.8f));
                }
                int i2 = 0;
                for (int i3 = 2; i2 < i3; i3 = 2) {
                    canvas.save();
                    canvas.translate(pl.O(0.2f) + (paint.getStrokeWidth() / 2.0f) + O + (pl.M(9.0f) * i2) + getBounds().left, pl.O(2.0f) + (paint.getStrokeWidth() / 2.0f) + getBounds().top);
                    RectF rectF = pl.P;
                    rectF.set(0.0f, O3, pl.M(7.0f), pl.M(11.0f) - O3);
                    canvas.drawOval(rectF, paint);
                    canvas.drawCircle(M, M2, O2, paint2);
                    canvas.restore();
                    i2++;
                }
                if (this.b) {
                    long currentTimeMillis = System.currentTimeMillis();
                    long j3 = currentTimeMillis - this.c;
                    this.c = currentTimeMillis;
                    if (j3 > 50) {
                        j = 50;
                    } else {
                        j = j3;
                    }
                    float f4 = (((float) j) / 500.0f) + this.e;
                    this.e = f4;
                    if (f4 >= 2.0f) {
                        this.e = 0.0f;
                        this.d = !this.d;
                    }
                    a();
                    return;
                }
                return;
            default:
                RectF rectF2 = (RectF) obj;
                if (paint == null) {
                    paint = wtb.d2;
                }
                if (paint.getStrokeWidth() != pl.M(2.0f)) {
                    paint.setStrokeWidth(pl.M(2.0f));
                }
                canvas.save();
                int M3 = pl.M(14.0f) / 2;
                if (this.b) {
                    f3 = 1.0f;
                }
                canvas.translate(0.0f, pl.M(f3) + M3);
                for (int i4 = 0; i4 < 4; i4++) {
                    int i5 = this.f;
                    if (i4 == 0) {
                        paint.setAlpha((int) (i5 * this.e));
                    } else if (i4 == 3) {
                        paint.setAlpha((int) ((1.0f - this.e) * i5));
                    } else {
                        paint.setAlpha(i5);
                    }
                    float M4 = (pl.M(4.0f) * this.e) + (pl.M(4.0f) * i4);
                    float f5 = -M4;
                    rectF2.set(f5, f5, M4, M4);
                    canvas.drawArc(rectF2, -15.0f, 30.0f, false, paint);
                }
                canvas.restore();
                if (this.d) {
                    long currentTimeMillis2 = System.currentTimeMillis();
                    long j4 = currentTimeMillis2 - this.c;
                    this.c = currentTimeMillis2;
                    if (j4 <= 50) {
                        j2 = j4;
                    }
                    this.e = (((float) j2) / 800.0f) + this.e;
                    while (true) {
                        float f6 = this.e;
                        if (f6 > 1.0f) {
                            this.e = f6 - 1.0f;
                        } else {
                            a();
                            return;
                        }
                    }
                } else {
                    return;
                }
        }
    }

    @Override
    public final void e() {
        switch (this.a) {
            case 0:
                this.b = false;
                return;
            default:
                this.d = false;
                return;
        }
    }

    @Override
    public final int getIntrinsicHeight() {
        switch (this.a) {
            case 0:
                return pl.M(18.0f);
            default:
                return pl.M(14.0f);
        }
    }

    @Override
    public final int getIntrinsicWidth() {
        switch (this.a) {
            case 0:
                return pl.M(20.0f);
            default:
                return pl.M(18.0f);
        }
    }

    @Override
    public final int getOpacity() {
        byte b = this.a;
        return 0;
    }

    @Override
    public final void setAlpha(int i) {
        switch (this.a) {
            case 0:
                return;
            default:
                this.f = i;
                return;
        }
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
        byte b = this.a;
    }

    private final void f(int i) {
    }

    private final void g(ColorFilter colorFilter) {
    }

    private final void h(ColorFilter colorFilter) {
    }

    private final void i(boolean z) {
    }

    public xi2() {
        this.a = (byte) 0;
        this.c = 0L;
        this.b = false;
        this.d = true;
        Paint paint = new Paint(1);
        this.g = paint;
        this.h = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(pl.O(1.2f));
    }
}
