package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
public final class w05 implements b25, k15 {
    public final int a;
    public final x05 b;

    public w05(x05 x05Var, int i) {
        this.b = x05Var;
        this.a = i;
    }

    @Override
    public final int a() {
        boolean c = nf4.c(this.a);
        x05 x05Var = this.b;
        if (c) {
            return x05Var.s;
        }
        return x05Var.q;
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
        boolean c = nf4.c(this.a);
        x05 x05Var = this.b;
        if (c) {
            return x05Var.n;
        }
        return x05Var.m;
    }

    @Override
    public final int g() {
        boolean c = nf4.c(this.a);
        x05 x05Var = this.b;
        if (c) {
            return x05Var.r;
        }
        return x05Var.p;
    }

    @Override
    public final boolean h() {
        return true;
    }
}
