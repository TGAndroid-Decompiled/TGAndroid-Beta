package defpackage;

import android.content.Context;
import android.view.View;
public final class w82 extends pb6 {
    public final d42 r;

    public w82(d42 d42Var, Context context) {
        super(context);
        this.r = d42Var;
    }

    @Override
    public final int k(int i, View view) {
        int k = super.k(i, view);
        a92 a92Var = (a92) this.r.V;
        return qs9.f(8.0f, a92Var.L.getPaddingTop() - a92Var.d.T.c, k);
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
