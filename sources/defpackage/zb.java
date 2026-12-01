package defpackage;

import android.content.Context;
import android.view.View;
public final class zb extends gdc {
    static {
        gdc.h(new gdc());
    }

    public static hdc i(int i, String str, String str2) {
        hdc L = hdc.L(zb.class);
        L.k = i;
        L.m = str;
        L.n = str2;
        return L;
    }

    @Override
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        ((ac) view).a(hdcVar.k, hdcVar.m, hdcVar.n);
    }

    @Override
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new ac(atbVar, context, false);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
