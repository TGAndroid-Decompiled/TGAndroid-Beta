package defpackage;

import android.content.Context;
public final class yoa extends lqa {
    public final oqa H;

    public yoa(oqa oqaVar, Context context) {
        super(oqaVar, context, 0, false);
        this.H = oqaVar;
    }

    @Override
    public final void f() {
        boolean z;
        super.f();
        oqa oqaVar = this.H;
        jpa R = oqaVar.R(8);
        if (R != null && R.n.getVisibility() == 0) {
            oqaVar.g0.f();
        }
        if (R != null) {
            foa foaVar = R.w;
            odb odbVar = this.s;
            if (odbVar != null && (odbVar.k() || (oqaVar.f0() && this.s.g() > 0))) {
                z = true;
            } else {
                z = false;
            }
            foaVar.e(z, true);
        }
    }
}
