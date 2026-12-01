package defpackage;

import android.content.Context;
import android.view.View;
public final class xb extends gdc {
    static {
        gdc.h(new gdc());
    }

    public static hdc i(int i, int i2, CharSequence charSequence, String str) {
        hdc L = hdc.L(xb.class);
        L.d = i;
        L.A = i2;
        L.k = 2131231110;
        L.m = charSequence;
        L.n = str;
        return L;
    }

    @Override
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        ((yb) view).a(hdcVar.A, hdcVar.k, hdcVar.m, hdcVar.n);
    }

    @Override
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new yb(context, atbVar);
    }
}
