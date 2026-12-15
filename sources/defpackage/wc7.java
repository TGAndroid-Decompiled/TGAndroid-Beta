package defpackage;
public final class wc7 extends cd2 {
    public Runnable W;

    @Override
    public final void N() {
        super.N();
        Runnable runnable = this.W;
        if (runnable != null) {
            bm.r(runnable);
            this.W = null;
        }
        vc7 vc7Var = new vc7(this, (byte) 0);
        this.W = vc7Var;
        bm.f3(vc7Var);
    }

    @Override
    public final void V() {
        Runnable runnable = this.W;
        if (runnable != null) {
            bm.r(runnable);
            this.W = null;
        }
        if (o21.a) {
            zf4.b("chatItemAnimator disable notifications");
        }
    }

    @Override
    public final void g() {
        super.g();
        Runnable runnable = this.W;
        if (runnable != null) {
            bm.r(runnable);
        }
        vc7 vc7Var = new vc7(this, (byte) 1);
        this.W = vc7Var;
        bm.f3(vc7Var);
    }

    @Override
    public final void F() {
    }
}
