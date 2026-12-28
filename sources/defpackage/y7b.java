package defpackage;

import android.content.Context;
public final class y7b extends g8b {
    public final boolean q0;
    public final int r0;
    public final j8b s0;

    public y7b(j8b j8bVar, Context context, wie wieVar, boolean z, int i) {
        super(context, wieVar);
        this.s0 = j8bVar;
        this.q0 = z;
        this.r0 = i;
    }

    @Override
    public final void e(int i) {
        long j = i;
        j8b j8bVar = this.s0;
        j8bVar.E0(j);
        v61 v61Var = j8bVar.v1;
        if (v61Var != null) {
            v61Var.i(s7b.h1(false, ki6.a0(null, null, 2131744500, ki6.E(j, ',')), j8bVar.L1), true, true);
        }
        if (this.q0) {
            ig6 ig6Var = j8bVar.z1;
            ig6Var.g = j;
            j8bVar.A1.set(ig6Var);
            int i2 = this.r0;
            f(rm5.b(i2, i, 3), rm5.b(i2, i, 4), true);
        }
    }

    @Override
    public final void setValue(int i) {
        super.setValue(i);
        if (this.q0) {
            int i2 = this.r0;
            f(rm5.b(i2, i, 3), rm5.b(i2, i, 4), true);
        }
    }
}
