package defpackage;

import android.content.Context;
public final class wma extends vma {
    public final xma H;

    public wma(xma xmaVar, Context context, int i) {
        super(xmaVar.e, context, i, false);
        this.H = xmaVar;
    }

    @Override
    public final void f() {
        boolean z;
        super.f();
        xma xmaVar = this.H;
        yma ymaVar = xmaVar.e;
        int i = xmaVar.a;
        int[] iArr = yma.t2;
        tla P = ymaVar.P(i);
        if (P != null && P.n.getVisibility() == 0) {
            xmaVar.d.f();
        }
        if (P != null) {
            pka pkaVar = P.w;
            s9b s9bVar = this.s;
            if (s9bVar != null && (s9bVar.k() || (ymaVar.d0() && this.s.g() > 0))) {
                z = true;
            } else {
                z = false;
            }
            pkaVar.e(z, true);
        }
    }
}
