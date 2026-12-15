package defpackage;

import android.content.Context;
import android.view.View;
public final class xf6 extends yhc {
    public static final int b = 0;

    static {
        yhc.h(new yhc());
    }

    @Override
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        ((yf6) view).set((dg6) zhcVar.H);
    }

    @Override
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        yf6 yf6Var = new yf6(i, context, false);
        yf6Var.setLayoutParams(new ng9(-2, -2));
        return yf6Var;
    }

    @Override
    public final boolean e(zhc zhcVar, zhc zhcVar2) {
        if (zhcVar.H == zhcVar2.H) {
            return true;
        }
        return false;
    }
}
