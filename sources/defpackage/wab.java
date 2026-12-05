package defpackage;

import android.content.Context;
import android.view.View;
public final class wab extends qfc {
    public static final int b = 0;

    static {
        qfc.h(new qfc());
    }

    @Override
    public final void a(td9 td9Var, View view, rfc rfcVar) {
        boolean z;
        xab xabVar = (xab) view;
        boolean z2 = false;
        if (rfcVar != null && rfcVar.e) {
            z = true;
        } else {
            z = false;
        }
        xabVar.b(z, true);
        if ((td9Var instanceof fhc) && ((fhc) td9Var).k3) {
            z2 = true;
        }
        xabVar.c(z2);
    }

    @Override
    public final void b(android.view.View r4, defpackage.rfc r5, boolean r6, defpackage.ahc r7, defpackage.fhc r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wab.b(android.view.View, rfc, boolean, ahc, fhc):void");
    }

    @Override
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        xab xabVar = new xab(context, 1);
        if (td9Var instanceof fhc) {
            xabVar.setOnReorderButtonTouchListener(new g8((fhc) td9Var, xabVar, (byte) 7));
        }
        return xabVar;
    }
}
