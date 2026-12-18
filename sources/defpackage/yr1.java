package defpackage;
public final class yr1 extends o8 {
    public final hk9 p;
    public final zw1 q;

    public yr1(zw1 zw1Var, oh1 oh1Var, hk9 hk9Var) {
        super(oh1Var, -2, -2);
        this.q = zw1Var;
        this.p = hk9Var;
    }

    @Override
    public final void d(boolean z) {
        super.d(z);
        hk9 hk9Var = this.p;
        if (hk9Var != null) {
            hk9Var.a(z);
        }
    }

    @Override
    public final void dismiss() {
        d(true);
        zw1 zw1Var = this.q;
        if (zw1Var.m9 == this) {
            w41 w41Var = w41.x;
            w41 w41Var2 = zw1Var.F1;
            if (w41Var == w41Var2 && w41Var2 != null) {
                w41Var2.b();
                zw1Var.F1 = null;
            }
            zw1Var.m9 = null;
            zw1Var.r9 = null;
            zw1Var.q9 = null;
            zw1Var.F0.R = true;
            if (zw1Var.n9) {
                zw1Var.E6(false, true, 0.0f);
            } else {
                zw1Var.n9 = true;
            }
            ot1 ot1Var = zw1Var.d0;
            if (ot1Var != null && ot1Var.getEditField() != null) {
                zw1Var.d0.getEditField().setAllowDrawCursor(true);
            }
        }
    }
}
