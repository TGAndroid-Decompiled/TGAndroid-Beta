package defpackage;

import android.content.Context;
import android.view.View;
public final class x32 extends h96 {
    public final y32 r;

    public x32(y32 y32Var, Context context) {
        super(context);
        this.r = y32Var;
    }

    @Override
    public final int k(int i, View view) {
        int k = super.k(i, view);
        j42 j42Var = (j42) this.r.V;
        return io9.f(8.0f, j42Var.L.getPaddingTop() - j42Var.d.T.c, k);
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
