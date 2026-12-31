package defpackage;

import java.util.HashSet;
import java.util.Iterator;
public final class zui {
    public final oe1 a;

    public zui(oe1 oe1Var) {
        this.a = oe1Var;
    }

    public final void a() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((zui) it.next()).a();
        }
    }

    public final void b(int i) {
        oe1 oe1Var = this.a;
        oe1.g(oe1Var, i);
        oe1Var.d(i);
        Iterator it = new HashSet(oe1Var.d).iterator();
        while (it.hasNext()) {
            ((zui) it.next()).b(i);
        }
    }

    public final void c() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((zui) it.next()).c();
        }
    }

    public final void d() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((zui) it.next()).d();
        }
    }

    public final void e() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((zui) it.next()).e();
        }
    }

    public final void f() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((zui) it.next()).f();
        }
    }
}
