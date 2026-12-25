package defpackage;

import org.telegram.ui.o;
public final class xv extends hof {
    public final byte a;
    public final o b;

    public xv(o oVar, byte b) {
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
                h01 h01Var = oVar.M;
                if (h01Var != null) {
                    h01Var.F0 = z;
                    return;
                }
                return;
        }
    }

    @Override
    public final void b() {
        switch (this.a) {
            case 0:
                if (cn.G3()) {
                    new b61(this.b.k0, null).i(uo6.M0(2131743643, null)).j();
                    return;
                }
                return;
            default:
                return;
        }
    }
}
