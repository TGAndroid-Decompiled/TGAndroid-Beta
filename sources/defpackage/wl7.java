package defpackage;

import android.content.Context;
import android.view.View;
public final class wl7 extends zbc {
    public static final int b = 0;

    static {
        zbc.h(new zbc());
    }

    @Override
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        xl7 xl7Var = (xl7) view;
        xl7Var.a(accVar.d, accVar.A, (zbb) accVar.H);
        xl7Var.b(accVar.e, false);
        boolean z2 = accVar.f;
        if (xl7Var.h != z2) {
            xl7Var.h = z2;
            xl7Var.G.a(z2);
            xl7Var.invalidate();
        }
        xl7Var.setOnCheckboxClick(accVar.E);
    }

    @Override
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new xl7(context, trbVar);
    }
}
