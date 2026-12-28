package defpackage;

import android.content.Context;
import android.view.View;
public final class z8 extends w87 {
    public final byte l = 0;
    public final c9 m;

    public z8(c9 c9Var, Context context, fmb fmbVar, View view) {
        super(context, fmbVar, view, false, 2130968608, 0);
        this.m = c9Var;
        if ((fmbVar.A.x & 32) != 32) {
            View view2 = c9Var.r;
            this.e = view2 == null ? (View) c9Var.n : view2;
        }
        yu9 yu9Var = c9Var.Q;
        this.h = yu9Var;
        t87 t87Var = this.i;
        if (t87Var != null) {
            t87Var.h(yu9Var);
        }
    }

    @Override
    public final void c() {
        byte b = this.l;
        c9 c9Var = this.m;
        switch (b) {
            case 0:
                c9Var.N = null;
                super.c();
                return;
            default:
                j87 j87Var = c9Var.c;
                if (j87Var != null) {
                    j87Var.c(true);
                }
                c9Var.M = null;
                super.c();
                return;
        }
    }

    public z8(c9 c9Var, Context context, j87 j87Var, View view) {
        super(context, j87Var, view, true, 2130968608, 0);
        this.m = c9Var;
        this.f = 8388613;
        yu9 yu9Var = c9Var.Q;
        this.h = yu9Var;
        t87 t87Var = this.i;
        if (t87Var != null) {
            t87Var.h(yu9Var);
        }
    }
}
