package defpackage;

import android.view.View;
public final class xi5 implements jv4, re, c08 {
    public final byte a;
    public final jj5 b;

    public xi5(jj5 jj5Var, byte b) {
        this.a = b;
        this.b = jj5Var;
    }

    @Override
    public final void a(int i) {
        jj5 jj5Var = this.b;
        jj5Var.b.a(Math.min(i, jj5Var.g0));
    }

    @Override
    public final g0g q1(View view, g0g g0gVar) {
        int i = nm.J0(g0gVar, false).d;
        jj5 jj5Var = this.b;
        jj5Var.q0 = i;
        u91 u91Var = jj5Var.J;
        if (u91Var != null) {
            u91Var.setPadding(0, 0, 0, i);
        }
        jj5Var.t0();
        jj5Var.r0();
        return g0g.b;
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        jj5 jj5Var = this.b;
        switch (b) {
            case 1:
                jj5Var.A0();
                return;
            default:
                jj5Var.finishFragment();
                return;
        }
    }
}
