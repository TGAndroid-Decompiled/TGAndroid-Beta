package defpackage;
public final class wg1 extends xc2 {
    public int W;
    public ct0 X;
    public final fh1 Y;

    public wg1(fh1 fh1Var, ye9 ye9Var, ewb ewbVar) {
        super(null, ye9Var, ewbVar);
        this.Y = fh1Var;
        this.W = -1;
    }

    @Override
    public final void N() {
        super.N();
        ct0 ct0Var = this.X;
        if (ct0Var != null) {
            am.r(ct0Var);
        }
        ct0 ct0Var2 = new ct0(this, (byte) 26);
        this.X = ct0Var2;
        am.f3(ct0Var2);
    }

    @Override
    public final void V() {
        if (this.W == -1) {
            this.W = this.Y.getNotificationCenter().p(fh1.S0, this.W, false);
        }
        ct0 ct0Var = this.X;
        if (ct0Var != null) {
            am.r(ct0Var);
            this.X = null;
        }
        if (o21.a) {
            lf4.b("admin logs chatItemAnimator disable notifications");
        }
    }
}
