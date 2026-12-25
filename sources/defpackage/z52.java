package defpackage;

import android.content.Context;
import android.view.View;
public final class z52 extends ci6 {
    public final a62 r;

    public z52(a62 a62Var, Context context) {
        super(context);
        this.r = a62Var;
    }

    @Override
    public final int k(int i, View view) {
        int k = super.k(i, view);
        l62 l62Var = (l62) this.r.V;
        return hd9.f(8.0f, l62Var.O.getPaddingTop() - l62Var.d.W.c, k);
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
