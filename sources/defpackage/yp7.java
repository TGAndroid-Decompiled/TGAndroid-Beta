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
    public final e9d p0(View view, e9d e9dVar) {
        fu5 I0 = ol.I0(e9dVar, false);
        int i = I0.d;
        xq7 xq7Var = this.a;
        xq7Var.H = i;
        xq7Var.Q = e9dVar.a.f(8).d;
        view.setPadding(I0.a, view.getPaddingTop(), I0.c, 0);
        xq7Var.s1(false);
        view.post(new aq7(xq7Var, (byte) 2));
        return e9d.b;
    }
}
