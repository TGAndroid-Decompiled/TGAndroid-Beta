package defpackage;

import android.content.Context;
import android.view.View;
public final class wia extends qfc {
    public static final int b = 0;

    static {
        qfc.h(new qfc());
    }

    @Override
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        Object obj = rfcVar.H;
        if (obj instanceof wy8) {
            wy8 wy8Var = (wy8) obj;
            ((yia) view).b(rfcVar.m, wy8Var.d, wy8Var.e, z);
        } else if (obj instanceof xg7) {
            ((yia) view).a(rfcVar.m, ((xg7) obj).b, true, z);
        }
    }

    @Override
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new yia(context);
    }
}
