package defpackage;

import android.content.Context;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;
public final class xc4 extends fic {
    public static final int b = 0;

    static {
        fic.h(new fic());
    }

    @Override
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        ad4 ad4Var;
        ed4 ed4Var = (ed4) view;
        ed4Var.b0 = z;
        if (wjcVar instanceof ad4) {
            ad4Var = (ad4) wjcVar;
        } else {
            ad4Var = null;
        }
        ed4Var.setHost(ad4Var);
        if (ed4Var.J0 != 0.0f) {
            ed4Var.J0 = 0.0f;
            ed4Var.invalidate();
        }
        ed4Var.setScrimHidden(false);
        ed4Var.x((ab7) gicVar.H, (ArrayList) gicVar.I);
        ed4Var.invalidate();
    }

    @Override
    public final boolean c(gic gicVar, gic gicVar2) {
        if (gicVar.H == gicVar2.H && Objects.equals(gicVar.I, gicVar2.I) && gicVar.j == gicVar2.j) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        return new ed4(i, yxbVar, context);
    }

    @Override
    public final boolean e(gic gicVar, gic gicVar2) {
        if (gicVar.d == gicVar2.d && gicVar.C == gicVar2.C) {
            return true;
        }
        return false;
    }
}
