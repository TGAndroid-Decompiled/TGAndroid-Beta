package defpackage;

import android.content.Context;
import android.view.View;
public final class xm2 extends dbc {
    public static final int b = 0;

    static {
        dbc.h(new dbc());
    }

    @Override
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        view.requestLayout();
    }

    @Override
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        ym2 ym2Var = new ym2(context, wqbVar, (byte) 0);
        ym2Var.setIsSingleCell(true);
        ym2Var.setViewType(35);
        return ym2Var;
    }

    @Override
    public final boolean e(ebc ebcVar, ebc ebcVar2) {
        if (ebcVar.d == ebcVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
