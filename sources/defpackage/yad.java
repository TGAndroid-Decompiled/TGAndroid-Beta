package defpackage;

import android.view.View;
public final class yad implements Runnable {
    public final byte a;
    public final cbd b;

    public yad(cbd cbdVar, byte b) {
        this.a = b;
        this.b = cbdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cbd cbdVar = this.b;
        switch (b) {
            case 0:
                qk2 qk2Var = cbdVar.a;
                if (qk2Var.getParent() instanceof View) {
                    ((View) qk2Var.getParent()).invalidate();
                    return;
                }
                return;
            default:
                cbdVar.v();
                return;
        }
    }
}
