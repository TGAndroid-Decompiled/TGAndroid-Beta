package defpackage;

import android.content.Context;
import android.view.View;
public final class zf6 extends fic {
    public static final int b = 0;

    static {
        fic.h(new fic());
    }

    @Override
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        ((ag6) view).set((fg6) gicVar.H);
    }

    @Override
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        ag6 ag6Var = new ag6(i, context, false);
        ag6Var.setLayoutParams(new qg9(-2, -2));
        return ag6Var;
    }

    @Override
    public final boolean e(gic gicVar, gic gicVar2) {
        if (gicVar.H == gicVar2.H) {
            return true;
        }
        return false;
    }
}
