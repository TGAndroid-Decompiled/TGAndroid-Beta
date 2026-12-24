package defpackage;

import java.util.Timer;
import java.util.TimerTask;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
public final class w03 extends TimerTask {
    public final byte a;
    public final Object b;
    public final Object c;

    public w03(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                try {
                    ((Timer) ((t42) this.c).h).cancel();
                    ((t42) this.c).h = null;
                } catch (Exception e) {
                    zf4.g(e, true);
                }
                Utilities.g.b(new qy2((t42) this.c, (String) this.b, (byte) 1));
                return;
            case 1:
                dz5 dz5Var = (dz5) this.c;
                try {
                    dz5Var.f.cancel();
                    dz5Var.f = null;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                }
                bm.g3(new cz5(this, (String) this.b, (byte) 0));
                return;
            case 2:
                synchronized (((MediaController) this.c).r1) {
                    bm.g3(new xo6(this, (fc7) this.b, (byte) 9));
                }
                return;
            default:
                f6a f6aVar = (f6a) this.c;
                try {
                    f6aVar.n.cancel();
                    f6aVar.n = null;
                } catch (Exception e3) {
                    zf4.g(e3, true);
                }
                f6aVar.getClass();
                bm.g3(new ay9(f6aVar, (String) this.b, (byte) 11));
                return;
        }
    }
}
