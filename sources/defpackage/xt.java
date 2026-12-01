package defpackage;

import org.telegram.ui.o;
public final class xt extends s5f {
    public final byte a;
    public final o b;

    public xt(o oVar, byte b) {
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
                    oVar.i0.h(false);
                    return;
                }
                return;
            default:
                yx0 yx0Var = oVar.J;
                if (yx0Var != null) {
                    yx0Var.C0 = z;
                    return;
                }
                return;
        }
    }

    @Override
    public final void b() {
        switch (this.a) {
            case 0:
                if (gl.D3()) {
                    new p31(this.b.h0, null).i(ue6.M0(2131743839, null)).j();
                    return;
                }
                return;
            default:
                return;
        }
    }
}
