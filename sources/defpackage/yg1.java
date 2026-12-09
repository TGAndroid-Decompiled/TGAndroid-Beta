package defpackage;
public final class yg1 extends zc2 {
    public int W;
    public ct0 X;
    public final hh1 Y;

    public yg1(hh1 hh1Var, hf9 hf9Var, iwb iwbVar) {
        super(null, hf9Var, iwbVar);
        this.Y = hh1Var;
        this.W = -1;
    }

    @Override
    public final void N() {
        super.N();
        ct0 ct0Var = this.X;
        if (ct0Var != null) {
            bm.r(ct0Var);
        }
        ct0 ct0Var2 = new ct0(this, (byte) 28);
        this.X = ct0Var2;
        bm.f3(ct0Var2);
    }

    @Override
    public final void V() {
        if (this.W == -1) {
            this.W = this.Y.getNotificationCenter().p(hh1.S0, this.W, false);
        }
        ct0 ct0Var = this.X;
        if (ct0Var != null) {
            bm.r(ct0Var);
            this.X = null;
        }
        if (o21.a) {
            mf4.b("admin logs chatItemAnimator disable notifications");
        }
    }
}
