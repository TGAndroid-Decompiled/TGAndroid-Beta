package defpackage;

import android.content.Context;
public final class yl7 extends y6a {
    public final byte O;
    public boolean P;
    public final sz0 Q;

    public yl7(sz0 sz0Var, Context context, wue wueVar, byte b) {
        super(context, wueVar);
        this.O = b;
        this.Q = sz0Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.O;
        sz0 sz0Var = this.Q;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                bm7 bm7Var = (bm7) sz0Var;
                bm7Var.f2 = pm.M(64.0f) + getMeasuredHeight();
                bm7Var.e2.G();
                boolean z2 = this.P;
                boolean z3 = bm7Var.d;
                if (z2 != z3) {
                    this.P = z3;
                    if (z3) {
                        rb9 rb9Var = bm7Var.m1;
                        n86 n86Var = new n86(bm7Var.getContext(), 2, 0.6f);
                        n86Var.a = 1;
                        n86Var.p = pm.M(36.0f);
                        rb9Var.getLayoutManager().v0(n86Var);
                        return;
                    }
                    return;
                }
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                qif qifVar = (qif) sz0Var;
                qifVar.j2 = pm.M(64.0f) + getMeasuredHeight();
                qifVar.i2.G();
                boolean z4 = this.P;
                boolean z5 = qifVar.d;
                if (z4 != z5) {
                    this.P = z5;
                    if (z5) {
                        rb9 rb9Var2 = qifVar.m1;
                        n86 n86Var2 = new n86(qifVar.getContext(), 2, 0.6f);
                        n86Var2.a = 1;
                        n86Var2.p = pm.M(36.0f);
                        rb9Var2.getLayoutManager().v0(n86Var2);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
