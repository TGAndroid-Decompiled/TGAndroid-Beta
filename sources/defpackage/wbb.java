package defpackage;

import android.content.Context;
import android.view.View;
public final class wbb extends fgc {
    public static final int b = 0;

    static {
        fgc.h(new fgc());
    }

    @Override
    public final void a(ye9 ye9Var, View view, ggc ggcVar) {
        boolean z;
        xbb xbbVar = (xbb) view;
        boolean z2 = false;
        if (ggcVar != null && ggcVar.e) {
            z = true;
        } else {
            z = false;
        }
        xbbVar.b(z, true);
        if ((ye9Var instanceof whc) && ((whc) ye9Var).l3) {
            z2 = true;
        }
        xbbVar.c(z2);
    }

    @Override
    public final void b(android.view.View r4, defpackage.ggc r5, boolean r6, defpackage.rhc r7, defpackage.whc r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wbb.b(android.view.View, ggc, boolean, rhc, whc):void");
    }

    @Override
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        xbb xbbVar = new xbb(context, 1);
        if (ye9Var instanceof whc) {
            xbbVar.setOnReorderButtonTouchListener(new h8((whc) ye9Var, xbbVar, (byte) 7));
        }
        return xbbVar;
    }
}
