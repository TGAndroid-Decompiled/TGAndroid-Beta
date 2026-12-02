package defpackage;

import android.content.Context;
import android.view.View;
public final class zp2 extends bec {
    public static final int b = 0;

    static {
        bec.h(new bec());
    }

    @Override
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        long j = cecVar.C;
        ((aq2) view).a((int) j, (int) (j >>> 32), cecVar.k, cecVar.m, cecVar.o, cecVar.r);
    }

    @Override
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new aq2(stbVar, context, false);
    }
}
