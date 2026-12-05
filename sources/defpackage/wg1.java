package defpackage;

import android.view.View;
public final class wg1 extends u5f {
    public e97 a;
    public int b = 0;
    public boolean c = true;
    public int d = 0;
    public int e;
    public final xg1 f;

    public wg1(xg1 xg1Var) {
        this.f = xg1Var;
    }

    @Override
    public final void a() {
        e97 e97Var = this.a;
        xg1 xg1Var = this.f;
        if (e97Var != null) {
            int indexOf = xg1Var.q0.indexOf(e97Var) + xg1Var.F.f;
            if (indexOf >= 0) {
                xg1Var.y.h1(indexOf, this.e, false);
            }
        } else {
            xg1Var.y.h1(this.b, this.d, this.c);
        }
        this.a = null;
        xg1Var.W = true;
        xg1Var.i1();
        pl.e3(new ts0(this, (byte) 27));
    }

    @Override
    public final void c() {
        xg1 xg1Var = this.f;
        xg1Var.L0 = xg1Var.getNotificationCenter().p(xg1.S0, xg1Var.L0, true);
    }

    @Override
    public final void d(View view) {
        if (view instanceof ld2) {
            this.f.h.add((ld2) view);
        }
    }
}
