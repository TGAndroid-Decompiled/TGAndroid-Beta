package defpackage;
public final class zr1 extends qc2 {
    public Runnable W;
    public final cw1 X;

    public zr1(cw1 cw1Var, cw1 cw1Var2, xr1 xr1Var, stb stbVar) {
        super(cw1Var2, xr1Var, stbVar);
        this.X = cw1Var;
    }

    @Override
    public final void F() {
        cw1 cw1Var = this.X;
        if (cw1Var.ga == -1) {
            cw1Var.ga = cw1Var.getNotificationCenter().p(cw1.Nd, cw1Var.ga, false);
        }
    }

    @Override
    public final void N() {
        super.N();
        Runnable runnable = this.W;
        if (runnable != null) {
            pl.r(runnable);
            this.W = null;
        }
        yr1 yr1Var = new yr1(this, (byte) 1);
        this.W = yr1Var;
        pl.e3(yr1Var);
    }

    @Override
    public final void V() {
        cw1 cw1Var = this.X;
        cw1Var.ga = cw1Var.getNotificationCenter().p(cw1.Nd, cw1Var.ga, false);
        Runnable runnable = this.W;
        if (runnable != null) {
            pl.r(runnable);
            this.W = null;
        }
        if (e21.a) {
            ve4.b("chatItemAnimator disable notifications");
        }
        p1 p1Var = cw1Var.a0.getAdjustPanLayoutHelper().h;
        pl.r(p1Var);
        p1Var.run();
        gy1 gy1Var = cw1Var.a0.M4;
        pl.r(gy1Var);
        gy1Var.run();
    }

    @Override
    public final void g() {
        super.g();
        Runnable runnable = this.W;
        if (runnable != null) {
            pl.r(runnable);
        }
        yr1 yr1Var = new yr1(this, (byte) 0);
        this.W = yr1Var;
        pl.e3(yr1Var);
    }
}
