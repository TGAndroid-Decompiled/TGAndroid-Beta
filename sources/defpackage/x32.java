package defpackage;

import android.content.Context;
import android.view.View;
public final class x32 extends yb6 {
    public final y32 r;

    public x32(y32 y32Var, Context context) {
        super(context);
        this.r = y32Var;
    }

    @Override
    public final int k(int i, View view) {
        int k = super.k(i, view);
        j42 j42Var = (j42) this.r.V;
        return y69.f(8.0f, j42Var.O.getPaddingTop() - j42Var.d.W.c, k);
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
