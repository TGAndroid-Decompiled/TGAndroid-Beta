package defpackage;

import android.content.Context;
import android.view.View;
public final class vw7 extends xrc {
    public static final int b = 0;

    static {
        xrc.h(new xrc());
    }

    @Override
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        ww7 ww7Var = (ww7) view;
        ww7Var.a(yrcVar.d, yrcVar.A, (crb) yrcVar.H);
        ww7Var.b(yrcVar.e, false);
        boolean z2 = yrcVar.f;
        if (ww7Var.h != z2) {
            ww7Var.h = z2;
            ww7Var.J.a(z2);
            ww7Var.invalidate();
        }
        ww7Var.setOnCheckboxClick(yrcVar.E);
    }

    @Override
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new ww7(context, z6cVar);
    }
}
