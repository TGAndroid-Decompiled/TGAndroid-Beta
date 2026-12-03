package defpackage;

import android.view.View;
public final class yp7 implements pb9, lw7 {
    public final xq7 a;

    public yp7(xq7 xq7Var) {
        this.a = xq7Var;
    }

    @Override
    public final void e() {
        this.a.x1();
    }

    @Override
    public final d9d p0(View view, d9d d9dVar) {
        gu5 I0 = pl.I0(d9dVar, false);
        int i = I0.d;
        xq7 xq7Var = this.a;
        xq7Var.H = i;
        xq7Var.Q = d9dVar.a.f(8).d;
        view.setPadding(I0.a, view.getPaddingTop(), I0.c, 0);
        xq7Var.s1(false);
        view.post(new aq7(xq7Var, (byte) 2));
        return d9d.b;
    }
}
