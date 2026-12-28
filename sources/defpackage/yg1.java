package defpackage;
public final class yg1 extends m8 {
    public final jh1 p;

    public yg1(jh1 jh1Var, xg1 xg1Var) {
        super(xg1Var, -2, -2);
        this.p = jh1Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        jh1 jh1Var = this.p;
        if (jh1Var.K0 != this) {
            return;
        }
        n41.e();
        jh1Var.K0 = null;
    }
}
