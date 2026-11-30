package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
public final class z31 {
    public static volatile z31[] g = new z31[4];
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

    public z31(int i) {
        this.a = i;
    }

    public static z31 a(int i) {
        z31 z31Var;
        z31 z31Var2 = g[i];
        if (z31Var2 == null) {
            synchronized (h[i]) {
                z31Var = g[i];
                if (z31Var == null) {
                    z31[] z31VarArr = g;
                    z31 z31Var3 = new z31(i);
                    z31VarArr[i] = z31Var3;
                    z31Var = z31Var3;
                }
            }
            return z31Var;
        }
        return z31Var2;
    }

    public final void b() {
        this.f = false;
        c(null);
    }

    public final void c(gfc gfcVar) {
        boolean z;
        if (gfcVar != null) {
            this.d.add(gfcVar);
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
            ConnectionsManager.getInstance(this.a).sendRequest(new TL_account.getConnectedBots(), new xe(this, (byte) 8));
        }
    }

    public final void d() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i < arrayList.size()) {
                if (arrayList.get(i) != null) {
                    ((gfc) arrayList.get(i)).a(this.c);
                }
                i++;
            } else {
                arrayList.clear();
                ep7.f(this.a).k(ep7.c4, new Object[0]);
                return;
            }
        }
    }
}
