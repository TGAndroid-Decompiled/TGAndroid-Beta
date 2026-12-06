package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class z57 implements Runnable {
    public final String a;
    public final String b;
    public final qh7 c;
    public final gk7 d;
    public final g67 e;

    public z57(g67 g67Var, String str, String str2, qh7 qh7Var, gk7 gk7Var) {
        this.e = g67Var;
        this.a = str;
        this.b = str2;
        this.c = qh7Var;
        this.d = gk7Var;
    }

    @Override
    public final void run() {
        g67 g67Var = this.e;
        if (g67Var.z0 == this) {
            g67Var.z0 = null;
            TLRPC.User user = g67Var.x0;
            if (user == null && !g67Var.w0) {
                String str = this.b;
                g67Var.r0 = str;
                qh7 qh7Var = this.c;
                TLObject c2 = qh7Var.c2(str);
                if (c2 instanceof TLRPC.User) {
                    g67Var.R((TLRPC.User) c2);
                    return;
                }
                TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                tL_contacts_resolveUsername.username = g67Var.r0;
                g67Var.u0 = ConnectionsManager.getInstance(g67Var.f).sendRequest(tL_contacts_resolveUsername, new ev0((Object) this, str, (Object) qh7Var, (Object) this.d, (byte) 9));
            } else if (g67Var.w0) {
            } else {
                g67Var.T(true, user, this.a, "");
            }
        }
    }
}
