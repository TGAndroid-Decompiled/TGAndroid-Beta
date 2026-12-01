package defpackage;

import android.content.Context;
import android.view.View;
public final class xb extends bdc {
    static {
        bdc.h(new bdc());
    }

    public static cdc i(int i, int i2, CharSequence charSequence, String str) {
        cdc K = cdc.K(xb.class);
        K.d = i;
        K.A = i2;
        K.k = 2131231110;
        K.m = charSequence;
        K.n = str;
        return K;
    }

    @Override
    public final void b(View view, cdc cdcVar, boolean z, lec lecVar, qec qecVar) {
        ((yb) view).a(cdcVar.A, cdcVar.k, cdcVar.m, cdcVar.n);
    }

    @Override
    public final View d(Context context, qb9 qb9Var, int i, vsb vsbVar) {
        return new yb(context, vsbVar);
    }
}
