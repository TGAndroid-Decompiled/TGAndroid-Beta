package defpackage;

import org.telegram.messenger.MediaController;
public final class y5b implements Runnable {
    public final byte a;
    public final h6b b;

    public y5b(h6b h6bVar, byte b) {
        this.a = b;
        this.b = h6bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        h6b h6bVar = this.b;
        switch (b) {
            case 0:
                iqb iqbVar = h6bVar.T;
                if (iqbVar != null) {
                    h6bVar.T = null;
                    h6bVar.removeView(iqbVar);
                    return;
                }
                return;
            default:
                f6b f6bVar = h6bVar.a0;
                if (f6bVar != null) {
                    if (f6bVar.r != null) {
                        MediaController.z().d(h6bVar.a0.r);
                        ad4.G(h6bVar.a).b(h6bVar.a0.b, false);
                        h6bVar.a0.getClass();
                    }
                    h6bVar.a0.a();
                    h6bVar.a0 = null;
                }
                h6bVar.e0.a();
                h6bVar.e0 = null;
                return;
        }
    }
}
