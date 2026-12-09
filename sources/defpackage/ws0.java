package defpackage;

import org.telegram.ui.ActionBar.e;
public final class ws0 {
    public final zs0 a;

    public ws0(zs0 zs0Var) {
        this.a = zs0Var;
    }

    public final void a() {
        y35 y35Var;
        zs0 zs0Var = this.a;
        ts0 ts0Var = zs0Var.n;
        y35Var = ((e) zs0Var).glassEngine;
        y35Var.g();
        pu puVar = zs0Var.c;
        if (puVar != null) {
            puVar.invalidate();
        }
        if (zs0Var.s == null) {
            bm.r(ts0Var);
            bm.g3(ts0Var, 300L);
        }
    }
}
