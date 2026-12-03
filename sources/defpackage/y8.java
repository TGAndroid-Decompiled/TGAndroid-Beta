package defpackage;

import android.content.Context;
import android.view.View;
public final class y8 extends p67 {
    public final byte l = 1;
    public final b9 m;

    public y8(b9 b9Var, Context context, vjb vjbVar, View view) {
        super(context, vjbVar, view, false, 2130968608, 0);
        this.m = b9Var;
        if ((vjbVar.A.x & 32) != 32) {
            View view2 = b9Var.r;
            this.e = view2 == null ? (View) b9Var.n : view2;
        }
        ks9 ks9Var = b9Var.N;
        this.h = ks9Var;
        m67 m67Var = this.i;
        if (m67Var != null) {
            m67Var.g(ks9Var);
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
                c67 c67Var = b9Var.c;
                if (c67Var != null) {
                    c67Var.c(true);
                }
                b9Var.J = null;
                super.c();
                return;
        }
    }

    public y8(b9 b9Var, Context context, c67 c67Var, View view) {
        super(context, c67Var, view, true, 2130968608, 0);
        this.m = b9Var;
        this.f = 8388613;
        ks9 ks9Var = b9Var.N;
        this.h = ks9Var;
        m67 m67Var = this.i;
        if (m67Var != null) {
            m67Var.g(ks9Var);
        }
    }
}
