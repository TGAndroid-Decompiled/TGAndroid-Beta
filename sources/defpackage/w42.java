package defpackage;

import android.content.Context;
import android.view.View;
public final class w42 extends rb6 {
    public final d42 r;

    public w42(d42 d42Var, Context context) {
        super(context);
        this.r = d42Var;
    }

    @Override
    public final int k(int i, View view) {
        int k = super.k(i, view);
        h52 h52Var = (h52) this.r.V;
        return ss9.f(56.0f, h52Var.K.getPaddingTop() - h52Var.d.T.c, k);
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
