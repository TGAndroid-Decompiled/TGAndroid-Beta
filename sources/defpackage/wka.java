package defpackage;

import android.content.Context;
public final class wka extends zna {
    public final coa H;

    public wka(coa coaVar, Context context) {
        super(coaVar, context, 0, true);
        this.H = coaVar;
    }

    @Override
    public final void f() {
        boolean z;
        super.f();
        coa coaVar = this.H;
        wma P = coaVar.P(9);
        if (P != null && P.n.getVisibility() == 0) {
            coaVar.i0.f();
        }
        if (P != null) {
            sla slaVar = P.w;
            tab tabVar = this.s;
            if (tabVar != null && (tabVar.k() || (coaVar.d0() && this.s.g() > 0))) {
                z = true;
            } else {
                z = false;
            }
            slaVar.e(z, true);
        }
    }
}
