package defpackage;

import org.telegram.ui.ActionBar.e;
public final class wr1 extends jm0 {
    public final byte s;
    public final kw1 w;

    public wr1(kw1 kw1Var, iwb iwbVar, int i, byte b) {
        super(i, iwbVar);
        this.s = b;
        this.w = kw1Var;
    }

    @Override
    public final int C0() {
        switch (this.s) {
            case 1:
                return 0;
            default:
                return super.C0();
        }
    }

    @Override
    public final int U() {
        iw1 iw1Var;
        switch (this.s) {
            case 0:
                int U = super.U();
                if (U != 0 && (iw1Var = this.w.Da) != null && iw1Var.b()) {
                    return 385875967;
                }
                return U;
            case 1:
                return 0;
            default:
                return super.U();
        }
    }

    @Override
    public final int Z1() {
        int i;
        int i2;
        byte b = this.s;
        kw1 kw1Var = this.w;
        switch (b) {
            case 0:
                i = ((e) kw1Var).currentAccount;
                if (!v2e.d(i, kw1Var.Da)) {
                    return vo2.o(kw1Var.getThemedColor(nwb.Je), 255);
                }
                iw1 iw1Var = kw1Var.Da;
                if (iw1Var != null && !iw1Var.b()) {
                    a();
                    return vo2.o(this.d, 216);
                }
                a();
                return this.d;
            case 1:
                return kw1Var.x.Z1();
            default:
                i2 = ((e) kw1Var).currentAccount;
                if (!v2e.d(i2, kw1Var.Da)) {
                    return vo2.o(kw1Var.getThemedColor(nwb.d6), 255);
                }
                iw1 iw1Var2 = kw1Var.Da;
                if (iw1Var2 != null && !iw1Var2.b()) {
                    a();
                    return vo2.o(this.d, 216);
                }
                a();
                return this.d;
        }
    }
}
