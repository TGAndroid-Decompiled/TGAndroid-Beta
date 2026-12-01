package defpackage;
public final class y97 extends cc2 {
    public Runnable W;

    @Override
    public final void N() {
        super.N();
        Runnable runnable = this.W;
        if (runnable != null) {
            gl.r(runnable);
            this.W = null;
        }
        x97 x97Var = new x97(this, (byte) 0);
        this.W = x97Var;
        gl.d3(x97Var);
    }

    @Override
    public final void V() {
        Runnable runnable = this.W;
        if (runnable != null) {
            gl.r(runnable);
            this.W = null;
        }
        if (r11.a) {
            ae4.b("chatItemAnimator disable notifications");
        }
    }

    @Override
    public final void g() {
        super.g();
        Runnable runnable = this.W;
        if (runnable != null) {
            gl.r(runnable);
        }
        x97 x97Var = new x97(this, (byte) 1);
        this.W = x97Var;
        gl.d3(x97Var);
    }

    @Override
    public final void F() {
    }
}
