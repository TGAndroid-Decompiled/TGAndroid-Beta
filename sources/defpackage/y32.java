package defpackage;

import android.content.Context;
import android.view.View;
public final class y32 extends x86 {
    public final z32 r;

    public y32(z32 z32Var, Context context) {
        super(context);
        this.r = z32Var;
    }

    @Override
    public final int k(int i, View view) {
        int k = super.k(i, view);
        k42 k42Var = (k42) this.r.V;
        return ep9.f(8.0f, k42Var.L.getPaddingTop() - k42Var.d.T.c, k);
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
