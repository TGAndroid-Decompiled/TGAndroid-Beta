package defpackage;

import android.content.Context;
import android.view.View;
public final class wka extends jic {
    public static final int b = 0;

    static {
        jic.h(new jic());
    }

    @Override
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        ((xka) view).set(kicVar.A);
    }

    @Override
    public final boolean c(kic kicVar, kic kicVar2) {
        if (kicVar.A == kicVar2.A) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        return new xka(context, cybVar);
    }

    @Override
    public final boolean e(kic kicVar, kic kicVar2) {
        if (kicVar.d == kicVar2.d) {
            return true;
        }
        return false;
    }
}
