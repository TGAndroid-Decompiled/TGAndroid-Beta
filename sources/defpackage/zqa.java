package defpackage;

import android.content.Context;
public final class zqa extends osa {
    public final rsa H;

    public zqa(rsa rsaVar, Context context) {
        super(rsaVar, context, 0, false);
        this.H = rsaVar;
    }

    @Override
    public final void f() {
        boolean z;
        super.f();
        rsa rsaVar = this.H;
        lra R = rsaVar.R(8);
        if (R != null && R.n.getVisibility() == 0) {
            rsaVar.g0.f();
        }
        if (R != null) {
            gqa gqaVar = R.w;
            vfb vfbVar = this.s;
            if (vfbVar != null && (vfbVar.k() || (rsaVar.f0() && this.s.g() > 0))) {
                z = true;
            } else {
                z = false;
            }
            gqaVar.e(z, true);
        }
    }
}
