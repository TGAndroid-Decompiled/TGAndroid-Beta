package defpackage;

import android.content.Context;
import android.view.View;
public final class xp9 extends xkc {
    public static final int b = 0;

    static {
        xkc.h(new xkc());
    }

    @Override
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        yp9 yp9Var = (yp9) view;
        vl0 vl0Var = (vl0) ykcVar.H;
        yp9Var.a = vl0Var;
        yp9Var.F = (wp9) ykcVar.I;
        yp9Var.c(vl0Var);
        yp9Var.i();
    }

    @Override
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        yp9 yp9Var = new yp9(i, k0cVar, context);
        yp9Var.setBackground(new pr9(p0c.u0(p0c.X5, k0cVar)));
        return yp9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
