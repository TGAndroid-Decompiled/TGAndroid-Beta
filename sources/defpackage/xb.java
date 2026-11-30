package defpackage;

import android.content.Context;
import android.view.View;
public final class xb extends sac {
    static {
        sac.h(new sac());
    }

    public static tac i(int i, int i2, CharSequence charSequence, String str) {
        tac K = tac.K(xb.class);
        K.d = i;
        K.A = i2;
        K.k = 2131231110;
        K.m = charSequence;
        K.n = str;
        return K;
    }

    @Override
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        ((yb) view).a(tacVar.A, tacVar.k, tacVar.m, tacVar.n);
    }

    @Override
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new yb(context, kqbVar);
    }
}
