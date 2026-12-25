package defpackage;

import android.content.Context;
public final class y0b extends x0b {
    public final z0b K;

    public y0b(z0b z0bVar, Context context, int i) {
        super(z0bVar.d, context, i, false);
        this.K = z0bVar;
    }

    @Override
    public final void f() {
        boolean z;
        super.f();
        z0b z0bVar = this.K;
        a1b a1bVar = z0bVar.d;
        int i = z0bVar.a;
        int[] iArr = a1b.i2;
        wza Q = a1bVar.Q(i);
        if (Q != null) {
            uya uyaVar = Q.r;
            nob nobVar = this.s;
            if (nobVar != null && (nobVar.k() || (a1bVar.f0() && this.s.g() > 0))) {
                z = true;
            } else {
                z = false;
            }
            uyaVar.e(z, true);
        }
    }
}
