package defpackage;

import org.telegram.messenger.MediaController;
public final class wcb implements Runnable {
    public final byte a;
    public final fdb b;

    public wcb(fdb fdbVar, byte b) {
        this.a = b;
        this.b = fdbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fdb fdbVar = this.b;
        switch (b) {
            case 0:
                exb exbVar = fdbVar.T;
                if (exbVar != null) {
                    fdbVar.T = null;
                    fdbVar.removeView(exbVar);
                    return;
                }
                return;
            default:
                ddb ddbVar = fdbVar.a0;
                if (ddbVar != null) {
                    if (ddbVar.r != null) {
                        MediaController.y().c(fdbVar.a0.r);
                        uf4.H(fdbVar.a).b(fdbVar.a0.b, false);
                        fdbVar.a0.getClass();
                    }
                    fdbVar.a0.a();
                    fdbVar.a0 = null;
                }
                fdbVar.e0.a();
                fdbVar.e0 = null;
                return;
        }
    }
}
