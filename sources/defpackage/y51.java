package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
public final class y51 {
    public static volatile y51[] g = new y51[4];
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

    public y51(int i) {
        this.a = i;
    }

    public static y51 a(int i) {
        y51 y51Var;
        y51 y51Var2 = g[i];
        if (y51Var2 == null) {
            synchronized (h[i]) {
                y51Var = g[i];
                if (y51Var == null) {
                    y51[] y51VarArr = g;
                    y51 y51Var3 = new y51(i);
                    y51VarArr[i] = y51Var3;
                    y51Var = y51Var3;
                }
            }
            return y51Var;
        }
        return y51Var2;
    }

    public final void b() {
        this.f = false;
        c(null);
    }

    public final void c(yvc yvcVar) {
        boolean z;
        if (yvcVar != null) {
            this.d.add(yvcVar);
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
            ConnectionsManager.getInstance(this.a).sendRequest(new TL_account.getConnectedBots(), new uf(this, (byte) 8));
        }
    }

    public final void d() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i < arrayList.size()) {
                if (arrayList.get(i) != null) {
                    ((yvc) arrayList.get(i)).a(this.c);
                }
                i++;
            } else {
                arrayList.clear();
                v18.f(this.a).k(v18.d4, new Object[0]);
                return;
            }
        }
    }
}
