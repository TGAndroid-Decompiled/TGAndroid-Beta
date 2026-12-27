package defpackage;

import org.telegram.ui.Components.RadialProgressView;
public final class vu6 implements Runnable {
    public final byte a;
    public final bl3 b;
    public final mu6 c;

    public vu6(byte b, bl3 bl3Var, mu6 mu6Var) {
        this.a = b;
        this.b = bl3Var;
        this.c = mu6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mu6 mu6Var = this.c;
        bl3 bl3Var = this.b;
        switch (b) {
            case 0:
                int i = mu6.J;
                mu6Var.a();
                an.i3(new vu6((byte) 1, bl3Var, mu6Var), 150L);
                return;
            default:
                wu6 wu6Var = (wu6) bl3Var.b;
                wu6Var.h(null);
                RadialProgressView radialProgressView = wu6Var.m0.R.d;
                RadialProgressView radialProgressView2 = mu6Var.h.d;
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
