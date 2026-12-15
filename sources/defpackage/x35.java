package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
public final class x35 implements b55, k45 {
    public final int a;
    public final y35 b;

    public x35(y35 y35Var, int i) {
        this.b = y35Var;
        this.a = i;
    }

    @Override
    public final void J(float f, float f2, float f3, float f4, Canvas canvas) {
        this.b.c(canvas, this.a, f, f2, f3, f4);
    }

    @Override
    public final int a() {
        boolean c = go4.c(this.a);
        y35 y35Var = this.b;
        if (c) {
            return y35Var.s;
        }
        return y35Var.q;
    }

    @Override
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        this.b.b(this.a, canvas, rectF, i, f, f2);
    }

    @Override
    public final int e() {
        boolean c = go4.c(this.a);
        y35 y35Var = this.b;
        if (c) {
            return y35Var.n;
        }
        return y35Var.m;
    }

    @Override
    public final int f() {
        boolean c = go4.c(this.a);
        y35 y35Var = this.b;
        if (c) {
            return y35Var.r;
        }
        return y35Var.p;
    }

    @Override
    public final boolean g() {
        return true;
    }
}
