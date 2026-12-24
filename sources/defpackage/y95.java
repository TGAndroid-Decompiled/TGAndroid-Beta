package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
public final class y95 implements cb5, la5 {
    public final int a;
    public final z95 b;

    public y95(z95 z95Var, int i) {
        this.b = z95Var;
        this.a = i;
    }

    @Override
    public final int a() {
        boolean e = rl4.e(this.a);
        z95 z95Var = this.b;
        if (e) {
            return z95Var.s;
        }
        return z95Var.q;
    }

    @Override
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        this.b.b(this.a, canvas, rectF, i, f, f2);
    }

    @Override
    public final int e() {
        boolean e = rl4.e(this.a);
        z95 z95Var = this.b;
        if (e) {
            return z95Var.n;
        }
        return z95Var.m;
    }

    @Override
    public final int g() {
        boolean e = rl4.e(this.a);
        z95 z95Var = this.b;
        if (e) {
            return z95Var.r;
        }
        return z95Var.p;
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
