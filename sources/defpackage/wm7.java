package defpackage;

import android.content.Context;
import android.view.View;
public final class wm7 extends gdc {
    public static final int b = 0;

    static {
        gdc.h(new gdc());
    }

    @Override
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        xm7 xm7Var = (xm7) view;
        xm7Var.a(hdcVar.d, hdcVar.A, (ddb) hdcVar.H);
        xm7Var.b(hdcVar.e, false);
        boolean z2 = hdcVar.f;
        if (xm7Var.h != z2) {
            xm7Var.h = z2;
            xm7Var.G.a(z2);
            xm7Var.invalidate();
        }
        xm7Var.setOnCheckboxClick(hdcVar.E);
    }

    @Override
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new xm7(context, atbVar);
    }
}
