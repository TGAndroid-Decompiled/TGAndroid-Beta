package defpackage;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
public final class xt3 {
    public final int a;
    public final n57 b;
    public final CopyOnWriteArrayList c;

    public xt3(CopyOnWriteArrayList copyOnWriteArrayList, int i, n57 n57Var) {
        this.c = copyOnWriteArrayList;
        this.a = i;
        this.b = n57Var;
    }

    public final void a(pl2 pl2Var) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            wt3 wt3Var = (wt3) it.next();
            wkc.X(wt3Var.a, new nx2(this, wt3Var.b, pl2Var, (byte) 15));
        }
    }

    public final void b() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            wt3 wt3Var = (wt3) it.next();
            wkc.X(wt3Var.a, new vt3(this, wt3Var.b, (byte) 1));
        }
    }

    public final void c(int i) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            wt3 wt3Var = (wt3) it.next();
            wkc.X(wt3Var.a, new cf4(this, wt3Var.b, i, (byte) 2));
        }
    }

    public final void d(Exception exc) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            wt3 wt3Var = (wt3) it.next();
            wkc.X(wt3Var.a, new nx2(this, wt3Var.b, exc, (byte) 14));
        }
    }

    public final void e() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            wt3 wt3Var = (wt3) it.next();
            wkc.X(wt3Var.a, new vt3(this, wt3Var.b, (byte) 0));
        }
    }
}
