package defpackage;

import android.content.Context;
public final class z44 extends ncb {
    public final byte I3;
    public final a54 J3;

    public z44(a54 a54Var, Context context, int i, rxb rxbVar, int i2) {
        super(i, rxbVar, context);
        this.J3 = a54Var;
        this.I3 = i2;
    }

    @Override
    public final boolean I1() {
        return we6.e(8200);
    }

    @Override
    public final void O1(int i) {
        boolean z;
        z24 z24Var;
        r34 r34Var;
        super.O1(i);
        a54 a54Var = this.J3;
        m54 m54Var = a54Var.H;
        z44 z44Var = a54Var.r;
        boolean z2 = true;
        if (z44Var.getSelectedCategory() == null) {
            z = true;
        } else {
            z = false;
        }
        int i2 = m54.U2;
        m54Var.M(z);
        byte b = this.I3;
        if (b == 1 && (r34Var = m54Var.J) != null) {
            if (z44Var.getSelectedCategory() != null) {
                z2 = false;
            }
            r34Var.n(z2);
        } else if (b == 0 && (z24Var = m54Var.C0) != null) {
            if (z44Var.getSelectedCategory() != null) {
                z2 = false;
            }
            z24Var.p0 = z2;
            z24Var.invalidate();
        }
        a54Var.g(false);
    }
}
