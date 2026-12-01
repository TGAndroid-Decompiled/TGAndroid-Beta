package defpackage;
public final class x97 extends cc2 {
    public Runnable W;

    @Override
    public final void N() {
        super.N();
        Runnable runnable = this.W;
        if (runnable != null) {
            gl.r(runnable);
            this.W = null;
        }
        w97 w97Var = new w97(this, (byte) 0);
        this.W = w97Var;
        gl.d3(w97Var);
    }

    @Override
    public final void V() {
        Runnable runnable = this.W;
        if (runnable != null) {
            gl.r(runnable);
            this.W = null;
        }
        if (r11.a) {
            zd4.b("chatItemAnimator disable notifications");
        }
    }

    @Override
    public final void g() {
        super.g();
        Runnable runnable = this.W;
        if (runnable != null) {
            gl.r(runnable);
        }
        w97 w97Var = new w97(this, (byte) 1);
        this.W = w97Var;
        gl.d3(w97Var);
    }

    @Override
    public final void F() {
    }
}
