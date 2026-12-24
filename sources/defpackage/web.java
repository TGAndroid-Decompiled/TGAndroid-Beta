package defpackage;

import org.telegram.messenger.MediaController;
public final class web implements Runnable {
    public final byte a;
    public final gfb b;

    public web(gfb gfbVar, byte b) {
        this.a = b;
        this.b = gfbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gfb gfbVar = this.b;
        switch (b) {
            case 0:
                wzb wzbVar = gfbVar.T;
                if (wzbVar != null) {
                    gfbVar.T = null;
                    gfbVar.removeView(wzbVar);
                    return;
                }
                return;
            default:
                efb efbVar = gfbVar.a0;
                if (efbVar != null) {
                    if (efbVar.r != null) {
                        MediaController.y().c(gfbVar.a0.r);
                        uf4.I(gfbVar.a).b(gfbVar.a0.b, false);
                        gfbVar.a0.getClass();
                    }
                    gfbVar.a0.a();
                    gfbVar.a0 = null;
                }
                gfbVar.e0.a();
                gfbVar.e0 = null;
                return;
        }
    }
}
