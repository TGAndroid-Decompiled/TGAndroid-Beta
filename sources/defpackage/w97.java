package defpackage;
public final class w97 extends pc2 {
    public int W;
    public Runnable X;
    public final aa7 Y;

    public w97(aa7 aa7Var, su suVar, hvb hvbVar) {
        super(null, suVar, hvbVar);
        this.Y = aa7Var;
        this.W = -1;
    }

    @Override
    public final void N() {
        super.N();
        Runnable runnable = this.X;
        if (runnable != null) {
            pl.r(runnable);
        }
        v97 v97Var = new v97(this, (byte) 0);
        this.X = v97Var;
        pl.e3(v97Var);
        aa7 aa7Var = this.Y;
        if (aa7Var.W) {
            aa7Var.W = false;
            pl.e3(new v97(this, (byte) 1));
        }
    }

    @Override
    public final void V() {
        ga7 ga7Var = this.Y.d0;
        pl.r(ga7Var.E);
        ga7Var.E.run();
        if (this.W == -1) {
            this.W = rt7.f(ga7Var.x).p(null, this.W, false);
        }
        Runnable runnable = this.X;
        if (runnable != null) {
            pl.r(runnable);
            this.X = null;
        }
    }

    @Override
    public final void g() {
        super.g();
        Runnable runnable = this.X;
        if (runnable != null) {
            pl.r(runnable);
        }
        v97 v97Var = new v97(this, (byte) 2);
        this.X = v97Var;
        pl.e3(v97Var);
    }
}
