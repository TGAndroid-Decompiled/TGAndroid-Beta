package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class z7a extends gdc {
    public static final int b = 0;

    static {
        gdc.h(new gdc());
    }

    @Override
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        a8a a8aVar = (a8a) view;
        a8aVar.setUser((TLRPC.User) hdcVar.H);
        a8aVar.c(hdcVar.e, false);
        a8aVar.setDivider(z);
    }

    @Override
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new a8a(context, true, false, atbVar, false);
    }
}
