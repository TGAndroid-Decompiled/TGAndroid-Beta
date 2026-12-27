package defpackage;

import android.content.Context;
public final class w84 extends bmb {
    public final byte K3;
    public final x84 L3;

    public w84(x84 x84Var, Context context, int i, krd krdVar, int i2) {
        super(i, krdVar, context);
        this.L3 = x84Var;
        this.K3 = i2;
    }

    @Override
    public final boolean K1() {
        return il6.e(8200);
    }

    @Override
    public final void Q1(int i) {
        boolean z;
        x64 x64Var;
        p74 p74Var;
        super.Q1(i);
        x84 x84Var = this.L3;
        j94 j94Var = x84Var.K;
        w84 w84Var = x84Var.r;
        boolean z2 = true;
        if (w84Var.getSelectedCategory() == null) {
            z = true;
        } else {
            z = false;
        }
        int i2 = j94.W2;
        j94Var.K(z);
        byte b = this.K3;
        if (b == 1 && (p74Var = j94Var.M) != null) {
            if (w84Var.getSelectedCategory() != null) {
                z2 = false;
            }
            p74Var.n(z2);
        } else if (b == 0 && (x64Var = j94Var.F0) != null) {
            if (w84Var.getSelectedCategory() != null) {
                z2 = false;
            }
            x64Var.s0 = z2;
            x64Var.invalidate();
        }
        x84Var.g(false);
    }
}
