package defpackage;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
public final class wr3 {
    public final int a;
    public final z07 b;
    public final CopyOnWriteArrayList c;

    public wr3(CopyOnWriteArrayList copyOnWriteArrayList, int i, z07 z07Var) {
        this.c = copyOnWriteArrayList;
        this.a = i;
        this.b = z07Var;
    }

    public final void a(zj2 zj2Var) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            vr3 vr3Var = (vr3) it.next();
            xec.X(vr3Var.a, new lv2(this, vr3Var.b, zj2Var, (byte) 16));
        }
    }

    public final void b() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            vr3 vr3Var = (vr3) it.next();
            xec.X(vr3Var.a, new ur3(this, vr3Var.b, (byte) 1));
        }
    }

    public final void c(int i) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            vr3 vr3Var = (vr3) it.next();
            xec.X(vr3Var.a, new oc4(this, vr3Var.b, i, (byte) 2));
        }
    }

    public final void d(Exception exc) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            vr3 vr3Var = (vr3) it.next();
            xec.X(vr3Var.a, new lv2(this, vr3Var.b, exc, (byte) 15));
        }
    }

    public final void e() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            vr3 vr3Var = (vr3) it.next();
            xec.X(vr3Var.a, new ur3(this, vr3Var.b, (byte) 0));
        }
    }
}
