package defpackage;

import android.content.Context;
import android.view.View;
public final class yb extends aec {
    static {
        aec.h(new aec());
    }

    public static bec i(int i, int i2, CharSequence charSequence, String str) {
        bec L = bec.L(yb.class);
        L.d = i;
        L.A = i2;
        L.k = 2131231110;
        L.m = charSequence;
        L.n = str;
        return L;
    }

    @Override
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        ((zb) view).a(becVar.A, becVar.k, becVar.m, becVar.n);
    }

    @Override
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new zb(context, rtbVar);
    }
}
