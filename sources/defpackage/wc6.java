package defpackage;

import android.content.Context;
import android.view.View;
public final class wc6 extends zef {
    public static final int b = 0;

    static {
        zef.h(new zef());
    }

    @Override
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        ((xc6) view).set((zc6) affVar.H);
    }

    @Override
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new xc6(context);
    }

    @Override
    public final boolean e(aff affVar, aff affVar2) {
        if (affVar.H == affVar2.H) {
            return true;
        }
        return false;
    }
}
