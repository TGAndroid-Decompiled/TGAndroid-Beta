package defpackage;

import android.content.Context;
import android.view.View;
public final class yb extends bec {
    static {
        bec.h(new bec());
    }

    public static cec i(int i, int i2, CharSequence charSequence, String str) {
        cec L = cec.L(yb.class);
        L.d = i;
        L.A = i2;
        L.k = 2131231110;
        L.m = charSequence;
        L.n = str;
        return L;
    }

    @Override
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        ((zb) view).a(cecVar.A, cecVar.k, cecVar.m, cecVar.n);
    }

    @Override
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new zb(context, stbVar);
    }
}
