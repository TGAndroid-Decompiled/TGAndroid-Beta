package defpackage;

import android.content.Context;
import android.view.View;
public final class xb extends edc {
    static {
        edc.h(new edc());
    }

    public static fdc i(int i, int i2, CharSequence charSequence, String str) {
        fdc L = fdc.L(xb.class);
        L.d = i;
        L.A = i2;
        L.k = 2131231110;
        L.m = charSequence;
        L.n = str;
        return L;
    }

    @Override
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        ((yb) view).a(fdcVar.A, fdcVar.k, fdcVar.m, fdcVar.n);
    }

    @Override
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new yb(context, ysbVar);
    }
}
