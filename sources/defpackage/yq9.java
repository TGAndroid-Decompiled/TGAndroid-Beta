package defpackage;

import android.content.Context;
import android.view.View;
public final class yq9 extends bdc {
    public static final int b = 0;

    static {
        bdc.h(new bdc());
    }

    @Override
    public final void b(View view, cdc cdcVar, boolean z, lec lecVar, qec qecVar) {
        ((ar9) view).d((xk0) cdcVar.H, (xq9) cdcVar.I, cdcVar.s);
    }

    @Override
    public final View d(Context context, qb9 qb9Var, int i, vsb vsbVar) {
        ar9 ar9Var = new ar9(context, vsbVar);
        ar9Var.setBackground(new kl9(zsb.v0(zsb.d6, vsbVar)));
        return ar9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
