package defpackage;

import android.content.Context;
import android.view.View;
public final class zb extends edc {
    static {
        edc.h(new edc());
    }

    public static fdc i(int i, String str, String str2) {
        fdc L = fdc.L(zb.class);
        L.k = i;
        L.m = str;
        L.n = str2;
        return L;
    }

    @Override
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        ((ac) view).a(fdcVar.k, fdcVar.m, fdcVar.n);
    }

    @Override
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new ac(ysbVar, context, false);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
