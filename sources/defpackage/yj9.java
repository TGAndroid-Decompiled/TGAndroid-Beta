package defpackage;

import android.content.Context;
import android.view.View;
public final class yj9 extends edc {
    public static final int b = 0;

    static {
        edc.h(new edc());
    }

    @Override
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        zj9 zj9Var = (zj9) view;
        xk0 xk0Var = (xk0) fdcVar.H;
        zj9Var.a = xk0Var;
        zj9Var.F = (xj9) fdcVar.I;
        zj9Var.c(xk0Var);
        zj9Var.i();
    }

    @Override
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        zj9 zj9Var = new zj9(i, ysbVar, context);
        zj9Var.setBackground(new nl9(ctb.v0(ctb.d6, ysbVar)));
        return zj9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
