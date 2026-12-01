package defpackage;

import android.content.Context;
import android.view.View;
public final class y8 extends w57 {
    public final byte l = 0;
    public final b9 m;

    public y8(b9 b9Var, Context context, djb djbVar, View view) {
        super(context, djbVar, view, false, 2130968608, 0);
        this.m = b9Var;
        if ((djbVar.A.x & 32) != 32) {
            View view2 = b9Var.r;
            this.e = view2 == null ? (View) b9Var.n : view2;
        }
        vr9 vr9Var = b9Var.N;
        this.h = vr9Var;
        t57 t57Var = this.i;
        if (t57Var != null) {
            t57Var.g(vr9Var);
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
                j57 j57Var = b9Var.c;
                if (j57Var != null) {
                    j57Var.c(true);
                }
                b9Var.J = null;
                super.c();
                return;
        }
    }

    public y8(b9 b9Var, Context context, j57 j57Var, View view) {
        super(context, j57Var, view, true, 2130968608, 0);
        this.m = b9Var;
        this.f = 8388613;
        vr9 vr9Var = b9Var.N;
        this.h = vr9Var;
        t57 t57Var = this.i;
        if (t57Var != null) {
            t57Var.g(vr9Var);
        }
    }
}
