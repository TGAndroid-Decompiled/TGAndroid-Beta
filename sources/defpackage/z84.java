package defpackage;

import android.content.Context;
import android.view.View;
public final class z84 extends yqc {
    public static final int b = 0;

    static {
        yqc.h(new yqc());
    }

    @Override
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        a94 a94Var = (a94) view;
        a94Var.n = (yvc) zqcVar.H;
        a94Var.r = zqcVar;
        a94Var.b(zqcVar.A, false);
    }

    @Override
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new a94(context, f6cVar);
    }
}
