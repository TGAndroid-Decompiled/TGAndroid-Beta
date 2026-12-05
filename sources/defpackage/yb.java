package defpackage;

import android.content.Context;
import android.view.View;
public final class yb extends qfc {
    static {
        qfc.h(new qfc());
    }

    public static rfc i(int i, int i2, CharSequence charSequence, String str) {
        rfc L = rfc.L(yb.class);
        L.d = i;
        L.A = i2;
        L.k = 2131231110;
        L.m = charSequence;
        L.n = str;
        return L;
    }

    @Override
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        ((zb) view).a(rfcVar.A, rfcVar.k, rfcVar.m, rfcVar.n);
    }

    @Override
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new zb(context, hvbVar);
    }
}
