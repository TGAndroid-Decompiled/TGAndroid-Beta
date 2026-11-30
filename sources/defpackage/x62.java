package defpackage;

import android.content.Context;
import android.view.View;
public final class x62 extends b66 {
    public final v22 r;

    public x62(v22 v22Var, Context context) {
        super(context);
        this.r = v22Var;
    }

    @Override
    public final int k(int i, View view) {
        int i2;
        g72 g72Var = (g72) this.r.V;
        if (g72Var.W0) {
            i = -1;
        }
        int k = super.k(i, view);
        if (g72Var.W0) {
            k += gl.M(160.0f);
        }
        if (!g72Var.W0) {
            k = ck9.f(7.0f, g72Var.S0 - gl.m, k);
        }
        if (g72Var.W0 && k == 0 && (i2 = g72Var.X0) >= 0) {
            g72Var.j0(i2);
            g72Var.X0 = -1;
        }
        g72Var.W0 = false;
        return k;
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
