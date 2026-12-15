package defpackage;

import org.telegram.ui.ActionBar.e;
public final class ws0 {
    public final zs0 a;

    public ws0(zs0 zs0Var) {
        this.a = zs0Var;
    }

    public final void a() {
        o45 o45Var;
        zs0 zs0Var = this.a;
        us0 us0Var = zs0Var.n;
        o45Var = ((e) zs0Var).glassEngine;
        o45Var.g();
        p7a p7aVar = zs0Var.c;
        if (p7aVar != null) {
            p7aVar.invalidate();
        }
        if (zs0Var.s == null) {
            bm.r(us0Var);
            bm.g3(us0Var, 300L);
        }
    }
}
