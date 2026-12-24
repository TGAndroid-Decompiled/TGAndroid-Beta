package defpackage;

import android.content.Context;
public final class y1b extends x1b {
    public final z1b K;

    public y1b(z1b z1bVar, Context context, int i) {
        super(z1bVar.d, context, i, false);
        this.K = z1bVar;
    }

    @Override
    public final void f() {
        boolean z;
        super.f();
        z1b z1bVar = this.K;
        a2b a2bVar = z1bVar.d;
        int i = z1bVar.a;
        int[] iArr = a2b.i2;
        w0b Q = a2bVar.Q(i);
        if (Q != null) {
            uza uzaVar = Q.r;
            mpb mpbVar = this.s;
            if (mpbVar != null && (mpbVar.k() || (a2bVar.f0() && this.s.g() > 0))) {
                z = true;
            } else {
                z = false;
            }
            uzaVar.e(z, true);
        }
    }
}
