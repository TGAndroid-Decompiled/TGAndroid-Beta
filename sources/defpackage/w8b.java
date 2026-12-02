package defpackage;

import org.telegram.messenger.MediaController;
public final class w8b implements Runnable {
    public final byte a;
    public final f9b b;

    public w8b(f9b f9bVar, byte b) {
        this.a = b;
        this.b = f9bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        f9b f9bVar = this.b;
        switch (b) {
            case 0:
                ftb ftbVar = f9bVar.T;
                if (ftbVar != null) {
                    f9bVar.T = null;
                    f9bVar.removeView(ftbVar);
                    return;
                }
                return;
            default:
                d9b d9bVar = f9bVar.a0;
                if (d9bVar != null) {
                    if (d9bVar.r != null) {
                        MediaController.y().d(f9bVar.a0.r);
                        qe4.H(f9bVar.a).b(f9bVar.a0.b, false);
                        f9bVar.a0.getClass();
                    }
                    f9bVar.a0.a();
                    f9bVar.a0 = null;
                }
                f9bVar.e0.a();
                f9bVar.e0 = null;
                return;
        }
    }
}
