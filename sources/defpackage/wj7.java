package defpackage;

import android.content.Context;
public final class wj7 extends m5a {
    public final byte L;
    public boolean M;
    public final oy0 N;

    public wj7(oy0 oy0Var, Context context, kqb kqbVar, byte b) {
        super(context, kqbVar);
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
                zj7 zj7Var = (zj7) oy0Var;
                zj7Var.g2 = gl.M(64.0f) + getMeasuredHeight();
                zj7Var.f2.G();
                boolean z2 = this.M;
                boolean z3 = zj7Var.d;
                if (z2 != z3) {
                    this.M = z3;
                    if (z3) {
                        l99 l99Var = zj7Var.n1;
                        c66 c66Var = new c66(zj7Var.getContext(), 2, 0.6f);
                        c66Var.a = 1;
                        c66Var.p = gl.M(36.0f);
                        l99Var.getLayoutManager().v0(c66Var);
                        return;
                    }
                    return;
                }
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                jec jecVar = (jec) oy0Var;
                jecVar.k2 = gl.M(64.0f) + getMeasuredHeight();
                jecVar.j2.G();
                boolean z4 = this.M;
                boolean z5 = jecVar.d;
                if (z4 != z5) {
                    this.M = z5;
                    if (z5) {
                        l99 l99Var2 = jecVar.n1;
                        c66 c66Var2 = new c66(jecVar.getContext(), 2, 0.6f);
                        c66Var2.a = 1;
                        c66Var2.p = gl.M(36.0f);
                        l99Var2.getLayoutManager().v0(c66Var2);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
