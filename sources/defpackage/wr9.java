package defpackage;

import android.content.Context;
import android.view.View;
public final class wr9 extends yhc {
    public static final int b = 0;

    static {
        yhc.h(new yhc());
    }

    @Override
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        ((xr9) view).g((wl0) zhcVar.H, (vr9) zhcVar.I);
    }

    @Override
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new xr9(i, rxbVar, context);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
