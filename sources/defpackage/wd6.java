package defpackage;

import android.content.Context;
import android.view.View;
public final class wd6 extends qfc {
    public static final int b = 0;

    static {
        qfc.h(new qfc());
    }

    @Override
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        ((xd6) view).set((zd6) rfcVar.H);
    }

    @Override
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new xd6(context);
    }

    @Override
    public final boolean e(rfc rfcVar, rfc rfcVar2) {
        if (rfcVar.H == rfcVar2.H) {
            return true;
        }
        return false;
    }
}
