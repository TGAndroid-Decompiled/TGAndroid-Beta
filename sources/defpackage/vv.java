package defpackage;

import org.telegram.ui.o;
public final class vv extends f9h {
    public final byte a;
    public final o b;

    public vv(o oVar, byte b) {
        this.a = b;
        this.b = oVar;
    }

    @Override
    public final void a(boolean z) {
        byte b = this.a;
        o oVar = this.b;
        switch (b) {
            case 0:
                if (z) {
                    oVar.l0.h(false);
                    return;
                }
                return;
            default:
                d01 d01Var = oVar.M;
                if (d01Var != null) {
                    d01Var.F0 = z;
                    return;
                }
                return;
        }
    }

    @Override
    public final void b() {
        switch (this.a) {
            case 0:
                if (an.H3()) {
                    new x51(this.b.k0, null).i(qo6.M0(2131743643, null)).j();
                    return;
                }
                return;
            default:
                return;
        }
    }
}
