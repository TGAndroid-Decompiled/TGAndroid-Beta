package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Paint;
import androidx.recyclerview.widget.RecyclerView;
public final class w89 extends hc9 {
    public boolean a;
    public boolean b;
    public ValueAnimator c;
    public ValueAnimator d;
    public final c99 e;

    public w89(c99 c99Var) {
        this.e = c99Var;
    }

    public static ValueAnimator c(float f, float f2, au2 au2Var, Runnable runnable) {
        ValueAnimator duration = ValueAnimator.ofFloat(f, f2).setDuration(Math.abs(f2 - f) * 150.0f);
        duration.addUpdateListener(new gv8(au2Var, (byte) 13));
        duration.addListener(new bt8(runnable, (byte) 8));
        duration.start();
        return duration;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        boolean z;
        float f;
        c99 c99Var = this.e;
        wf2 wf2Var = c99Var.d0;
        boolean z2 = false;
        if (wf2Var.K0() != 0) {
            z = true;
        } else {
            z = false;
        }
        float f2 = 0.0f;
        if (z != this.a) {
            ValueAnimator valueAnimator = this.c;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f3 = c99Var.r;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            this.c = c(f3, f, new au2(this) {
                public final w89 b;

                {
                    this.b = this;
                }

                @Override
                public final void accept(Object obj) {
                    byte b = r2;
                    w89 w89Var = this.b;
                    Float f4 = (Float) obj;
                    switch (b) {
                        case 0:
                            c99 c99Var2 = w89Var.e;
                            Paint paint = c99Var2.h;
                            float floatValue = f4.floatValue();
                            c99Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            c99Var2.invalidate();
                            return;
                        default:
                            c99 c99Var3 = w89Var.e;
                            Paint paint2 = c99Var3.n;
                            float floatValue2 = f4.floatValue();
                            c99Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            c99Var3.invalidate();
                            return;
                    }
                }
            }, new Runnable(this) {
                public final w89 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    w89 w89Var = this.b;
                    switch (b) {
                        case 0:
                            w89Var.c = null;
                            return;
                        default:
                            w89Var.d = null;
                            return;
                    }
                }
            });
            this.a = z;
        }
        if (wf2Var.M0() != c99Var.e0.b() - 1) {
            z2 = true;
        }
        if (z2 != this.b) {
            ValueAnimator valueAnimator2 = this.d;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            float f4 = c99Var.s;
            if (z2) {
                f2 = 1.0f;
            }
            this.d = c(f4, f2, new au2(this) {
                public final w89 b;

                {
                    this.b = this;
                }

                @Override
                public final void accept(Object obj) {
                    byte b = r2;
                    w89 w89Var = this.b;
                    Float f42 = (Float) obj;
                    switch (b) {
                        case 0:
                            c99 c99Var2 = w89Var.e;
                            Paint paint = c99Var2.h;
                            float floatValue = f42.floatValue();
                            c99Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            c99Var2.invalidate();
                            return;
                        default:
                            c99 c99Var3 = w89Var.e;
                            Paint paint2 = c99Var3.n;
                            float floatValue2 = f42.floatValue();
                            c99Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            c99Var3.invalidate();
                            return;
                    }
                }
            }, new Runnable(this) {
                public final w89 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    w89 w89Var = this.b;
                    switch (b) {
                        case 0:
                            w89Var.c = null;
                            return;
                        default:
                            w89Var.d = null;
                            return;
                    }
                }
            });
            this.b = z2;
        }
    }
}
