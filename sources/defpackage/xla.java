package defpackage;

import android.content.Context;
public final class xla extends wla {
    public final yla H;

    public xla(yla ylaVar, Context context, int i) {
        super(ylaVar.e, context, i, false);
        this.H = ylaVar;
    }

    @Override
    public final void f() {
        boolean z;
        super.f();
        yla ylaVar = this.H;
        zla zlaVar = ylaVar.e;
        int i = ylaVar.a;
        int[] iArr = zla.t2;
        uka P = zlaVar.P(i);
        if (P != null && P.n.getVisibility() == 0) {
            ylaVar.d.f();
        }
        if (P != null) {
            qja qjaVar = P.w;
            s8b s8bVar = this.s;
            if (s8bVar != null && (s8bVar.k() || (zlaVar.d0() && this.s.g() > 0))) {
                z = true;
            } else {
                z = false;
            }
            qjaVar.e(z, true);
        }
    }
}
