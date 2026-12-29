package defpackage;
public final class zg1 extends m8 {
    public final kh1 p;

    public zg1(kh1 kh1Var, yg1 yg1Var) {
        super(yg1Var, -2, -2);
        this.p = kh1Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        kh1 kh1Var = this.p;
        if (kh1Var.K0 != this) {
            return;
        }
        o41.e();
        kh1Var.K0 = null;
    }
}
