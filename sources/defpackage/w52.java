package defpackage;

import android.content.Context;
import android.view.View;
public final class w52 extends yb6 {
    public final y32 r;

    public w52(y32 y32Var, Context context) {
        super(context);
        this.r = y32Var;
    }

    @Override
    public final int k(int i, View view) {
        int k = super.k(i, view);
        b62 b62Var = (b62) this.r.V;
        return k - (b62Var.j0.getPaddingTop() - (b62Var.L0 - b62Var.K0));
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 2;
    }
}
