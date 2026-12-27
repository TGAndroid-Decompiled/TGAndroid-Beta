package defpackage;

import android.content.Context;
import android.view.View;
public final class zt0 extends kce {
    public static final int b = 0;

    static {
        kce.h(new kce());
    }

    @Override
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        au0 au0Var = (au0) view;
        d9e d9eVar = (d9e) lceVar.H;
        au0Var.a.setText(d9eVar.b);
        au0Var.b.setText(d9eVar.c);
        if (au0Var.c != z) {
            au0Var.invalidate();
        }
        au0Var.c = z;
        au0Var.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new au0(context);
    }
}
