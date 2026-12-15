package defpackage;

import android.content.Context;
import android.view.View;
public final class whb extends hic {
    public static final int c = 0;
    public it2 b;

    static {
        hic.h(new hic());
    }

    @Override
    public final void a(eg9 eg9Var, View view, iic iicVar) {
        boolean z;
        usa usaVar = (usa) view;
        if (iicVar != null && iicVar.h) {
            z = true;
        } else {
            z = false;
        }
        usaVar.l(z, false);
    }

    @Override
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        usa usaVar = (usa) view;
        usaVar.k(iicVar.w, (bb7) iicVar.H, false);
        usaVar.i(iicVar.e, false);
        usaVar.l(iicVar.h, false);
    }

    @Override
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        if (this.b == null) {
            this.b = new it2(context, aybVar);
        }
        usa usaVar = new usa(context, this.b, i);
        usaVar.x0 = true;
        usaVar.e0 = true;
        return usaVar;
    }

    @Override
    public final boolean e(iic iicVar, iic iicVar2) {
        if (iicVar.r == iicVar2.r && iicVar.e == iicVar2.e && iicVar.C == iicVar2.C) {
            return true;
        }
        return false;
    }
}
