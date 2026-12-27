package defpackage;

import android.content.Context;
import android.view.View;
public final class zp2 extends kce {
    public static final int b = 0;

    static {
        kce.h(new kce());
    }

    @Override
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        view.requestLayout();
    }

    @Override
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        aq2 aq2Var = new aq2(context, krdVar, (byte) 0);
        aq2Var.setIsSingleCell(true);
        aq2Var.setViewType(35);
        return aq2Var;
    }

    @Override
    public final boolean e(lce lceVar, lce lceVar2) {
        if (lceVar.d == lceVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
