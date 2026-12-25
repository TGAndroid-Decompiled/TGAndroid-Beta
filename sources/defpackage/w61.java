package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_getConnectedBots;
public final class w61 {
    public static volatile w61[] g = new w61[4];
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

    public w61(int i) {
        this.a = i;
    }

    public static w61 a(int i) {
        w61 w61Var;
        w61 w61Var2 = g[i];
        if (w61Var2 == null) {
            synchronized (h[i]) {
                w61Var = g[i];
                if (w61Var == null) {
                    w61[] w61VarArr = g;
                    w61 w61Var3 = new w61(i);
                    w61VarArr[i] = w61Var3;
                    w61Var = w61Var3;
                }
            }
            return w61Var;
        }
        return w61Var2;
    }

    public final void b() {
        this.f = false;
        c(null);
    }

    public final void c(cxc cxcVar) {
        boolean z;
        if (cxcVar != null) {
            this.d.add(cxcVar);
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
            ConnectionsManager.getInstance(this.a).sendRequest(new TLMethod_account_getConnectedBots(), new ug(this, (byte) 8));
        }
    }

    public final void d() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i < arrayList.size()) {
                if (arrayList.get(i) != null) {
                    ((cxc) arrayList.get(i)).a(this.c);
                }
                i++;
            } else {
                arrayList.clear();
                v28.f(this.a).k(v28.h4, new Object[0]);
                return;
            }
        }
    }
}
