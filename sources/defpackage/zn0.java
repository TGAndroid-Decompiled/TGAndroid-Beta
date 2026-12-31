package defpackage;

import android.view.View;
import android.view.animation.Interpolator;
public final class zn0 implements ka4 {
    public final int a;
    public final ka4 b;
    public Interpolator c;
    public long d;
    public float e;
    public boolean f;
    public la4 h;

    public zn0(int i, ka4 ka4Var, Interpolator interpolator, long j, boolean z) {
        float f;
        this.a = i;
        this.b = ka4Var;
        this.c = interpolator;
        this.d = j;
        this.f = z;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.e = f;
    }

    @Override
    public final void G0(float f, int i) {
        this.b.G0(f, this.a);
    }

    @Override
    public final void Q(int i, float f, float f2, la4 la4Var) {
        if (this.e != f) {
            this.e = f;
            this.b.Q(this.a, f, -1.0f, null);
        }
    }

    public final void a(boolean z, boolean z2) {
        float f;
        if (this.f != z || !z2) {
            this.f = z;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            la4 la4Var = this.h;
            if (z2) {
                if (la4Var == null) {
                    la4 la4Var2 = new la4(0, this, this.c, this.d, this.e);
                    this.h = la4Var2;
                    la4Var = la4Var2;
                }
                la4Var.a(f);
                return;
            }
            if (la4Var != null) {
                la4Var.c(f);
            }
            float f2 = this.e;
            if (f2 != f) {
                int i = (f2 > f ? 1 : (f2 == f ? 0 : -1));
                int i2 = this.a;
                ka4 ka4Var = this.b;
                if (i != 0) {
                    this.e = f;
                    ka4Var.Q(i2, f, -1.0f, null);
                }
                ka4Var.G0(f, i2);
            }
        }
    }

    public zn0(int i, ka4 ka4Var, t43 t43Var, long j) {
        this(i, ka4Var, t43Var, j, false);
    }

    public zn0(long j, View view, Interpolator interpolator) {
        this(0, new yn0(view), interpolator, j, false);
    }
}
