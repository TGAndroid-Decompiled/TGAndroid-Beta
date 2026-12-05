package defpackage;

import org.telegram.utils.twidget.z;
public final class y8d implements Runnable {
    public final byte a;
    public final z8d b;

    public y8d(z8d z8dVar, byte b) {
        this.a = b;
        this.b = z8dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        z8d z8dVar = this.b;
        switch (b) {
            case 0:
                z zVar = z8dVar.e;
                if (zVar != null) {
                    zVar.f(z8dVar.w);
                    return;
                }
                return;
            default:
                z zVar2 = z8dVar.e;
                if (zVar2 != null) {
                    zVar2.f(z8dVar.w);
                    return;
                }
                return;
        }
    }
}
