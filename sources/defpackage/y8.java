package defpackage;

import android.content.Context;
import android.view.View;
public final class y8 extends x57 {
    public final byte l = 0;
    public final b9 m;

    public y8(b9 b9Var, Context context, cjb cjbVar, View view) {
        super(context, cjbVar, view, false, 2130968608, 0);
        this.m = b9Var;
        if ((cjbVar.A.x & 32) != 32) {
            View view2 = b9Var.r;
            this.e = view2 == null ? (View) b9Var.n : view2;
        }
        tr9 tr9Var = b9Var.N;
        this.h = tr9Var;
        u57 u57Var = this.i;
        if (u57Var != null) {
            u57Var.g(tr9Var);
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
                k57 k57Var = b9Var.c;
                if (k57Var != null) {
                    k57Var.c(true);
                }
                b9Var.J = null;
                super.c();
                return;
        }
    }

    public y8(b9 b9Var, Context context, k57 k57Var, View view) {
        super(context, k57Var, view, true, 2130968608, 0);
        this.m = b9Var;
        this.f = 8388613;
        tr9 tr9Var = b9Var.N;
        this.h = tr9Var;
        u57 u57Var = this.i;
        if (u57Var != null) {
            u57Var.g(tr9Var);
        }
    }
}
