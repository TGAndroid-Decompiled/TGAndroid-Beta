package defpackage;

import org.telegram.messenger.MediaController;
public final class x6b implements Runnable {
    public final byte a;
    public final g7b b;

    public x6b(g7b g7bVar, byte b) {
        this.a = b;
        this.b = g7bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        g7b g7bVar = this.b;
        switch (b) {
            case 0:
                frb frbVar = g7bVar.T;
                if (frbVar != null) {
                    g7bVar.T = null;
                    g7bVar.removeView(frbVar);
                    return;
                }
                return;
            default:
                e7b e7bVar = g7bVar.a0;
                if (e7bVar != null) {
                    if (e7bVar.r != null) {
                        MediaController.z().d(g7bVar.a0.r);
                        zc4.H(g7bVar.a).b(g7bVar.a0.b, false);
                        g7bVar.a0.getClass();
                    }
                    g7bVar.a0.a();
                    g7bVar.a0 = null;
                }
                g7bVar.e0.a();
                g7bVar.e0 = null;
                return;
        }
    }
}
