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
                    zf4.g(e, true);
                }
                Utilities.g.b(new ty2((z42) this.c, (String) this.b, (byte) 1));
                return;
            case 1:
                ny5 ny5Var = (ny5) this.c;
                try {
                    ny5Var.f.cancel();
                    ny5Var.f = null;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                }
                bm.f3(new my5(this, (String) this.b, (byte) 0));
                return;
            case 2:
                synchronized (((MediaController) this.c).r1) {
                    bm.f3(new lo6(this, (xa7) this.b, (byte) 7));
                }
                return;
            default:
                f4a f4aVar = (f4a) this.c;
                try {
                    f4aVar.n.cancel();
                    f4aVar.n = null;
                } catch (Exception e3) {
                    zf4.g(e3, true);
                }
                f4aVar.getClass();
                bm.f3(new ty9(f4aVar, (String) this.b, (byte) 5));
                return;
        }
    }
}
