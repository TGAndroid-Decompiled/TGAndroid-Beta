package defpackage;

import android.content.Context;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;
public final class yc4 extends jic {
    public static final int b = 0;

    static {
        jic.h(new jic());
    }

    @Override
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        bd4 bd4Var;
        fd4 fd4Var = (fd4) view;
        fd4Var.b0 = z;
        if (akcVar instanceof bd4) {
            bd4Var = (bd4) akcVar;
        } else {
            bd4Var = null;
        }
        fd4Var.setHost(bd4Var);
        if (fd4Var.J0 != 0.0f) {
            fd4Var.J0 = 0.0f;
            fd4Var.invalidate();
        }
        fd4Var.setScrimHidden(false);
        fd4Var.x((db7) kicVar.H, (ArrayList) kicVar.I);
        fd4Var.invalidate();
    }

    @Override
    public final boolean c(kic kicVar, kic kicVar2) {
        if (kicVar.H == kicVar2.H && Objects.equals(kicVar.I, kicVar2.I) && kicVar.j == kicVar2.j) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        return new fd4(i, cybVar, context);
    }

    @Override
    public final boolean e(kic kicVar, kic kicVar2) {
        if (kicVar.d == kicVar2.d && kicVar.C == kicVar2.C) {
            return true;
        }
        return false;
    }
}
