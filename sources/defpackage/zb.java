package defpackage;

import android.content.Context;
import android.view.View;
public final class zb extends sac {
    static {
        sac.h(new sac());
    }

    public static tac i(int i, String str, String str2) {
        tac K = tac.K(zb.class);
        K.k = i;
        K.m = str;
        K.n = str2;
        return K;
    }

    @Override
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        ((ac) view).a(tacVar.k, tacVar.m, tacVar.n);
    }

    @Override
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new ac(kqbVar, context, false);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
