package defpackage;

import android.content.Context;
import android.view.View;
public final class ymb extends kce {
    public static final int b = 0;

    static {
        kce.h(new kce());
    }

    @Override
    public final void a(oo9 oo9Var, View view, lce lceVar) {
        boolean z;
        zmb zmbVar = (zmb) view;
        boolean z2 = false;
        if (lceVar != null && lceVar.e) {
            z = true;
        } else {
            z = false;
        }
        zmbVar.b(z, true);
        if ((oo9Var instanceof cee) && ((cee) oo9Var).n3) {
            z2 = true;
        }
        zmbVar.c(z2);
    }

    @Override
    public final void b(android.view.View r4, defpackage.lce r5, boolean r6, defpackage.wde r7, defpackage.cee r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ymb.b(android.view.View, lce, boolean, wde, cee):void");
    }

    @Override
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        zmb zmbVar = new zmb(context, 1);
        if (oo9Var instanceof cee) {
            zmbVar.setOnReorderButtonTouchListener(new h8((cee) oo9Var, zmbVar, (byte) 7));
        }
        return zmbVar;
    }
}
