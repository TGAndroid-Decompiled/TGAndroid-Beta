package defpackage;

import org.telegram.ui.o;
public final class xu extends anf {
    public final byte a;
    public final o b;

    public xu(o oVar, byte b) {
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
                jz0 jz0Var = oVar.M;
                if (jz0Var != null) {
                    jz0Var.F0 = z;
                    return;
                }
                return;
        }
    }

    @Override
    public final void b() {
        switch (this.a) {
            case 0:
                if (cm.F3()) {
                    new d51(this.b.k0, null).i(on6.M0(2131743714, null)).j();
                    return;
                }
                return;
            default:
                return;
        }
    }
}
