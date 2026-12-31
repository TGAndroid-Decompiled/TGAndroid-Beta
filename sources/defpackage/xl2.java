package defpackage;

import android.content.Context;
import android.view.View;
public final class xl2 extends zef {
    public static final int b = 0;

    static {
        zef.h(new zef());
    }

    @Override
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        view.requestLayout();
    }

    @Override
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        yl2 yl2Var = new yl2(context, wueVar, (byte) 0);
        yl2Var.setIsSingleCell(true);
        yl2Var.setViewType(35);
        return yl2Var;
    }

    @Override
    public final boolean e(aff affVar, aff affVar2) {
        if (affVar.d == affVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
