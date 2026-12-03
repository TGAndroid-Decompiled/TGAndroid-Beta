package defpackage;

import android.content.Context;
import android.view.View;
public final class zga extends aec {
    public static final int b = 0;

    static {
        aec.h(new aec());
    }

    @Override
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        ((aha) view).set(becVar.A);
    }

    @Override
    public final boolean c(bec becVar, bec becVar2) {
        if (becVar.A == becVar2.A) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new aha(context, rtbVar);
    }

    @Override
    public final boolean e(bec becVar, bec becVar2) {
        if (becVar.d == becVar2.d) {
            return true;
        }
        return false;
    }
}
