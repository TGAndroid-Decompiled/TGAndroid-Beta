package defpackage;

import android.content.Context;
public final class yk7 extends t6a {
    public final byte L;
    public boolean M;
    public final oy0 N;

    public yk7(oy0 oy0Var, Context context, trb trbVar, byte b) {
        super(context, trbVar);
        this.L = b;
        this.N = oy0Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.L;
        oy0 oy0Var = this.N;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                bl7 bl7Var = (bl7) oy0Var;
                bl7Var.g2 = hl.M(64.0f) + getMeasuredHeight();
                bl7Var.f2.G();
                boolean z2 = this.M;
                boolean z3 = bl7Var.d;
                if (z2 != z3) {
                    this.M = z3;
                    if (z3) {
                        ra9 ra9Var = bl7Var.n1;
                        g76 g76Var = new g76(bl7Var.getContext(), 2, 0.6f);
                        g76Var.a = 1;
                        g76Var.p = hl.M(36.0f);
                        ra9Var.getLayoutManager().v0(g76Var);
                        return;
                    }
                    return;
                }
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                qfc qfcVar = (qfc) oy0Var;
                qfcVar.k2 = hl.M(64.0f) + getMeasuredHeight();
                qfcVar.j2.G();
                boolean z4 = this.M;
                boolean z5 = qfcVar.d;
                if (z4 != z5) {
                    this.M = z5;
                    if (z5) {
                        ra9 ra9Var2 = qfcVar.n1;
                        g76 g76Var2 = new g76(qfcVar.getContext(), 2, 0.6f);
                        g76Var2.a = 1;
                        g76Var2.p = hl.M(36.0f);
                        ra9Var2.getLayoutManager().v0(g76Var2);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
