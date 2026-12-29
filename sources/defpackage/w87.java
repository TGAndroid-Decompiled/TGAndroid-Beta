package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class w87 implements Runnable {
    public final String a;
    public final String b;
    public final mk7 c;
    public final cn7 d;
    public final d97 e;

    public w87(d97 d97Var, String str, String str2, mk7 mk7Var, cn7 cn7Var) {
        this.e = d97Var;
        this.a = str;
        this.b = str2;
        this.c = mk7Var;
        this.d = cn7Var;
    }

    @Override
    public final void run() {
        d97 d97Var = this.e;
        if (d97Var.C0 == this) {
            d97Var.C0 = null;
            k2d k2dVar = d97Var.A0;
            if (k2dVar == null && !d97Var.z0) {
                String str = this.b;
                d97Var.u0 = str;
                mk7 mk7Var = this.c;
                TLObject g2 = mk7Var.g2(str);
                if (g2 instanceof k2d) {
                    d97Var.R((k2d) g2);
                    return;
                }
                ?? tLMethod = new TLMethod();
                tLMethod.username = d97Var.u0;
                d97Var.x0 = ConnectionsManager.getInstance(d97Var.f).sendRequest(tLMethod, new rv0((Object) this, str, (Object) mk7Var, (Object) this.d, (byte) 9));
            } else if (d97Var.z0) {
            } else {
                d97Var.T(true, k2dVar, this.a, "");
            }
        }
    }
}
