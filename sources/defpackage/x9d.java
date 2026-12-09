package defpackage;

import org.telegram.utils.twidget.z;
public final class x9d implements Runnable {
    public final byte a;
    public final y9d b;

    public x9d(y9d y9dVar, byte b) {
        this.a = b;
        this.b = y9dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        y9d y9dVar = this.b;
        switch (b) {
            case 0:
                z zVar = y9dVar.e;
                if (zVar != null) {
                    zVar.f(y9dVar.w);
                    return;
                }
                return;
            default:
                z zVar2 = y9dVar.e;
                if (zVar2 != null) {
                    zVar2.f(y9dVar.w);
                    return;
                }
                return;
        }
    }
}
