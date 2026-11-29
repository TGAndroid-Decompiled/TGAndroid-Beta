package defpackage;

import android.content.Context;
import android.view.View;
public final class yb extends dbc {
    static {
        dbc.h(new dbc());
    }

    public static ebc i(int i, int i2, CharSequence charSequence, String str) {
        ebc K = ebc.K(yb.class);
        K.d = i;
        K.A = i2;
        K.k = 2131231108;
        K.m = charSequence;
        K.n = str;
        return K;
    }

    @Override
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        ((zb) view).a(ebcVar.A, ebcVar.k, ebcVar.m, ebcVar.n);
    }

    @Override
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new zb(context, wqbVar);
    }
}
