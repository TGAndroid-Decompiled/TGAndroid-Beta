package defpackage;

import android.content.Context;
import android.view.View;
public final class wh9 extends dbc {
    public static final int b = 0;

    static {
        dbc.h(new dbc());
    }

    @Override
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        xh9 xh9Var = (xh9) view;
        ml0 ml0Var = (ml0) ebcVar.H;
        xh9Var.a = ml0Var;
        xh9Var.F = (vh9) ebcVar.I;
        xh9Var.c(ml0Var);
        xh9Var.i();
    }

    @Override
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        xh9 xh9Var = new xh9(i, wqbVar, context);
        xh9Var.setBackground(new nj9(brb.v0(brb.d6, wqbVar)));
        return xh9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
