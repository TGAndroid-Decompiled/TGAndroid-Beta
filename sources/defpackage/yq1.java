package defpackage;

import org.telegram.ui.ActionBar.e;
public final class yq1 extends nl0 {
    public final byte s;
    public final ov1 w;

    public yq1(ov1 ov1Var, atb atbVar, int i, byte b) {
        super(i, atbVar);
        this.s = b;
        this.w = ov1Var;
    }

    @Override
    public final int K1() {
        int i;
        int i2;
        byte b = this.s;
        ov1 ov1Var = this.w;
        switch (b) {
            case 0:
                i = ((e) ov1Var).currentAccount;
                if (!izd.d(i, ov1Var.Da)) {
                    return yn2.o(ov1Var.getThemedColor(etb.Je), 255);
                }
                mv1 mv1Var = ov1Var.Da;
                if (mv1Var != null && !mv1Var.b()) {
                    a();
                    return yn2.o(this.d, 216);
                }
                a();
                return this.d;
            case 1:
                return ov1Var.x.K1();
            default:
                i2 = ((e) ov1Var).currentAccount;
                if (!izd.d(i2, ov1Var.Da)) {
                    return yn2.o(ov1Var.getThemedColor(etb.d6), 255);
                }
                mv1 mv1Var2 = ov1Var.Da;
                if (mv1Var2 != null && !mv1Var2.b()) {
                    a();
                    return yn2.o(this.d, 216);
                }
                a();
                return this.d;
        }
    }

    @Override
    public final int V() {
        mv1 mv1Var;
        switch (this.s) {
            case 0:
                int V = super.V();
                if (V != 0 && (mv1Var = this.w.Da) != null && mv1Var.b()) {
                    return 385875967;
                }
                return V;
            case 1:
                return 0;
            default:
                return super.V();
        }
    }

    @Override
    public final int u0() {
        switch (this.s) {
            case 1:
                return 0;
            default:
                return super.u0();
        }
    }
}
