package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
public final class x25 implements b45, k35 {
    public final int a;
    public final y25 b;

    public x25(y25 y25Var, int i) {
        this.b = y25Var;
        this.a = i;
    }

    @Override
    public final int a() {
        boolean d = of4.d(this.a);
        y25 y25Var = this.b;
        if (d) {
            return y25Var.s;
        }
        return y25Var.q;
    }

    @Override
    public final void e(float f, float f2, int i, Canvas canvas, RectF rectF) {
        this.b.b(this.a, canvas, rectF, i, f, f2);
    }

    @Override
    public final void f(float f, float f2, float f3, float f4, Canvas canvas) {
        this.b.c(f, f2, f3, f4, this.a, canvas);
    }

    @Override
    public final int g() {
        boolean d = of4.d(this.a);
        y25 y25Var = this.b;
        if (d) {
            return y25Var.n;
        }
        return y25Var.m;
    }

    @Override
    public final int h() {
        boolean d = of4.d(this.a);
        y25 y25Var = this.b;
        if (d) {
            return y25Var.r;
        }
        return y25Var.p;
    }

    @Override
    public final boolean i() {
        return true;
    }
}
