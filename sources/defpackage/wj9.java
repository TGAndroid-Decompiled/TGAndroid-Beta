package defpackage;

import android.content.Context;
import android.view.View;
public final class wj9 extends xfc {
    static {
        xfc.h(new xfc());
    }

    public static yfc i(String str) {
        yfc L = yfc.L(wj9.class);
        L.m = str;
        return L;
    }

    @Override
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        ((xj9) view).set(yfcVar.m);
    }

    @Override
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new xj9(context, nvbVar);
    }
}
