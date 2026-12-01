package defpackage;

import android.content.Context;
import android.view.View;
public final class wm7 extends edc {
    public static final int b = 0;

    static {
        edc.h(new edc());
    }

    @Override
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        xm7 xm7Var = (xm7) view;
        xm7Var.a(fdcVar.d, fdcVar.A, (cdb) fdcVar.H);
        xm7Var.b(fdcVar.e, false);
        boolean z2 = fdcVar.f;
        if (xm7Var.h != z2) {
            xm7Var.h = z2;
            xm7Var.G.a(z2);
            xm7Var.invalidate();
        }
        xm7Var.setOnCheckboxClick(fdcVar.E);
    }

    @Override
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new xm7(context, ysbVar);
    }
}
