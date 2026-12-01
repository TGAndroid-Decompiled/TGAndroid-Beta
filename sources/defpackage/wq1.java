package defpackage;
public final class wq1 extends m8 {
    public final ov1 o;

    public wq1(ov1 ov1Var, uq1 uq1Var) {
        super(uq1Var, -2, -2);
        this.o = ov1Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        ov1 ov1Var = this.o;
        if (ov1Var.i9 == this) {
            ov1Var.i9 = null;
            ov1Var.n9 = null;
            ov1Var.m9 = null;
            ov1Var.C0.R = true;
            if (ov1Var.j9) {
                ov1Var.x6(false, true, 0.0f);
            } else {
                ov1Var.j9 = true;
            }
            as1 as1Var = ov1Var.a0;
            if (as1Var != null && as1Var.getEditField() != null) {
                ov1Var.a0.getEditField().setAllowDrawCursor(true);
            }
        }
    }
}
