package defpackage;

import org.telegram.messenger.ImageReceiver;
public final class wa8 implements Runnable {
    public final byte a;
    public final hib b;

    public wa8(hib hibVar, byte b) {
        this.a = b;
        this.b = hibVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hib hibVar = this.b;
        switch (b) {
            case 0:
                hibVar.U();
                return;
            case 1:
                hibVar.d0 = true;
                hibVar.k(true);
                return;
            case 2:
                if (hibVar.G != null) {
                    whb whbVar = hibVar.w;
                    if (whbVar != null) {
                        nm5.c = true;
                        whbVar.setLayerType(2, null);
                    }
                    hibVar.G.addListener(new qhb(hibVar, (byte) 0));
                    hibVar.G.setDuration(320L);
                    hibVar.G.setInterpolator(j63.h);
                    hibVar.G.start();
                    return;
                }
                return;
            case 3:
                hibVar.w0 = null;
                hibVar.U();
                return;
            case 4:
                hibVar.P(true);
                return;
            case 5:
                hibVar.W();
                eib eibVar = hibVar.t0;
                ImageReceiver imageReceiver = eibVar.b;
                if (imageReceiver != null) {
                    imageReceiver.v0(false, true);
                }
                ImageReceiver imageReceiver2 = eibVar.c;
                if (imageReceiver2 != null) {
                    imageReceiver2.v0(false, true);
                    return;
                }
                return;
            default:
                hibVar.h();
                return;
        }
    }
}
