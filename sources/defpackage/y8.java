package defpackage;

import android.content.Context;
import android.view.View;
public final class y8 extends y47 {
    public final byte l = 1;
    public final b9 m;

    public y8(b9 b9Var, Context context, xhb xhbVar, View view) {
        super(context, xhbVar, view, false, 2130968608, 0);
        this.m = b9Var;
        if ((xhbVar.A.x & 32) != 32) {
            View view2 = b9Var.r;
            this.e = view2 == null ? (View) b9Var.n : view2;
        }
        rq9 rq9Var = b9Var.N;
        this.h = rq9Var;
        v47 v47Var = this.i;
        if (v47Var != null) {
            v47Var.h(rq9Var);
        }
    }

    @Override
    public final void c() {
        byte b = this.l;
        b9 b9Var = this.m;
        switch (b) {
            case 0:
                b9Var.K = null;
                super.c();
                return;
            default:
                l47 l47Var = b9Var.c;
                if (l47Var != null) {
                    l47Var.c(true);
                }
                b9Var.J = null;
                super.c();
                return;
        }
    }

    public y8(b9 b9Var, Context context, l47 l47Var, View view) {
        super(context, l47Var, view, true, 2130968608, 0);
        this.m = b9Var;
        this.f = 8388613;
        rq9 rq9Var = b9Var.N;
        this.h = rq9Var;
        v47 v47Var = this.i;
        if (v47Var != null) {
            v47Var.h(rq9Var);
        }
    }
}
