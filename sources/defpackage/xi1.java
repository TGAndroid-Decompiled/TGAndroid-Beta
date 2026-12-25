package defpackage;

import android.view.View;
public final class xi1 extends tkf {
    public qh7 a;
    public int b = 0;
    public boolean c = true;
    public int d = 0;
    public int e;
    public final yi1 f;

    public xi1(yi1 yi1Var) {
        this.f = yi1Var;
    }

    @Override
    public final void a() {
        qh7 qh7Var = this.a;
        yi1 yi1Var = this.f;
        if (qh7Var != null) {
            int indexOf = yi1Var.t0.indexOf(qh7Var) + yi1Var.I.f;
            if (indexOf >= 0) {
                yi1Var.y.h1(indexOf, this.e, false);
            }
        } else {
            yi1Var.y.h1(this.b, this.d, this.c);
        }
        this.a = null;
        yi1Var.Z = true;
        yi1Var.q1();
        cn.g3(new pu0(this, (byte) 28));
    }

    @Override
    public final void c() {
        yi1 yi1Var = this.f;
        yi1Var.O0 = yi1Var.getNotificationCenter().p(yi1.V0, yi1Var.O0, true);
    }

    @Override
    public final void d(View view) {
        if (view instanceof dg2) {
            this.f.h.add((dg2) view);
        }
    }
}
