package defpackage;

import android.content.Context;
import android.view.View;
public final class zw9 extends kce {
    public static final int b = 0;

    static {
        kce.h(new kce());
    }

    @Override
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        ax9 ax9Var = (ax9) view;
        jn0 jn0Var = (jn0) lceVar.H;
        ax9Var.a = jn0Var;
        ax9Var.w = (ty9) lceVar.I;
        ax9Var.x = qo6.a0;
        ax9Var.c(jn0Var);
    }

    @Override
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new ax9(context, krdVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
