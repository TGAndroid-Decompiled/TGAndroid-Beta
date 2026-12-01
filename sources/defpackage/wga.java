package defpackage;

import android.content.Context;
import android.view.View;
public final class wga extends bdc {
    public static final int b = 0;

    static {
        bdc.h(new bdc());
    }

    @Override
    public final void b(View view, cdc cdcVar, boolean z, lec lecVar, qec qecVar) {
        Object obj = cdcVar.H;
        if (obj instanceof tw8) {
            tw8 tw8Var = (tw8) obj;
            ((yga) view).b(cdcVar.m, tw8Var.d, tw8Var.e, z);
        } else if (obj instanceof sf7) {
            ((yga) view).a(cdcVar.m, ((sf7) obj).b, true, z);
        }
    }

    @Override
    public final View d(Context context, qb9 qb9Var, int i, vsb vsbVar) {
        return new yga(context);
    }
}
