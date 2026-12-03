package defpackage;

import android.content.Context;
import android.view.View;
public final class zp2 extends aec {
    public static final int b = 0;

    static {
        aec.h(new aec());
    }

    @Override
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        long j = becVar.C;
        ((aq2) view).a((int) j, (int) (j >>> 32), becVar.k, becVar.m, becVar.o, becVar.r);
    }

    @Override
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new aq2(rtbVar, context, false);
    }
}
