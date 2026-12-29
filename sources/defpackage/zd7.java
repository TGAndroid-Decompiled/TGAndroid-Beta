package defpackage;
public final class zd7 extends rc2 {
    public Runnable W;

    @Override
    public final void N() {
        super.N();
        Runnable runnable = this.W;
        if (runnable != null) {
            nm.r(runnable);
            this.W = null;
        }
        yd7 yd7Var = new yd7(this, (byte) 0);
        this.W = yd7Var;
        nm.h3(yd7Var);
    }

    @Override
    public final void W() {
        Runnable runnable = this.W;
        if (runnable != null) {
            nm.r(runnable);
            this.W = null;
        }
        if (z21.a) {
            ug4.b("chatItemAnimator disable notifications");
        }
    }

    @Override
    public final void g() {
        super.g();
        Runnable runnable = this.W;
        if (runnable != null) {
            nm.r(runnable);
        }
        yd7 yd7Var = new yd7(this, (byte) 1);
        this.W = yd7Var;
        nm.h3(yd7Var);
    }

    @Override
    public final void F() {
    }
}
