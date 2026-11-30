package defpackage;

import android.view.View;
public final class xsc implements et3 {
    public final byte a;
    public final dtc b;

    public xsc(dtc dtcVar, byte b) {
        this.a = b;
        this.b = dtcVar;
    }

    @Override
    public final void a(pta ptaVar, float f, float f2) {
        byte b = this.a;
        dtc dtcVar = this.b;
        switch (b) {
            case 0:
                dtcVar.C = f;
                dtcVar.a.invalidate();
                return;
            case 1:
                dtcVar.c0 = f;
                fl1 fl1Var = dtcVar.a;
                fl1Var.invalidate();
                if (fl1Var.getParent() instanceof View) {
                    ((View) fl1Var.getParent()).invalidate();
                    return;
                }
                return;
            default:
                dtcVar.a0 = f;
                fl1 fl1Var2 = dtcVar.a;
                fl1Var2.invalidate();
                if (fl1Var2.getParent() instanceof View) {
                    ((View) fl1Var2.getParent()).invalidate();
                    return;
                }
                return;
        }
    }
}
