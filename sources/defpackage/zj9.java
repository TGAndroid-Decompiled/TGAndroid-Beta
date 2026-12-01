package defpackage;

import android.content.Context;
import android.view.View;
public final class zj9 extends gdc {
    public static final int b = 0;

    static {
        gdc.h(new gdc());
    }

    @Override
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        ak9 ak9Var = (ak9) view;
        xk0 xk0Var = (xk0) hdcVar.H;
        ak9Var.a = xk0Var;
        ak9Var.F = (yj9) hdcVar.I;
        ak9Var.c(xk0Var);
        ak9Var.i();
    }

    @Override
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        ak9 ak9Var = new ak9(i, atbVar, context);
        ak9Var.setBackground(new ol9(etb.v0(etb.d6, atbVar)));
        return ak9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
