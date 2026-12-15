package defpackage;
public final class zc7 extends cd2 {
    public Runnable W;

    @Override
    public final void N() {
        super.N();
        Runnable runnable = this.W;
        if (runnable != null) {
            bm.r(runnable);
            this.W = null;
        }
        yc7 yc7Var = new yc7(this, (byte) 0);
        this.W = yc7Var;
        bm.f3(yc7Var);
    }

    @Override
    public final void V() {
        Runnable runnable = this.W;
        if (runnable != null) {
            bm.r(runnable);
            this.W = null;
        }
        if (o21.a) {
            bg4.b("chatItemAnimator disable notifications");
        }
    }

    @Override
    public final void g() {
        super.g();
        Runnable runnable = this.W;
        if (runnable != null) {
            bm.r(runnable);
        }
        yc7 yc7Var = new yc7(this, (byte) 1);
        this.W = yc7Var;
        bm.f3(yc7Var);
    }

    @Override
    public final void F() {
    }
}
