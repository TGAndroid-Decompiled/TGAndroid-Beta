package defpackage;

import android.content.Context;
public final class yna extends bra {
    public final era H;

    public yna(era eraVar, Context context) {
        super(eraVar, context, 0, true);
        this.H = eraVar;
    }

    @Override
    public final void f() {
        boolean z;
        super.f();
        era eraVar = this.H;
        ypa R = eraVar.R(9);
        if (R != null && R.n.getVisibility() == 0) {
            eraVar.i0.f();
        }
        if (R != null) {
            toa toaVar = R.w;
            feb febVar = this.s;
            if (febVar != null && (febVar.k() || (eraVar.f0() && this.s.g() > 0))) {
                z = true;
            } else {
                z = false;
            }
            toaVar.e(z, true);
        }
    }
}
