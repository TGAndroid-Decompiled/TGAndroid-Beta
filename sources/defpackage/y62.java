package defpackage;

import android.content.Context;
import android.view.View;
public final class y62 extends f76 {
    public final v22 r;

    public y62(v22 v22Var, Context context) {
        super(context);
        this.r = v22Var;
    }

    @Override
    public final int k(int i, View view) {
        int i2;
        h72 h72Var = (h72) this.r.V;
        if (h72Var.W0) {
            i = -1;
        }
        int k = super.k(i, view);
        if (h72Var.W0) {
            k += hl.M(160.0f);
        }
        if (!h72Var.W0) {
            k = jl9.f(7.0f, h72Var.S0 - hl.m, k);
        }
        if (h72Var.W0 && k == 0 && (i2 = h72Var.X0) >= 0) {
            h72Var.k0(i2);
            h72Var.X0 = -1;
        }
        h72Var.W0 = false;
        return k;
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
