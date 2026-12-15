package defpackage;

import android.content.Context;
import android.view.View;
public final class wp7 extends fic {
    public static final int b = 0;

    static {
        fic.h(new fic());
    }

    @Override
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        xp7 xp7Var = (xp7) view;
        xp7Var.a(gicVar.d, gicVar.A, (dib) gicVar.H);
        xp7Var.b(gicVar.e, false);
        boolean z2 = gicVar.f;
        if (xp7Var.h != z2) {
            xp7Var.h = z2;
            xp7Var.G.a(z2);
            xp7Var.invalidate();
        }
        xp7Var.setOnCheckboxClick(gicVar.E);
    }

    @Override
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        return new xp7(context, yxbVar);
    }
}
