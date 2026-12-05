package defpackage;

import android.content.Context;
import android.view.View;
public final class x52 extends h96 {
    public final y32 r;

    public x52(y32 y32Var, Context context) {
        super(context);
        this.r = y32Var;
    }

    @Override
    public final int k(int i, View view) {
        int k = super.k(i, view);
        c62 c62Var = (c62) this.r.V;
        return k - (c62Var.g0.getPaddingTop() - (c62Var.I0 - c62Var.H0));
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 2;
    }
}
