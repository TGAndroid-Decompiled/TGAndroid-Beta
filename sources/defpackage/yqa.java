package defpackage;

import android.content.Context;
public final class yqa extends nsa {
    public final qsa H;

    public yqa(qsa qsaVar, Context context) {
        super(qsaVar, context, 0, false);
        this.H = qsaVar;
    }

    @Override
    public final void f() {
        boolean z;
        super.f();
        qsa qsaVar = this.H;
        kra R = qsaVar.R(8);
        if (R != null && R.n.getVisibility() == 0) {
            qsaVar.g0.f();
        }
        if (R != null) {
            fqa fqaVar = R.w;
            ufb ufbVar = this.s;
            if (ufbVar != null && (ufbVar.k() || (qsaVar.f0() && this.s.g() > 0))) {
                z = true;
            } else {
                z = false;
            }
            fqaVar.e(z, true);
        }
    }
}
