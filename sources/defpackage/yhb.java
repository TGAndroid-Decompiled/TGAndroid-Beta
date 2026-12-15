package defpackage;

import android.content.Context;
import android.view.View;
public final class yhb extends jic {
    public static final int c = 0;
    public it2 b;

    static {
        jic.h(new jic());
    }

    @Override
    public final void a(gg9 gg9Var, View view, kic kicVar) {
        boolean z;
        wsa wsaVar = (wsa) view;
        if (kicVar != null && kicVar.h) {
            z = true;
        } else {
            z = false;
        }
        wsaVar.l(z, false);
    }

    @Override
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        wsa wsaVar = (wsa) view;
        wsaVar.k(kicVar.w, (db7) kicVar.H, false);
        wsaVar.i(kicVar.e, false);
        wsaVar.l(kicVar.h, false);
    }

    @Override
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        if (this.b == null) {
            this.b = new it2(context, cybVar);
        }
        wsa wsaVar = new wsa(context, this.b, i);
        wsaVar.x0 = true;
        wsaVar.e0 = true;
        return wsaVar;
    }

    @Override
    public final boolean e(kic kicVar, kic kicVar2) {
        if (kicVar.r == kicVar2.r && kicVar.e == kicVar2.e && kicVar.C == kicVar2.C) {
            return true;
        }
        return false;
    }
}
