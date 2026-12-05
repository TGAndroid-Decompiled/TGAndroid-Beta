package defpackage;

import android.content.Context;
public final class z6b extends h7b {
    public final boolean n0;
    public final int o0;
    public final k7b p0;

    public z6b(k7b k7bVar, Context context, hvb hvbVar, boolean z, int i) {
        super(context, hvbVar);
        this.p0 = k7bVar;
        this.n0 = z;
        this.o0 = i;
    }

    @Override
    public final void e(int i) {
        long j = i;
        k7b k7bVar = this.p0;
        k7bVar.D0(j);
        b61 b61Var = k7bVar.s1;
        if (b61Var != null) {
            b61Var.i(t6b.Z0(false, ag6.a0(null, null, 2131744645, ag6.E(j, ',')), k7bVar.I1), true, true);
        }
        if (this.n0) {
            yd6 yd6Var = k7bVar.w1;
            yd6Var.g = j;
            k7bVar.x1.set(yd6Var);
            int i2 = this.o0;
            f(hk5.b(i2, i, 3), hk5.b(i2, i, 4), true);
        }
    }

    @Override
    public final void setValue(int i) {
        super.setValue(i);
        if (this.n0) {
            int i2 = this.o0;
            f(hk5.b(i2, i, 3), hk5.b(i2, i, 4), true);
        }
    }
}
