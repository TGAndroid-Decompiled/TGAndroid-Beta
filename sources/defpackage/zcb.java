package defpackage;

import org.telegram.messenger.MediaController;
public final class zcb implements Runnable {
    public final byte a;
    public final idb b;

    public zcb(idb idbVar, byte b) {
        this.a = b;
        this.b = idbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        idb idbVar = this.b;
        switch (b) {
            case 0:
                lxb lxbVar = idbVar.T;
                if (lxbVar != null) {
                    idbVar.T = null;
                    idbVar.removeView(lxbVar);
                    return;
                }
                return;
            default:
                gdb gdbVar = idbVar.a0;
                if (gdbVar != null) {
                    if (gdbVar.r != null) {
                        MediaController.y().c(idbVar.a0.r);
                        wf4.H(idbVar.a).b(idbVar.a0.b, false);
                        idbVar.a0.getClass();
                    }
                    idbVar.a0.a();
                    idbVar.a0 = null;
                }
                idbVar.e0.a();
                idbVar.e0 = null;
                return;
        }
    }
}
