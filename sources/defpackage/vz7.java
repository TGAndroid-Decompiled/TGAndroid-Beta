package defpackage;

import android.view.View;
public final class vz7 implements sn9, s78 {
    public final y08 a;

    public vz7(y08 y08Var) {
        this.a = y08Var;
    }

    @Override
    public final w9f D1(View view, w9f w9fVar) {
        t26 J0 = an.J0(w9fVar, false);
        int i = J0.d;
        y08 y08Var = this.a;
        y08Var.K = i;
        y08Var.T = w9fVar.a.f(8).d;
        view.setPadding(J0.a, view.getPaddingTop(), J0.c, 0);
        y08Var.h2(false);
        view.post(new yz7(y08Var, (byte) 2));
        return w9f.b;
    }

    @Override
    public final void f() {
        this.a.m2();
    }
}
