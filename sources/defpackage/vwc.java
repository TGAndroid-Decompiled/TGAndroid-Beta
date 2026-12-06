package defpackage;

import android.view.View;
public final class vwc implements Runnable {
    public final byte a;
    public final axc b;

    public vwc(axc axcVar, byte b) {
        this.a = b;
        this.b = axcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        axc axcVar = this.b;
        switch (b) {
            case 0:
                km1 km1Var = axcVar.a;
                if (km1Var.getParent() instanceof View) {
                    ((View) km1Var.getParent()).invalidate();
                    return;
                }
                return;
            default:
                axcVar.p();
                return;
        }
    }
}
