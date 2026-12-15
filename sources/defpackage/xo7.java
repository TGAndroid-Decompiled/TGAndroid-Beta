package defpackage;

import android.content.Context;
public final class xo7 extends zba {
    public final byte L;
    public boolean M;
    public final wz0 N;

    public xo7(wz0 wz0Var, Context context, yxb yxbVar, byte b) {
        super(context, yxbVar);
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
                bp7 bp7Var = (bp7) wz0Var;
                bp7Var.c2 = bm.M(64.0f) + getMeasuredHeight();
                bp7Var.b2.G();
                boolean z2 = this.M;
                boolean z3 = bp7Var.d;
                if (z2 != z3) {
                    this.M = z3;
                    if (z3) {
                        dg9 dg9Var = bp7Var.j1;
                        pb6 pb6Var = new pb6(bp7Var.getContext(), 2, 0.6f);
                        pb6Var.a = 1;
                        pb6Var.p = bm.M(36.0f);
                        dg9Var.getLayoutManager().v0(pb6Var);
                        return;
                    }
                    return;
                }
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                ylc ylcVar = (ylc) wz0Var;
                ylcVar.g2 = bm.M(64.0f) + getMeasuredHeight();
                ylcVar.f2.G();
                boolean z4 = this.M;
                boolean z5 = ylcVar.d;
                if (z4 != z5) {
                    this.M = z5;
                    if (z5) {
                        dg9 dg9Var2 = ylcVar.j1;
                        pb6 pb6Var2 = new pb6(ylcVar.getContext(), 2, 0.6f);
                        pb6Var2.a = 1;
                        pb6Var2.p = bm.M(36.0f);
                        dg9Var2.getLayoutManager().v0(pb6Var2);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
