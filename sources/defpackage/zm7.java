package defpackage;

import android.content.Context;
public final class zm7 extends t9a {
    public final byte L;
    public boolean M;
    public final mz0 N;

    public zm7(mz0 mz0Var, Context context, hvb hvbVar, byte b) {
        super(context, hvbVar);
        this.L = b;
        this.N = mz0Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.L;
        mz0 mz0Var = this.N;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                cn7 cn7Var = (cn7) mz0Var;
                cn7Var.c2 = pl.M(64.0f) + getMeasuredHeight();
                cn7Var.b2.G();
                boolean z2 = this.M;
                boolean z3 = cn7Var.d;
                if (z2 != z3) {
                    this.M = z3;
                    if (z3) {
                        td9 td9Var = cn7Var.j1;
                        i96 i96Var = new i96(cn7Var.getContext(), 2, 0.6f);
                        i96Var.a = 1;
                        i96Var.p = pl.M(36.0f);
                        td9Var.getLayoutManager().v0(i96Var);
                        return;
                    }
                    return;
                }
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                ijc ijcVar = (ijc) mz0Var;
                ijcVar.g2 = pl.M(64.0f) + getMeasuredHeight();
                ijcVar.f2.G();
                boolean z4 = this.M;
                boolean z5 = ijcVar.d;
                if (z4 != z5) {
                    this.M = z5;
                    if (z5) {
                        td9 td9Var2 = ijcVar.j1;
                        i96 i96Var2 = new i96(ijcVar.getContext(), 2, 0.6f);
                        i96Var2.a = 1;
                        i96Var2.p = pl.M(36.0f);
                        td9Var2.getLayoutManager().v0(i96Var2);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
