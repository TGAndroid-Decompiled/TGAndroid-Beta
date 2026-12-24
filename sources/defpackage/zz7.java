package defpackage;

import android.view.View;
public final class zz7 implements yn9, x78 {
    public final c18 a;

    public zz7(c18 c18Var) {
        this.a = c18Var;
    }

    @Override
    public final rqd A1(View view, rqd rqdVar) {
        b36 J0 = cn.J0(rqdVar, false);
        int i = J0.d;
        c18 c18Var = this.a;
        c18Var.K = i;
        c18Var.T = rqdVar.a.f(8).d;
        view.setPadding(J0.a, view.getPaddingTop(), J0.c, 0);
        c18Var.h2(false);
        view.post(new c08(c18Var, (byte) 2));
        return rqd.b;
    }

    @Override
    public final void e() {
        this.a.m2();
    }
}
