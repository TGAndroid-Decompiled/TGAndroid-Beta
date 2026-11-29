package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
public final class y41 {
    public static volatile y41[] g = new y41[4];
    public static final Object[] h = new Object[4];
    public final int a;
    public long b;
    public TL_account.connectedBots c;
    public final ArrayList d = new ArrayList();
    public boolean e;
    public boolean f;

    static {
        for (int i = 0; i < 4; i++) {
            h[i] = new Object();
        }
    }

    public y41(int i) {
        this.a = i;
    }

    public static y41 a(int i) {
        y41 y41Var;
        y41 y41Var2 = g[i];
        if (y41Var2 == null) {
            synchronized (h[i]) {
                y41Var = g[i];
                if (y41Var == null) {
                    y41[] y41VarArr = g;
                    y41 y41Var3 = new y41(i);
                    y41VarArr[i] = y41Var3;
                    y41Var = y41Var3;
                }
            }
            return y41Var;
        }
        return y41Var2;
    }

    public final void b() {
        this.f = false;
        c(null);
    }

    public final void c(rfc rfcVar) {
        boolean z;
        if (rfcVar != null) {
            this.d.add(rfcVar);
        }
        if (!this.e) {
            if (System.currentTimeMillis() - this.b <= 60000 && (z = this.f)) {
                if (z) {
                    d();
                    return;
                }
                return;
            }
            this.e = true;
            ConnectionsManager.getInstance(this.a).sendRequest(new TL_account.getConnectedBots(), new zf(this, (byte) 8));
        }
    }

    public final void d() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i < arrayList.size()) {
                if (arrayList.get(i) != null) {
                    ((rfc) arrayList.get(i)).a(this.c);
                }
                i++;
            } else {
                arrayList.clear();
                op7.f(this.a).k(op7.c4, new Object[0]);
                return;
            }
        }
    }
}
