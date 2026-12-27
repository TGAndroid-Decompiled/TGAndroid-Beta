package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class xj4 implements Runnable {
    public final byte a;
    public final hk4 b;
    public final String c;

    public xj4(hk4 hk4Var, String str, byte b) {
        this.a = b;
        this.b = hk4Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                hk4 hk4Var = this.b;
                rj4 rj4Var = (rj4) hk4Var.w.remove(this.c);
                if (rj4Var != null && ((ArrayList) rj4Var.f1.d).remove(rj4Var)) {
                    Utilities.d.b(new hj4(rj4Var, (byte) 7));
                    return;
                }
                return;
            default:
                hk4 hk4Var2 = this.b;
                rj4 rj4Var2 = (rj4) hk4Var2.w.remove(this.c);
                if (rj4Var2 != null && ((ArrayList) rj4Var2.f1.d).remove(rj4Var2)) {
                    Utilities.d.b(new hj4(rj4Var2, (byte) 7));
                    return;
                }
                return;
        }
    }
}
