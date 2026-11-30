package defpackage;

import android.view.View;
public final class zsc implements Runnable {
    public final byte a;
    public final dtc b;

    public zsc(dtc dtcVar, byte b) {
        this.a = b;
        this.b = dtcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dtc dtcVar = this.b;
        switch (b) {
            case 0:
                fl1 fl1Var = dtcVar.a;
                if (fl1Var.getParent() instanceof View) {
                    ((View) fl1Var.getParent()).invalidate();
                    return;
                }
                return;
            default:
                dtcVar.p();
                return;
        }
    }
}
