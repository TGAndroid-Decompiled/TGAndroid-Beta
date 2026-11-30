package defpackage;

import org.telegram.ui.o;
public final class yt extends z2f {
    public final byte a;
    public final o b;

    public yt(o oVar, byte b) {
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
                nx0 nx0Var = oVar.J;
                if (nx0Var != null) {
                    nx0Var.E0 = z;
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
                    new e31(this.b.h0, null).i(sc6.M0(2131743839, null)).j();
                    return;
                }
                return;
            default:
                return;
        }
    }
}
