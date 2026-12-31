package defpackage;

import android.content.Context;
import android.view.View;
public final class wn9 extends zef {
    public static final int b = 0;

    static {
        zef.h(new zef());
    }

    @Override
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        xn9 xn9Var = (xn9) view;
        xn9Var.set((trc) affVar.H);
        xn9Var.setTranslationLoading(affVar.e);
    }

    @Override
    public final boolean c(aff affVar, aff affVar2) {
        if (affVar.d == affVar2.d && affVar.H == affVar2.H && affVar.e == affVar2.e) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        xn9 xn9Var = new xn9(i, wueVar, context);
        xn9Var.setPadding(pm.M(20.0f), 0, pm.M(20.0f), pm.M(16.0f));
        return xn9Var;
    }

    @Override
    public final boolean e(aff affVar, aff affVar2) {
        if (affVar.d == affVar2.d) {
            return true;
        }
        return false;
    }
}
