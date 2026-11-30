package defpackage;

import org.telegram.ui.Components.RadialProgressView;
public final class yj6 implements Runnable {
    public final byte a;
    public final zh4 b;
    public final oj6 c;

    public yj6(byte b, zh4 zh4Var, oj6 oj6Var) {
        this.a = b;
        this.b = zh4Var;
        this.c = oj6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        oj6 oj6Var = this.c;
        zh4 zh4Var = this.b;
        switch (b) {
            case 0:
                int i = oj6.G;
                oj6Var.a();
                hl.e3(new yj6((byte) 1, zh4Var, oj6Var), 150L);
                return;
            default:
                zj6 zj6Var = (zj6) zh4Var.b;
                zj6Var.h(null);
                RadialProgressView radialProgressView = zj6Var.h0.O.d;
                RadialProgressView radialProgressView2 = oj6Var.h.d;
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
