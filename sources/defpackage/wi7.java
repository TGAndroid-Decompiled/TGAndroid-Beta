package defpackage;
public final class wi7 extends gf2 {
    public int W;
    public Runnable X;
    public final aj7 Y;

    public wi7(aj7 aj7Var, ew ewVar, h8c h8cVar) {
        super(null, ewVar, h8cVar);
        this.Y = aj7Var;
        this.W = -1;
    }

    @Override
    public final void N() {
        super.N();
        Runnable runnable = this.X;
        if (runnable != null) {
            cn.r(runnable);
        }
        vi7 vi7Var = new vi7(this, (byte) 0);
        this.X = vi7Var;
        cn.g3(vi7Var);
        aj7 aj7Var = this.Y;
        if (aj7Var.c0) {
            aj7Var.c0 = false;
            cn.g3(new vi7(this, (byte) 1));
        }
    }

    @Override
    public final void W() {
        gj7 gj7Var = this.Y.g0;
        cn.r(gj7Var.H);
        gj7Var.H.run();
        if (this.W == -1) {
            this.W = j38.f(gj7Var.x).p(null, this.W, false);
        }
        Runnable runnable = this.X;
        if (runnable != null) {
            cn.r(runnable);
            this.X = null;
        }
    }

    @Override
    public final void g() {
        super.g();
        Runnable runnable = this.X;
        if (runnable != null) {
            cn.r(runnable);
        }
        vi7 vi7Var = new vi7(this, (byte) 2);
        this.X = vi7Var;
        cn.g3(vi7Var);
    }
}
