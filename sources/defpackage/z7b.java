package defpackage;

import org.telegram.messenger.MediaController;
public final class z7b implements Runnable {
    public final byte a;
    public final i8b b;

    public z7b(i8b i8bVar, byte b) {
        this.a = b;
        this.b = i8bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        i8b i8bVar = this.b;
        switch (b) {
            case 0:
                hsb hsbVar = i8bVar.T;
                if (hsbVar != null) {
                    i8bVar.T = null;
                    i8bVar.removeView(hsbVar);
                    return;
                }
                return;
            default:
                g8b g8bVar = i8bVar.a0;
                if (g8bVar != null) {
                    if (g8bVar.r != null) {
                        MediaController.z().d(i8bVar.a0.r);
                        ud4.H(i8bVar.a).b(i8bVar.a0.b, false);
                        i8bVar.a0.getClass();
                    }
                    i8bVar.a0.a();
                    i8bVar.a0 = null;
                }
                i8bVar.e0.a();
                i8bVar.e0 = null;
                return;
        }
    }
}
