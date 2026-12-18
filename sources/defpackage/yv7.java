package defpackage;

import android.content.Context;
import android.view.View;
public final class yv7 extends yqc {
    public static final int b = 0;

    static {
        yqc.h(new yqc());
    }

    @Override
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        zv7 zv7Var = (zv7) view;
        zv7Var.a(zqcVar.d, zqcVar.A, (aqb) zqcVar.H);
        zv7Var.b(zqcVar.e, false);
        boolean z2 = zqcVar.f;
        if (zv7Var.h != z2) {
            zv7Var.h = z2;
            zv7Var.J.a(z2);
            zv7Var.invalidate();
        }
        zv7Var.setOnCheckboxClick(zqcVar.E);
    }

    @Override
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new zv7(context, f6cVar);
    }
}
