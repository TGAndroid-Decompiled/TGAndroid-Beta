package defpackage;

import android.content.Context;
import android.view.View;
public final class yb extends zbc {
    static {
        zbc.h(new zbc());
    }

    public static acc i(int i, int i2, CharSequence charSequence, String str) {
        acc K = acc.K(yb.class);
        K.d = i;
        K.A = i2;
        K.k = 2131231110;
        K.m = charSequence;
        K.n = str;
        return K;
    }

    @Override
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        ((zb) view).a(accVar.A, accVar.k, accVar.m, accVar.n);
    }

    @Override
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new zb(context, trbVar);
    }
}
