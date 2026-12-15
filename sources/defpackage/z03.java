package defpackage;

import java.util.Timer;
import java.util.TimerTask;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
public final class z03 extends TimerTask {
    public final byte a;
    public final Object b;
    public final Object c;

    public z03(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                try {
                    ((Timer) ((z42) this.c).h).cancel();
                    ((z42) this.c).h = null;
                } catch (Exception e) {
                    cg4.g(e, true);
                }
                Utilities.g.b(new ty2((z42) this.c, (String) this.b, (byte) 1));
                return;
            case 1:
                sy5 sy5Var = (sy5) this.c;
                try {
                    sy5Var.f.cancel();
                    sy5Var.f = null;
                } catch (Exception e2) {
                    cg4.g(e2, true);
                }
                bm.f3(new ry5(this, (String) this.b, (byte) 0));
                return;
            case 2:
                synchronized (((MediaController) this.c).r1) {
                    bm.f3(new qo6(this, (db7) this.b, (byte) 7));
                }
                return;
            default:
                l4a l4aVar = (l4a) this.c;
                try {
                    l4aVar.n.cancel();
                    l4aVar.n = null;
                } catch (Exception e3) {
                    cg4.g(e3, true);
                }
                l4aVar.getClass();
                bm.f3(new wy9(l4aVar, (String) this.b, (byte) 6));
                return;
        }
    }
}
