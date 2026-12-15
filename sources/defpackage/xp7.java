package defpackage;

import android.content.Context;
import android.view.View;
public final class xp7 extends hic {
    public static final int b = 0;

    static {
        hic.h(new hic());
    }

    @Override
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        yp7 yp7Var = (yp7) view;
        yp7Var.a(iicVar.d, iicVar.A, (gib) iicVar.H);
        yp7Var.b(iicVar.e, false);
        boolean z2 = iicVar.f;
        if (yp7Var.h != z2) {
            yp7Var.h = z2;
            yp7Var.G.a(z2);
            yp7Var.invalidate();
        }
        yp7Var.setOnCheckboxClick(iicVar.E);
    }

    @Override
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        return new yp7(context, aybVar);
    }
}
