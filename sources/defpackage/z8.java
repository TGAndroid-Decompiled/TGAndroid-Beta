package defpackage;

import android.content.Context;
import android.view.View;
public final class z8 extends ca7 {
    public final byte l = 0;
    public final c9 m;

    public z8(c9 c9Var, Context context, nob nobVar, View view) {
        super(context, nobVar, view, false, 2130968608, 0);
        this.m = c9Var;
        if ((nobVar.A.x & 32) != 32) {
            View view2 = c9Var.r;
            this.e = view2 == null ? (View) c9Var.n : view2;
        }
        sw9 sw9Var = c9Var.Q;
        this.h = sw9Var;
        z97 z97Var = this.i;
        if (z97Var != null) {
            z97Var.h(sw9Var);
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
                p97 p97Var = c9Var.c;
                if (p97Var != null) {
                    p97Var.c(true);
                }
                c9Var.M = null;
                super.c();
                return;
        }
    }

    public z8(c9 c9Var, Context context, p97 p97Var, View view) {
        super(context, p97Var, view, true, 2130968608, 0);
        this.m = c9Var;
        this.f = 8388613;
        sw9 sw9Var = c9Var.Q;
        this.h = sw9Var;
        z97 z97Var = this.i;
        if (z97Var != null) {
            z97Var.h(sw9Var);
        }
    }
}
