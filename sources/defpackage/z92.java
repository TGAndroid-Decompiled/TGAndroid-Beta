package defpackage;

import android.content.Context;
import android.view.View;
public final class z92 extends vg6 {
    public final f52 r;

    public z92(f52 f52Var, Context context) {
        super(context);
        this.r = f52Var;
    }

    @Override
    public final int k(int i, View view) {
        int k = super.k(i, view);
        da2 da2Var = (da2) this.r.V;
        return le9.g(8.0f, da2Var.O.getPaddingTop() - da2Var.d.W.c, k);
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
