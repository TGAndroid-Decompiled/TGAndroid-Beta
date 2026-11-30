package defpackage;

import android.content.Context;
import android.view.View;
public final class zl2 extends sac {
    public static final int b = 0;

    static {
        sac.h(new sac());
    }

    @Override
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        view.requestLayout();
    }

    @Override
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        am2 am2Var = new am2(context, kqbVar, (byte) 0);
        am2Var.setIsSingleCell(true);
        am2Var.setViewType(35);
        return am2Var;
    }

    @Override
    public final boolean e(tac tacVar, tac tacVar2) {
        if (tacVar.d == tacVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
