package defpackage;

import android.content.Context;
import android.view.View;
public final class z8 extends b77 {
    public final byte l = 0;
    public final c9 m;

    public z8(c9 c9Var, Context context, jlb jlbVar, View view) {
        super(context, jlbVar, view, false, 2130968608, 0);
        this.m = c9Var;
        if ((jlbVar.A.x & 32) != 32) {
            View view2 = c9Var.r;
            this.e = view2 == null ? (View) c9Var.n : view2;
        }
        qt9 qt9Var = c9Var.N;
        this.h = qt9Var;
        y67 y67Var = this.i;
        if (y67Var != null) {
            y67Var.h(qt9Var);
        }
    }

    @Override
    public final void c() {
        byte b = this.l;
        c9 c9Var = this.m;
        switch (b) {
            case 0:
                c9Var.K = null;
                super.c();
                return;
            default:
                o67 o67Var = c9Var.c;
                if (o67Var != null) {
                    o67Var.c(true);
                }
                c9Var.J = null;
                super.c();
                return;
        }
    }

    public z8(c9 c9Var, Context context, o67 o67Var, View view) {
        super(context, o67Var, view, true, 2130968608, 0);
        this.m = c9Var;
        this.f = 8388613;
        qt9 qt9Var = c9Var.N;
        this.h = qt9Var;
        y67 y67Var = this.i;
        if (y67Var != null) {
            y67Var.h(qt9Var);
        }
    }
}
