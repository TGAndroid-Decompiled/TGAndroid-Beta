package defpackage;

import org.telegram.utils.twidget.z;
public final class wbd implements Runnable {
    public final byte a;
    public final xbd b;

    public wbd(xbd xbdVar, byte b) {
        this.a = b;
        this.b = xbdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xbd xbdVar = this.b;
        switch (b) {
            case 0:
                z zVar = xbdVar.e;
                if (zVar != null) {
                    zVar.f(xbdVar.w);
                    return;
                }
                return;
            default:
                z zVar2 = xbdVar.e;
                if (zVar2 != null) {
                    zVar2.f(xbdVar.w);
                    return;
                }
                return;
        }
    }
}
