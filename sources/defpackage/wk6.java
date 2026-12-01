package defpackage;

import org.telegram.ui.Components.RadialProgressView;
public final class wk6 implements Runnable {
    public final byte a;
    public final tq3 b;
    public final lk6 c;

    public wk6(byte b, tq3 tq3Var, lk6 lk6Var) {
        this.a = b;
        this.b = tq3Var;
        this.c = lk6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lk6 lk6Var = this.c;
        tq3 tq3Var = this.b;
        switch (b) {
            case 0:
                int i = lk6.G;
                lk6Var.a();
                gl.e3(new wk6((byte) 1, tq3Var, lk6Var), 150L);
                return;
            default:
                xk6 xk6Var = (xk6) tq3Var.a;
                xk6Var.h(null);
                RadialProgressView radialProgressView = xk6Var.h0.O.d;
                RadialProgressView radialProgressView2 = lk6Var.h.d;
                radialProgressView.getClass();
                radialProgressView.a = radialProgressView2.a;
                radialProgressView.b = radialProgressView2.b;
                radialProgressView.I = radialProgressView2.I;
                radialProgressView.J = radialProgressView2.J;
                radialProgressView.K = radialProgressView2.K;
                radialProgressView.c = radialProgressView2.c;
                radialProgressView.n = radialProgressView2.n;
                radialProgressView.e = radialProgressView2.e;
                radialProgressView.E = radialProgressView2.E;
                radialProgressView.G = radialProgressView2.G;
                radialProgressView.H = radialProgressView2.H;
                radialProgressView.d = radialProgressView2.d;
                radialProgressView.F = radialProgressView2.F;
                radialProgressView.b(85L);
                return;
        }
    }
}
