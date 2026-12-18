package defpackage;

import android.content.Context;
import android.view.View;
public final class zr2 extends yqc {
    public static final int b = 0;

    static {
        yqc.h(new yqc());
    }

    @Override
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        long j = zqcVar.C;
        ((as2) view).a((int) j, (int) (j >>> 32), zqcVar.k, zqcVar.m, zqcVar.o, zqcVar.r);
    }

    @Override
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new as2(f6cVar, context, false);
    }
}
