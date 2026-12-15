package defpackage;

import android.content.Context;
import android.view.View;
public final class wn9 extends yhc {
    public static final int b = 0;

    static {
        yhc.h(new yhc());
    }

    @Override
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        xn9 xn9Var = (xn9) view;
        wl0 wl0Var = (wl0) zhcVar.H;
        xn9Var.a = wl0Var;
        xn9Var.F = (vn9) zhcVar.I;
        xn9Var.c(wl0Var);
        xn9Var.h();
    }

    @Override
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        xn9 xn9Var = new xn9(i, rxbVar, context);
        xn9Var.setBackground(new mp9(vxb.u0(vxb.X5, rxbVar)));
        return xn9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
