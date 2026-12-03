package defpackage;

import android.content.Context;
import android.view.View;
public final class y8 extends r67 {
    public final byte l = 1;
    public final b9 m;

    public y8(b9 b9Var, Context context, wjb wjbVar, View view) {
        super(context, wjbVar, view, false, 2130968608, 0);
        this.m = b9Var;
        if ((wjbVar.A.x & 32) != 32) {
            View view2 = b9Var.r;
            this.e = view2 == null ? (View) b9Var.n : view2;
        }
        ls9 ls9Var = b9Var.N;
        this.h = ls9Var;
        o67 o67Var = this.i;
        if (o67Var != null) {
            o67Var.g(ls9Var);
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
                e67 e67Var = b9Var.c;
                if (e67Var != null) {
                    e67Var.c(true);
                }
                b9Var.J = null;
                super.c();
                return;
        }
    }

    public y8(b9 b9Var, Context context, e67 e67Var, View view) {
        super(context, e67Var, view, true, 2130968608, 0);
        this.m = b9Var;
        this.f = 8388613;
        ls9 ls9Var = b9Var.N;
        this.h = ls9Var;
        o67 o67Var = this.i;
        if (o67Var != null) {
            o67Var.g(ls9Var);
        }
    }
}
