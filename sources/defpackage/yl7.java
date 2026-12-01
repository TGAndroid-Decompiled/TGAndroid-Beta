package defpackage;

import android.content.Context;
public final class yl7 extends x7a {
    public final byte L;
    public boolean M;
    public final zy0 N;

    public yl7(zy0 zy0Var, Context context, atb atbVar, byte b) {
        super(context, atbVar);
        this.L = b;
        this.N = zy0Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.L;
        zy0 zy0Var = this.N;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                bm7 bm7Var = (bm7) zy0Var;
                bm7Var.c2 = gl.M(64.0f) + getMeasuredHeight();
                bm7Var.b2.G();
                boolean z2 = this.M;
                boolean z3 = bm7Var.d;
                if (z2 != z3) {
                    this.M = z3;
                    if (z3) {
                        ub9 ub9Var = bm7Var.j1;
                        c86 c86Var = new c86(bm7Var.getContext(), 2, 0.6f);
                        c86Var.a = 1;
                        c86Var.p = gl.M(36.0f);
                        ub9Var.getLayoutManager().v0(c86Var);
                        return;
                    }
                    return;
                }
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                ygc ygcVar = (ygc) zy0Var;
                ygcVar.g2 = gl.M(64.0f) + getMeasuredHeight();
                ygcVar.f2.G();
                boolean z4 = this.M;
                boolean z5 = ygcVar.d;
                if (z4 != z5) {
                    this.M = z5;
                    if (z5) {
                        ub9 ub9Var2 = ygcVar.j1;
                        c86 c86Var2 = new c86(ygcVar.getContext(), 2, 0.6f);
                        c86Var2.a = 1;
                        c86Var2.p = gl.M(36.0f);
                        ub9Var2.getLayoutManager().v0(c86Var2);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
