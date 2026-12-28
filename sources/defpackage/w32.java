package defpackage;

import android.content.Context;
import android.view.View;
public final class w32 extends ub6 {
    public final x32 r;

    public w32(x32 x32Var, Context context) {
        super(context);
        this.r = x32Var;
    }

    @Override
    public final int k(int i, View view) {
        int k = super.k(i, view);
        i42 i42Var = (i42) this.r.V;
        return g59.f(8.0f, i42Var.O.getPaddingTop() - i42Var.d.W.c, k);
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
