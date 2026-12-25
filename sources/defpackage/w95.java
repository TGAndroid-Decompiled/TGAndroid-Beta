package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
public final class w95 implements ab5, ja5 {
    public final int a;
    public final x95 b;

    public w95(x95 x95Var, int i) {
        this.b = x95Var;
        this.a = i;
    }

    @Override
    public final int a() {
        boolean e = pl4.e(this.a);
        x95 x95Var = this.b;
        if (e) {
            return x95Var.s;
        }
        return x95Var.q;
    }

    @Override
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        this.b.b(this.a, canvas, rectF, i, f, f2);
    }

    @Override
    public final int e() {
        boolean e = pl4.e(this.a);
        x95 x95Var = this.b;
        if (e) {
            return x95Var.n;
        }
        return x95Var.m;
    }

    @Override
    public final int g() {
        boolean e = pl4.e(this.a);
        x95 x95Var = this.b;
        if (e) {
            return x95Var.r;
        }
        return x95Var.p;
    }

    @Override
    public final void h(float f, float f2, float f3, float f4, Canvas canvas) {
        this.b.c(f, f2, f3, f4, this.a, canvas);
    }

    @Override
    public final boolean i() {
        return true;
    }
}
