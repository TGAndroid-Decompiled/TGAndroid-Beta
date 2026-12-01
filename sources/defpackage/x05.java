package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
public final class x05 implements c25, l15 {
    public final int a;
    public final y05 b;

    public x05(y05 y05Var, int i) {
        this.b = y05Var;
        this.a = i;
    }

    @Override
    public final int a() {
        boolean c = of4.c(this.a);
        y05 y05Var = this.b;
        if (c) {
            return y05Var.s;
        }
        return y05Var.q;
    }

    @Override
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        this.b.b(this.a, canvas, rectF, i, f, f2);
    }

    @Override
    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        this.b.c(canvas, this.a, f, f2, f3, f4);
    }

    @Override
    public final int f() {
        boolean c = of4.c(this.a);
        y05 y05Var = this.b;
        if (c) {
            return y05Var.n;
        }
        return y05Var.m;
    }

    @Override
    public final int g() {
        boolean c = of4.c(this.a);
        y05 y05Var = this.b;
        if (c) {
            return y05Var.r;
        }
        return y05Var.p;
    }

    @Override
    public final boolean h() {
        return true;
    }
}
