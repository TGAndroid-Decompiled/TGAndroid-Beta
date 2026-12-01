package defpackage;
public final class wf1 extends m8 {
    public final kg1 o;

    public wf1(kg1 kg1Var, vf1 vf1Var) {
        super(vf1Var, -2, -2);
        this.o = kg1Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        kg1 kg1Var = this.o;
        if (kg1Var.H0 != this) {
            return;
        }
        h31.e();
        kg1Var.H0 = null;
    }
}
