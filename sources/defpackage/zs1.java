package defpackage;
public final class zs1 extends fe2 {
    public Runnable W;
    public final zw1 X;

    public zs1(zw1 zw1Var, zw1 zw1Var2, xs1 xs1Var, f6c f6cVar) {
        super(zw1Var2, xs1Var, f6cVar);
        this.X = zw1Var;
    }

    @Override
    public final void F() {
        zw1 zw1Var = this.X;
        if (zw1Var.na == -1) {
            zw1Var.na = zw1Var.getNotificationCenter().p(zw1.Zd, zw1Var.na, false);
        }
    }

    @Override
    public final void N() {
        super.N();
        Runnable runnable = this.W;
        if (runnable != null) {
            cm.r(runnable);
            this.W = null;
        }
        ys1 ys1Var = new ys1(this, (byte) 1);
        this.W = ys1Var;
        cm.f3(ys1Var);
    }

    @Override
    public final void V() {
        zw1 zw1Var = this.X;
        zw1Var.na = zw1Var.getNotificationCenter().p(zw1.Zd, zw1Var.na, false);
        Runnable runnable = this.W;
        if (runnable != null) {
            cm.r(runnable);
            this.W = null;
        }
        if (g31.a) {
            pj4.b("chatItemAnimator disable notifications");
        }
        o1 o1Var = zw1Var.d0.getAdjustPanLayoutHelper().h;
        cm.r(o1Var);
        o1Var.run();
        iz1 iz1Var = zw1Var.d0.P4;
        cm.r(iz1Var);
        iz1Var.run();
    }

    @Override
    public final void g() {
        super.g();
        Runnable runnable = this.W;
        if (runnable != null) {
            cm.r(runnable);
        }
        ys1 ys1Var = new ys1(this, (byte) 0);
        this.W = ys1Var;
        cm.f3(ys1Var);
    }
}
