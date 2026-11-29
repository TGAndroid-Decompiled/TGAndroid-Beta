package defpackage;
public final class yr1 extends fc2 {
    public Runnable W;
    public final zv1 X;

    public yr1(zv1 zv1Var, zv1 zv1Var2, wr1 wr1Var, wqb wqbVar) {
        super(zv1Var2, wr1Var, wqbVar);
        this.X = zv1Var;
    }

    @Override
    public final void F() {
        zv1 zv1Var = this.X;
        if (zv1Var.fa == -1) {
            zv1Var.fa = zv1Var.getNotificationCenter().p(zv1.Jd, zv1Var.fa, false);
        }
    }

    @Override
    public final void N() {
        super.N();
        Runnable runnable = this.W;
        if (runnable != null) {
            hm.r(runnable);
            this.W = null;
        }
        xr1 xr1Var = new xr1(this, (byte) 1);
        this.W = xr1Var;
        hm.c3(xr1Var);
    }

    @Override
    public final void V() {
        zv1 zv1Var = this.X;
        zv1Var.fa = zv1Var.getNotificationCenter().p(zv1.Jd, zv1Var.fa, false);
        Runnable runnable = this.W;
        if (runnable != null) {
            hm.r(runnable);
            this.W = null;
        }
        if (f21.a) {
            fd4.b("chatItemAnimator disable notifications");
        }
        p1 p1Var = zv1Var.a0.getAdjustPanLayoutHelper().h;
        hm.r(p1Var);
        p1Var.run();
        ey1 ey1Var = zv1Var.a0.M4;
        hm.r(ey1Var);
        ey1Var.run();
    }

    @Override
    public final void g() {
        super.g();
        Runnable runnable = this.W;
        if (runnable != null) {
            hm.r(runnable);
        }
        xr1 xr1Var = new xr1(this, (byte) 0);
        this.W = xr1Var;
        hm.c3(xr1Var);
    }
}
