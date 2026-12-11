package defpackage;

import android.content.Context;
public final class yn7 extends saa {
    public final byte L;
    public boolean M;
    public final wz0 N;

    public yn7(wz0 wz0Var, Context context, ewb ewbVar, byte b) {
        super(context, ewbVar);
        this.L = b;
        this.N = wz0Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.L;
        wz0 wz0Var = this.N;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                co7 co7Var = (co7) wz0Var;
                co7Var.c2 = am.M(64.0f) + getMeasuredHeight();
                co7Var.b2.G();
                boolean z2 = this.M;
                boolean z3 = co7Var.d;
                if (z2 != z3) {
                    this.M = z3;
                    if (z3) {
                        ye9 ye9Var = co7Var.j1;
                        ra6 ra6Var = new ra6(co7Var.getContext(), 2, 0.6f);
                        ra6Var.a = 1;
                        ra6Var.p = am.M(36.0f);
                        ye9Var.getLayoutManager().v0(ra6Var);
                        return;
                    }
                    return;
                }
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                yjc yjcVar = (yjc) wz0Var;
                yjcVar.g2 = am.M(64.0f) + getMeasuredHeight();
                yjcVar.f2.G();
                boolean z4 = this.M;
                boolean z5 = yjcVar.d;
                if (z4 != z5) {
                    this.M = z5;
                    if (z5) {
                        ye9 ye9Var2 = yjcVar.j1;
                        ra6 ra6Var2 = new ra6(yjcVar.getContext(), 2, 0.6f);
                        ra6Var2.a = 1;
                        ra6Var2.p = am.M(36.0f);
                        ye9Var2.getLayoutManager().v0(ra6Var2);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
