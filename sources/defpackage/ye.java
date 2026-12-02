package defpackage;

import org.telegram.ui.ActionBar.e;
public final class ye implements Runnable {
    public final byte a;
    public final pj b;
    public final pd c;
    public final e d;

    public ye(pj pjVar, pd pdVar, e eVar, byte b) {
        this.a = b;
        this.b = pjVar;
        this.c = pdVar;
        this.d = eVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e eVar = this.d;
        pd pdVar = this.c;
        pj pjVar = this.b;
        switch (b) {
            case 0:
                ol.d3(new ye(pjVar, pdVar, eVar, (byte) 1));
                return;
            default:
                qj.b0(pjVar, pdVar, eVar);
                return;
        }
    }
}
