package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
public final class w41 {
    public static volatile w41[] g = new w41[4];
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

    public w41(int i) {
        this.a = i;
    }

    public static w41 a(int i) {
        w41 w41Var;
        w41 w41Var2 = g[i];
        if (w41Var2 == null) {
            synchronized (h[i]) {
                w41Var = g[i];
                if (w41Var == null) {
                    w41[] w41VarArr = g;
                    w41 w41Var3 = new w41(i);
                    w41VarArr[i] = w41Var3;
                    w41Var = w41Var3;
                }
            }
            return w41Var;
        }
        return w41Var2;
    }

    public final void b() {
        this.f = false;
        c(null);
    }

    public final void c(pic picVar) {
        boolean z;
        if (picVar != null) {
            this.d.add(picVar);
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
            ConnectionsManager.getInstance(this.a).sendRequest(new TL_account.getConnectedBots(), new ff(this, (byte) 8));
        }
    }

    public final void d() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i < arrayList.size()) {
                if (arrayList.get(i) != null) {
                    ((pic) arrayList.get(i)).a(this.c);
                }
                i++;
            } else {
                arrayList.clear();
                ds7.f(this.a).k(ds7.b4, new Object[0]);
                return;
            }
        }
    }
}
