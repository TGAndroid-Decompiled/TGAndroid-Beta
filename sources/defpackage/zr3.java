package defpackage;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
public final class zr3 {
    public final int a;
    public final a27 b;
    public final CopyOnWriteArrayList c;

    public zr3(CopyOnWriteArrayList copyOnWriteArrayList, int i, a27 a27Var) {
        this.c = copyOnWriteArrayList;
        this.a = i;
        this.b = a27Var;
    }

    public final void a(ak2 ak2Var) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            yr3 yr3Var = (yr3) it.next();
            egc.X(yr3Var.a, new nv2(this, yr3Var.b, ak2Var, (byte) 16));
        }
    }

    public final void b() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            yr3 yr3Var = (yr3) it.next();
            egc.X(yr3Var.a, new xr3(this, yr3Var.b, (byte) 1));
        }
    }

    public final void c(int i) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            yr3 yr3Var = (yr3) it.next();
            egc.X(yr3Var.a, new uc4(this, yr3Var.b, i, (byte) 2));
        }
    }

    public final void d(Exception exc) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            yr3 yr3Var = (yr3) it.next();
            egc.X(yr3Var.a, new nv2(this, yr3Var.b, exc, (byte) 15));
        }
    }

    public final void e() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            yr3 yr3Var = (yr3) it.next();
            egc.X(yr3Var.a, new xr3(this, yr3Var.b, (byte) 0));
        }
    }
}
