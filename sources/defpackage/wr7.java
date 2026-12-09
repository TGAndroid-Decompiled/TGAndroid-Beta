package defpackage;

import android.view.View;
public final class wr7 implements ke9, gz7 {
    public final zs7 a;

    public wr7(zs7 zs7Var) {
        this.a = zs7Var;
    }

    @Override
    public final void e() {
        this.a.e2();
    }

    @Override
    public final sbd f0(View view, sbd sbdVar) {
        yv5 I0 = bm.I0(sbdVar, false);
        int i = I0.d;
        zs7 zs7Var = this.a;
        zs7Var.H = i;
        zs7Var.Q = sbdVar.a.f(8).d;
        view.setPadding(I0.a, view.getPaddingTop(), I0.c, 0);
        zs7Var.Z1(false);
        view.post(new zr7(zs7Var, (byte) 2));
        return sbd.b;
    }
}
