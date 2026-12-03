package defpackage;
public final class yr1 extends pc2 {
    public Runnable W;
    public final bw1 X;

    public yr1(bw1 bw1Var, bw1 bw1Var2, wr1 wr1Var, rtb rtbVar) {
        super(bw1Var2, wr1Var, rtbVar);
        this.X = bw1Var;
    }

    @Override
    public final void F() {
        bw1 bw1Var = this.X;
        if (bw1Var.ga == -1) {
            bw1Var.ga = bw1Var.getNotificationCenter().p(bw1.Kd, bw1Var.ga, false);
        }
    }

    @Override
    public final void N() {
        super.N();
        Runnable runnable = this.W;
        if (runnable != null) {
            ol.r(runnable);
            this.W = null;
        }
        xr1 xr1Var = new xr1(this, (byte) 1);
        this.W = xr1Var;
        ol.d3(xr1Var);
    }

    @Override
    public final void V() {
        bw1 bw1Var = this.X;
        bw1Var.ga = bw1Var.getNotificationCenter().p(bw1.Kd, bw1Var.ga, false);
        Runnable runnable = this.W;
        if (runnable != null) {
            ol.r(runnable);
            this.W = null;
        }
        if (d21.a) {
            ue4.b("chatItemAnimator disable notifications");
        }
        p1 p1Var = bw1Var.a0.getAdjustPanLayoutHelper().h;
        ol.r(p1Var);
        p1Var.run();
        fy1 fy1Var = bw1Var.a0.M4;
        ol.r(fy1Var);
        fy1Var.run();
    }

    @Override
    public final void g() {
        super.g();
        Runnable runnable = this.W;
        if (runnable != null) {
            ol.r(runnable);
        }
        xr1 xr1Var = new xr1(this, (byte) 0);
        this.W = xr1Var;
        ol.d3(xr1Var);
    }
}
