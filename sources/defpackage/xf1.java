package defpackage;

import android.view.View;
public final class xf1 extends a0f {
    public y57 a;
    public int b = 0;
    public boolean c = true;
    public int d = 0;
    public int e;
    public final yf1 f;

    public xf1(yf1 yf1Var) {
        this.f = yf1Var;
    }

    @Override
    public final void a() {
        y57 y57Var = this.a;
        yf1 yf1Var = this.f;
        if (y57Var != null) {
            int indexOf = yf1Var.q0.indexOf(y57Var) + yf1Var.F.f;
            if (indexOf >= 0) {
                yf1Var.y.h1(indexOf, this.e, false);
            }
        } else {
            yf1Var.y.h1(this.b, this.d, this.c);
        }
        this.a = null;
        yf1Var.W = true;
        yf1Var.h1();
        gl.d3(new fv0(this, (byte) 25));
    }

    @Override
    public final void c() {
        yf1 yf1Var = this.f;
        yf1Var.L0 = yf1Var.getNotificationCenter().p(yf1.S0, yf1Var.L0, true);
    }

    @Override
    public final void d(View view) {
        if (view instanceof ec2) {
            this.f.h.add((ec2) view);
        }
    }
}
