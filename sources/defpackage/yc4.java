package defpackage;

import android.content.Context;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;
public final class yc4 extends hic {
    public static final int b = 0;

    static {
        hic.h(new hic());
    }

    @Override
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        bd4 bd4Var;
        fd4 fd4Var = (fd4) view;
        fd4Var.b0 = z;
        if (yjcVar instanceof bd4) {
            bd4Var = (bd4) yjcVar;
        } else {
            bd4Var = null;
        }
        fd4Var.setHost(bd4Var);
        if (fd4Var.J0 != 0.0f) {
            fd4Var.J0 = 0.0f;
            fd4Var.invalidate();
        }
        fd4Var.setScrimHidden(false);
        fd4Var.x((bb7) iicVar.H, (ArrayList) iicVar.I);
        fd4Var.invalidate();
    }

    @Override
    public final boolean c(iic iicVar, iic iicVar2) {
        if (iicVar.H == iicVar2.H && Objects.equals(iicVar.I, iicVar2.I) && iicVar.j == iicVar2.j) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        return new fd4(i, aybVar, context);
    }

    @Override
    public final boolean e(iic iicVar, iic iicVar2) {
        if (iicVar.d == iicVar2.d && iicVar.C == iicVar2.C) {
            return true;
        }
        return false;
    }
}
