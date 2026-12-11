package defpackage;

import android.content.Context;
public final class z7b extends h8b {
    public final boolean n0;
    public final int o0;
    public final k8b p0;

    public z7b(k8b k8bVar, Context context, ewb ewbVar, boolean z, int i) {
        super(context, ewbVar);
        this.p0 = k8bVar;
        this.n0 = z;
        this.o0 = i;
    }

    @Override
    public final void e(int i) {
        long j = i;
        k8b k8bVar = this.p0;
        k8bVar.D0(j);
        l61 l61Var = k8bVar.s1;
        if (l61Var != null) {
            l61Var.i(t7b.a1(false, jh6.a0(null, null, 2131744623, jh6.E(j, ',')), k8bVar.I1), true, true);
        }
        if (this.n0) {
            hf6 hf6Var = k8bVar.w1;
            hf6Var.g = j;
            k8bVar.x1.set(hf6Var);
            int i2 = this.o0;
            f(ql5.b(i2, i, 3), ql5.b(i2, i, 4), true);
        }
    }

    @Override
    public final void setValue(int i) {
        super.setValue(i);
        if (this.n0) {
            int i2 = this.o0;
            f(ql5.b(i2, i, 3), ql5.b(i2, i, 4), true);
        }
    }
}
