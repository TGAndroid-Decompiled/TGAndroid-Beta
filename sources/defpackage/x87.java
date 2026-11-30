package defpackage;
public final class x87 extends jb2 {
    public Runnable W;

    @Override
    public final void N() {
        super.N();
        Runnable runnable = this.W;
        if (runnable != null) {
            hl.r(runnable);
            this.W = null;
        }
        w87 w87Var = new w87(this, (byte) 0);
        this.W = w87Var;
        hl.d3(w87Var);
    }

    @Override
    public final void V() {
        Runnable runnable = this.W;
        if (runnable != null) {
            hl.r(runnable);
            this.W = null;
        }
        if (g11.a) {
            ed4.b("chatItemAnimator disable notifications");
        }
    }

    @Override
    public final void g() {
        super.g();
        Runnable runnable = this.W;
        if (runnable != null) {
            hl.r(runnable);
        }
        w87 w87Var = new w87(this, (byte) 1);
        this.W = w87Var;
        hl.d3(w87Var);
    }

    @Override
    public final void F() {
    }
}
