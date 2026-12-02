package defpackage;

import org.telegram.ui.p;
public final class x68 implements Runnable {
    public final byte a;
    public final p b;

    public x68(p pVar, byte b) {
        this.a = b;
        this.b = pVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        p pVar = this.b;
        switch (b) {
            case 0:
                pVar.f[0].requestFocus();
                ol.F3(pVar.f[0]);
                return;
            case 1:
                if (pVar.e0 != null) {
                    pVar.A0();
                    pVar.e0 = null;
                    return;
                }
                return;
            case 2:
                pVar.i0();
                return;
            default:
                pVar.getMessagesController().c4 = null;
                if (pVar.g1 == 3 && !pVar.isFinishing()) {
                    pVar.g1 = 4;
                    a88 a88Var = pVar.a1;
                    if (a88Var != null) {
                        a88Var.c(4);
                    }
                    pVar.finishFragment();
                    return;
                } else if (pVar.g1 == 1 && !pVar.isFinishing()) {
                    pVar.finishFragment();
                    return;
                } else {
                    return;
                }
        }
    }
}
