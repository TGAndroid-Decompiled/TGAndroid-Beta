package defpackage;

import android.content.Context;
import android.view.View;
public final class y52 extends vg6 {
    public final f52 r;

    public y52(f52 f52Var, Context context) {
        super(context);
        this.r = f52Var;
    }

    @Override
    public final int k(int i, View view) {
        int k = super.k(i, view);
        j62 j62Var = (j62) this.r.V;
        return le9.g(56.0f, j62Var.N.getPaddingTop() - j62Var.d.W.c, k);
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
