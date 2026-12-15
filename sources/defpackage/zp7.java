package defpackage;

import android.content.Context;
import android.view.View;
public final class zp7 extends jic {
    public static final int b = 0;

    static {
        jic.h(new jic());
    }

    @Override
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        aq7 aq7Var = (aq7) view;
        aq7Var.a(kicVar.d, kicVar.A, (iib) kicVar.H);
        aq7Var.b(kicVar.e, false);
        boolean z2 = kicVar.f;
        if (aq7Var.h != z2) {
            aq7Var.h = z2;
            aq7Var.G.a(z2);
            aq7Var.invalidate();
        }
        aq7Var.setOnCheckboxClick(kicVar.E);
    }

    @Override
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        return new aq7(context, cybVar);
    }
}
