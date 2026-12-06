package defpackage;

import android.content.Context;
import android.view.View;
public final class yl9 extends xfc {
    public static final int b = 0;

    static {
        xfc.h(new xfc());
    }

    @Override
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        ((zl9) view).i((ql0) yfcVar.H, (ip9) yfcVar.I);
    }

    @Override
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        zl9 zl9Var = new zl9(i, nvbVar, context);
        zl9Var.setBackground(new vn9(svb.w0(svb.d6, nvbVar)));
        return zl9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
