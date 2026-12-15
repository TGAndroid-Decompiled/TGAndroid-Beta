package defpackage;

import android.content.Context;
import android.view.View;
public final class zn9 extends fic {
    public static final int b = 0;

    static {
        fic.h(new fic());
    }

    @Override
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        ao9 ao9Var = (ao9) view;
        wl0 wl0Var = (wl0) gicVar.H;
        ao9Var.a = wl0Var;
        ao9Var.F = (yn9) gicVar.I;
        ao9Var.c(wl0Var);
        ao9Var.h();
    }

    @Override
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        ao9 ao9Var = new ao9(i, yxbVar, context);
        ao9Var.setBackground(new qp9(cyb.u0(cyb.X5, yxbVar)));
        return ao9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
