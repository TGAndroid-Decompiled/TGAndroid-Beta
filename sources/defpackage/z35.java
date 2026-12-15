package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
public final class z35 implements d55, m45 {
    public final int a;
    public final a45 b;

    public z35(a45 a45Var, int i) {
        this.b = a45Var;
        this.a = i;
    }

    @Override
    public final void J(float f, float f2, float f3, float f4, Canvas canvas) {
        this.b.c(canvas, this.a, f, f2, f3, f4);
    }

    @Override
    public final int a() {
        boolean c = io4.c(this.a);
        a45 a45Var = this.b;
        if (c) {
            return a45Var.s;
        }
        return a45Var.q;
    }

    @Override
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        this.b.b(this.a, canvas, rectF, i, f, f2);
    }

    @Override
    public final int e() {
        boolean c = io4.c(this.a);
        a45 a45Var = this.b;
        if (c) {
            return a45Var.n;
        }
        return a45Var.m;
    }

    @Override
    public final int f() {
        boolean c = io4.c(this.a);
        a45 a45Var = this.b;
        if (c) {
            return a45Var.r;
        }
        return a45Var.p;
    }

    @Override
    public final boolean g() {
        return true;
    }
}
