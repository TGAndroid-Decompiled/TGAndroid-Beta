package defpackage;

import android.content.Context;
public final class zo7 extends eba {
    public final byte O;
    public boolean P;
    public final d01 Q;

    public zo7(d01 d01Var, Context context, wie wieVar, byte b) {
        super(context, wieVar);
        this.O = b;
        this.Q = d01Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.O;
        d01 d01Var = this.Q;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                cp7 cp7Var = (cp7) d01Var;
                cp7Var.f2 = nm.M(64.0f) + getMeasuredHeight();
                cp7Var.e2.G();
                boolean z2 = this.P;
                boolean z3 = cp7Var.d;
                if (z2 != z3) {
                    this.P = z3;
                    if (z3) {
                        kf9 kf9Var = cp7Var.m1;
                        vb6 vb6Var = new vb6(cp7Var.getContext(), 2, 0.6f);
                        vb6Var.a = 1;
                        vb6Var.p = nm.M(36.0f);
                        kf9Var.getLayoutManager().v0(vb6Var);
                        return;
                    }
                    return;
                }
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                u6f u6fVar = (u6f) d01Var;
                u6fVar.j2 = nm.M(64.0f) + getMeasuredHeight();
                u6fVar.i2.G();
                boolean z4 = this.P;
                boolean z5 = u6fVar.d;
                if (z4 != z5) {
                    this.P = z5;
                    if (z5) {
                        kf9 kf9Var2 = u6fVar.m1;
                        vb6 vb6Var2 = new vb6(u6fVar.getContext(), 2, 0.6f);
                        vb6Var2.a = 1;
                        vb6Var2.p = nm.M(36.0f);
                        kf9Var2.getLayoutManager().v0(vb6Var2);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
