package defpackage;

import android.content.Context;
import android.view.View;
public final class zb extends bdc {
    static {
        bdc.h(new bdc());
    }

    public static cdc i(int i, String str, String str2) {
        cdc K = cdc.K(zb.class);
        K.k = i;
        K.m = str;
        K.n = str2;
        return K;
    }

    @Override
    public final void b(View view, cdc cdcVar, boolean z, lec lecVar, qec qecVar) {
        ((ac) view).a(cdcVar.k, cdcVar.m, cdcVar.n);
    }

    @Override
    public final View d(Context context, qb9 qb9Var, int i, vsb vsbVar) {
        return new ac(vsbVar, context, false);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
