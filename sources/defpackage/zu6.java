package defpackage;

import org.telegram.ui.Components.RadialProgressView;
public final class zu6 implements Runnable {
    public final byte a;
    public final ci3 b;
    public final pu6 c;

    public zu6(byte b, ci3 ci3Var, pu6 pu6Var) {
        this.a = b;
        this.b = ci3Var;
        this.c = pu6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pu6 pu6Var = this.c;
        ci3 ci3Var = this.b;
        switch (b) {
            case 0:
                int i = pu6.J;
                pu6Var.a();
                cn.h3(new zu6((byte) 1, ci3Var, pu6Var), 150L);
                return;
            default:
                av6 av6Var = (av6) ci3Var.a;
                av6Var.h(null);
                RadialProgressView radialProgressView = av6Var.m0.R.d;
                RadialProgressView radialProgressView2 = pu6Var.h.d;
                radialProgressView.getClass();
                radialProgressView.a = radialProgressView2.a;
                radialProgressView.b = radialProgressView2.b;
                radialProgressView.L = radialProgressView2.L;
                radialProgressView.M = radialProgressView2.M;
                radialProgressView.N = radialProgressView2.N;
                radialProgressView.c = radialProgressView2.c;
                radialProgressView.n = radialProgressView2.n;
                radialProgressView.e = radialProgressView2.e;
                radialProgressView.H = radialProgressView2.H;
                radialProgressView.J = radialProgressView2.J;
                radialProgressView.K = radialProgressView2.K;
                radialProgressView.d = radialProgressView2.d;
                radialProgressView.I = radialProgressView2.I;
                radialProgressView.b(85L);
                return;
        }
    }
}
