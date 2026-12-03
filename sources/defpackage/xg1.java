package defpackage;

import android.view.View;
public final class xg1 extends x3f {
    public u87 a;
    public int b = 0;
    public boolean c = true;
    public int d = 0;
    public int e;
    public final yg1 f;

    public xg1(yg1 yg1Var) {
        this.f = yg1Var;
    }

    @Override
    public final void a() {
        u87 u87Var = this.a;
        yg1 yg1Var = this.f;
        if (u87Var != null) {
            int indexOf = yg1Var.q0.indexOf(u87Var) + yg1Var.F.f;
            if (indexOf >= 0) {
                yg1Var.y.h1(indexOf, this.e, false);
            }
        } else {
            yg1Var.y.h1(this.b, this.d, this.c);
        }
        this.a = null;
        yg1Var.W = true;
        yg1Var.i1();
        pl.e3(new ts0(this, (byte) 27));
    }

    @Override
    public final void c() {
        yg1 yg1Var = this.f;
        yg1Var.L0 = yg1Var.getNotificationCenter().p(yg1.S0, yg1Var.L0, true);
    }

    @Override
    public final void d(View view) {
        if (view instanceof md2) {
            this.f.h.add((md2) view);
        }
    }
}
