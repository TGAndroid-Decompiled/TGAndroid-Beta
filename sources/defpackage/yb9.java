package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Paint;
import androidx.recyclerview.widget.RecyclerView;
public final class yb9 extends pf9 {
    public boolean a;
    public boolean b;
    public ValueAnimator c;
    public ValueAnimator d;
    public final ec9 e;

    public yb9(ec9 ec9Var) {
        this.e = ec9Var;
    }

    public static ValueAnimator c(float f, float f2, tv2 tv2Var, Runnable runnable) {
        ValueAnimator duration = ValueAnimator.ofFloat(f, f2).setDuration(Math.abs(f2 - f) * 150.0f);
        duration.addUpdateListener(new e39(tv2Var, (byte) 9));
        duration.addListener(new w29(runnable, (byte) 4));
        duration.start();
        return duration;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        boolean z;
        float f;
        ec9 ec9Var = this.e;
        mh2 mh2Var = ec9Var.a0;
        boolean z2 = false;
        if (mh2Var.K0() != 0) {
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
            float f3 = ec9Var.r;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            this.c = c(f3, f, new tv2(this) {
                public final yb9 b;

                {
                    this.b = this;
                }

                @Override
                public final void accept(Object obj) {
                    byte b = r2;
                    yb9 yb9Var = this.b;
                    Float f4 = (Float) obj;
                    switch (b) {
                        case 0:
                            ec9 ec9Var2 = yb9Var.e;
                            Paint paint = ec9Var2.h;
                            float floatValue = f4.floatValue();
                            ec9Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            ec9Var2.invalidate();
                            return;
                        default:
                            ec9 ec9Var3 = yb9Var.e;
                            Paint paint2 = ec9Var3.n;
                            float floatValue2 = f4.floatValue();
                            ec9Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            ec9Var3.invalidate();
                            return;
                    }
                }
            }, new Runnable(this) {
                public final yb9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    yb9 yb9Var = this.b;
                    switch (b) {
                        case 0:
                            yb9Var.c = null;
                            return;
                        default:
                            yb9Var.d = null;
                            return;
                    }
                }
            });
            this.a = z;
        }
        if (mh2Var.M0() != ec9Var.b0.b() - 1) {
            z2 = true;
        }
        if (z2 != this.b) {
            ValueAnimator valueAnimator2 = this.d;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            float f4 = ec9Var.s;
            if (z2) {
                f2 = 1.0f;
            }
            this.d = c(f4, f2, new tv2(this) {
                public final yb9 b;

                {
                    this.b = this;
                }

                @Override
                public final void accept(Object obj) {
                    byte b = r2;
                    yb9 yb9Var = this.b;
                    Float f42 = (Float) obj;
                    switch (b) {
                        case 0:
                            ec9 ec9Var2 = yb9Var.e;
                            Paint paint = ec9Var2.h;
                            float floatValue = f42.floatValue();
                            ec9Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            ec9Var2.invalidate();
                            return;
                        default:
                            ec9 ec9Var3 = yb9Var.e;
                            Paint paint2 = ec9Var3.n;
                            float floatValue2 = f42.floatValue();
                            ec9Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            ec9Var3.invalidate();
                            return;
                    }
                }
            }, new Runnable(this) {
                public final yb9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    yb9 yb9Var = this.b;
                    switch (b) {
                        case 0:
                            yb9Var.c = null;
                            return;
                        default:
                            yb9Var.d = null;
                            return;
                    }
                }
            });
            this.b = z2;
        }
    }
}
