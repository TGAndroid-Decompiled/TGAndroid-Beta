package defpackage;

import android.content.Context;
import android.view.View;
public final class xd6 extends xfc {
    public static final int b = 0;

    static {
        xfc.h(new xfc());
    }

    @Override
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        ((yd6) view).set((de6) yfcVar.H);
    }

    @Override
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        yd6 yd6Var = new yd6(i, context, false);
        yd6Var.setLayoutParams(new qe9(-2, -2));
        return yd6Var;
    }

    @Override
    public final boolean e(yfc yfcVar, yfc yfcVar2) {
        if (yfcVar.H == yfcVar2.H) {
            return true;
        }
        return false;
    }
}
