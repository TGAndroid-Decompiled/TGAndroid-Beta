package defpackage;

import org.telegram.ui.ActionBar.e;
public final class zr0 {
    public final cs0 a;

    public zr0(cs0 cs0Var) {
        this.a = cs0Var;
    }

    public final void a() {
        j15 j15Var;
        cs0 cs0Var = this.a;
        wr0 wr0Var = cs0Var.n;
        j15Var = ((e) cs0Var).glassEngine;
        j15Var.g();
        rt rtVar = cs0Var.c;
        if (rtVar != null) {
            rtVar.invalidate();
        }
        if (cs0Var.s == null) {
            gl.r(wr0Var);
            gl.e3(wr0Var, 300L);
        }
    }
}
