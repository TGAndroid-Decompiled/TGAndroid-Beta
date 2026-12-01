package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
public final class ye5 {
    public float a;
    public float b;
    public float c;
    public boolean e;
    public final rk0 f;
    public final rk0 g;
    public boolean h;
    public byte i;
    public float d = 0.0f;
    public float j = 0.0f;

    public ye5(int i, int i2) {
        rk0 rk0Var = new rk0(6);
        this.f = rk0Var;
        rk0 rk0Var2 = new rk0(8);
        this.g = rk0Var2;
        float f = i;
        rk0Var.a = f;
        float f2 = i2;
        rk0Var.b = f2;
        rk0Var2.a = f;
        rk0Var2.b = f2;
        rk0Var.b();
        rk0Var2.b();
        int i3 = etb.hh;
        rk0Var.d.setColor(yn2.o(etb.w0(null, i3, false), 38));
        rk0Var2.d.setColor(yn2.o(etb.w0(null, i3, false), 38));
    }

    public final void a(Canvas canvas, float f, float f2, View view) {
        int i;
        rk0 rk0Var = this.f;
        Paint paint = rk0Var.d;
        if (mb6.e(512)) {
            float f3 = (this.a * 0.4f) + 0.8f;
            if (this.e || this.d != 0.0f) {
                canvas.save();
                float interpolation = q53.f.getInterpolation(this.d) * f3;
                canvas.scale(interpolation, interpolation, f, f2);
                if (!this.h) {
                    byte b = this.i;
                    float f4 = this.j;
                    if (b != 1) {
                        if (f4 != 1.0f) {
                            float f5 = f4 + 0.10666667f;
                            this.j = f5;
                            if (f5 > 1.0f) {
                                this.j = 1.0f;
                            }
                        }
                    } else if (f4 != 0.0f) {
                        float f6 = f4 - 0.10666667f;
                        this.j = f6;
                        if (f6 < 0.0f) {
                            this.j = 0.0f;
                        }
                    }
                    int w0 = etb.w0(null, etb.hh, false);
                    if (this.i == 2) {
                        i = etb.jh;
                    } else {
                        i = etb.gh;
                    }
                    paint.setColor(yn2.o(yn2.f(this.j, w0, etb.w0(null, i, false)), 38));
                }
                rk0Var.e(this.a, 1.0f);
                rk0Var.a(f, f2, canvas, paint);
                float f7 = this.a;
                rk0 rk0Var2 = this.g;
                rk0Var2.e(f7, 1.0f);
                rk0Var2.a(f, f2, canvas, paint);
                canvas.restore();
            }
            if (this.d != 0.0f) {
                view.invalidate();
            }
        }
    }

    public final float b() {
        float interpolation = q53.g.getInterpolation(this.d);
        return nf4.A(1.0f, interpolation, 1.0f, ((this.a * 0.2f) + 0.9f) * interpolation);
    }

    public final void c(double d) {
        float f = ((float) d) / 80.0f;
        float f2 = 0.0f;
        if (!this.e) {
            f = 0.0f;
        }
        if (f > 1.0f) {
            f2 = 1.0f;
        } else if (f >= 0.0f) {
            f2 = f;
        }
        this.b = f2;
        this.c = (f2 - this.a) / 200.0f;
    }

    public final void d(int i) {
        this.h = true;
        this.f.d.setColor(i);
    }

    public final void e(View view, boolean z) {
        if (this.e != z) {
            view.invalidate();
        }
        this.e = z;
    }

    public final void f() {
        float f = this.b;
        float f2 = this.a;
        if (f != f2) {
            float f3 = this.c;
            float f4 = (16.0f * f3) + f2;
            this.a = f4;
            if (f3 > 0.0f) {
                if (f4 > f) {
                    this.a = f;
                }
            } else if (f4 < f) {
                this.a = f;
            }
        }
        boolean z = this.e;
        float f5 = this.d;
        if (z) {
            if (f5 != 1.0f) {
                float f6 = f5 + 0.045714285f;
                this.d = f6;
                if (f6 > 1.0f) {
                    this.d = 1.0f;
                }
            }
        } else if (f5 != 0.0f) {
            float f7 = f5 - 0.045714285f;
            this.d = f7;
            if (f7 < 0.0f) {
                this.d = 0.0f;
            }
        }
    }
}
