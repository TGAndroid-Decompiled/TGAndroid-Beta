package defpackage;

import android.view.View;
public final class zi5 implements kv4, re, t18 {
    public final byte a;
    public final lj5 b;

    public zi5(lj5 lj5Var, byte b) {
        this.a = b;
        this.b = lj5Var;
    }

    @Override
    public final void a(int i) {
        lj5 lj5Var = this.b;
        lj5Var.b.a(Math.min(i, lj5Var.g0));
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        lj5 lj5Var = this.b;
        switch (b) {
            case 1:
                lj5Var.A0();
                return;
            default:
                lj5Var.finishFragment();
                return;
        }
    }

    @Override
    public final b4g w1(View view, b4g b4gVar) {
        int i = nm.J0(b4gVar, false).d;
        lj5 lj5Var = this.b;
        lj5Var.q0 = i;
        v91 v91Var = lj5Var.J;
        if (v91Var != null) {
            v91Var.setPadding(0, 0, 0, i);
        }
        lj5Var.t0();
        lj5Var.r0();
        return b4g.b;
    }
}
