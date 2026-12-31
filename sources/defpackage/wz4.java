package defpackage;

import android.graphics.Color;
public final class wz4 implements um0 {
    public float a = 1.0f;
    public Object b;

    public wz4(hn0 hn0Var) {
        this.b = hn0Var;
    }

    @Override
    public final int C0() {
        hn0 hn0Var = (hn0) this.b;
        return hn0Var.a(hn0Var.d);
    }

    @Override
    public final float D0() {
        return ((hn0) this.b).r;
    }

    @Override
    public final float H0() {
        return ((hn0) this.b).n;
    }

    @Override
    public final int a0() {
        hn0 hn0Var = (hn0) this.b;
        return hn0Var.a(hn0Var.c);
    }

    @Override
    public final float c1() {
        return 0.0f;
    }

    @Override
    public final int f1() {
        return 0;
    }

    @Override
    public final int j() {
        hn0 hn0Var = (hn0) this.b;
        return hn0Var.a(hn0Var.e);
    }

    @Override
    public final int o1() {
        hn0 hn0Var = (hn0) this.b;
        int a = hn0Var.a(hn0Var.b);
        if (this.a >= 1.0f) {
            return a;
        }
        return en2.p(a, Math.round(Math.max(0.0f, this.a) * Color.alpha(a)));
    }

    @Override
    public final int y0() {
        return 0;
    }
}
