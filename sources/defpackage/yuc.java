package defpackage;

import android.view.View;
public final class yuc implements Runnable {
    public final byte a;
    public final cvc b;

    public yuc(cvc cvcVar, byte b) {
        this.a = b;
        this.b = cvcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cvc cvcVar = this.b;
        switch (b) {
            case 0:
                em1 em1Var = cvcVar.a;
                if (em1Var.getParent() instanceof View) {
                    ((View) em1Var.getParent()).invalidate();
                    return;
                }
                return;
            default:
                cvcVar.p();
                return;
        }
    }
}
