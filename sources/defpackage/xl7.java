package defpackage;

import android.content.Context;
public final class xl7 extends t7a {
    public final byte L;
    public boolean M;
    public final zy0 N;

    public xl7(zy0 zy0Var, Context context, vsb vsbVar, byte b) {
        super(context, vsbVar);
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
                am7 am7Var = (am7) zy0Var;
                am7Var.c2 = gl.M(64.0f) + getMeasuredHeight();
                am7Var.b2.G();
                boolean z2 = this.M;
                boolean z3 = am7Var.d;
                if (z2 != z3) {
                    this.M = z3;
                    if (z3) {
                        qb9 qb9Var = am7Var.j1;
                        c86 c86Var = new c86(am7Var.getContext(), 2, 0.6f);
                        c86Var.a = 1;
                        c86Var.p = gl.M(36.0f);
                        qb9Var.getLayoutManager().v0(c86Var);
                        return;
                    }
                    return;
                }
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                sgc sgcVar = (sgc) zy0Var;
                sgcVar.g2 = gl.M(64.0f) + getMeasuredHeight();
                sgcVar.f2.G();
                boolean z4 = this.M;
                boolean z5 = sgcVar.d;
                if (z4 != z5) {
                    this.M = z5;
                    if (z5) {
                        qb9 qb9Var2 = sgcVar.j1;
                        c86 c86Var2 = new c86(sgcVar.getContext(), 2, 0.6f);
                        c86Var2.a = 1;
                        c86Var2.p = gl.M(36.0f);
                        qb9Var2.getLayoutManager().v0(c86Var2);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
