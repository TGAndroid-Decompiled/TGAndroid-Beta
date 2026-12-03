package defpackage;

import org.telegram.ui.ActionBar.e;
public final class ze implements Runnable {
    public final byte a;
    public final qj b;
    public final qd c;
    public final e d;

    public ze(qj qjVar, qd qdVar, e eVar, byte b) {
        this.a = b;
        this.b = qjVar;
        this.c = qdVar;
        this.d = eVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e eVar = this.d;
        qd qdVar = this.c;
        qj qjVar = this.b;
        switch (b) {
            case 0:
                pl.e3(new ze(qjVar, qdVar, eVar, (byte) 1));
                return;
            default:
                rj.b0(qjVar, qdVar, eVar);
                return;
        }
    }
}
