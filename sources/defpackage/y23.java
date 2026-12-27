package defpackage;

import java.util.Timer;
import java.util.TimerTask;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
public final class y23 extends TimerTask {
    public final byte a;
    public final Object b;
    public final Object c;

    public y23(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                try {
                    ((Timer) ((r62) this.c).h).cancel();
                    ((r62) this.c).h = null;
                } catch (Exception e) {
                    mk4.g(e, true);
                }
                Utilities.g.b(new sz2((r62) this.c, (String) this.b, (byte) 3));
                return;
            case 1:
                v46 v46Var = (v46) this.c;
                try {
                    v46Var.f.cancel();
                    v46Var.f = null;
                } catch (Exception e2) {
                    mk4.g(e2, true);
                }
                an.h3(new u46(this, (String) this.b, (byte) 0));
                return;
            case 2:
                synchronized (((MediaController) this.c).u1) {
                    an.h3(new dt6(this, (vh7) this.b, (byte) 18));
                }
                return;
            default:
                hda hdaVar = (hda) this.c;
                try {
                    hdaVar.n.cancel();
                    hdaVar.n = null;
                } catch (Exception e3) {
                    mk4.g(e3, true);
                }
                hdaVar.getClass();
                an.h3(new wy9(hdaVar, (String) this.b, (byte) 21));
                return;
        }
    }
}
