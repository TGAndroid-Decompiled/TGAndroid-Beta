package defpackage;

import android.content.Context;
import android.view.View;
public final class xs9 extends qfc {
    public static final int b = 0;

    static {
        qfc.h(new qfc());
    }

    @Override
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        ((zs9) view).d((kl0) rfcVar.H, (ws9) rfcVar.I, rfcVar.s);
    }

    @Override
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        zs9 zs9Var = new zs9(context, hvbVar);
        zs9Var.setBackground(new kn9(lvb.v0(lvb.d6, hvbVar)));
        return zs9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
