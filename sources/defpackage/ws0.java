package defpackage;

import org.telegram.ui.ActionBar.e;
public final class ws0 {
    public final zs0 a;

    public ws0(zs0 zs0Var) {
        this.a = zs0Var;
    }

    public final void a() {
        l45 l45Var;
        zs0 zs0Var = this.a;
        us0 us0Var = zs0Var.n;
        l45Var = ((e) zs0Var).glassEngine;
        l45Var.g();
        m7a m7aVar = zs0Var.c;
        if (m7aVar != null) {
            m7aVar.invalidate();
        }
        if (zs0Var.s == null) {
            bm.r(us0Var);
            bm.g3(us0Var, 300L);
        }
    }
}
