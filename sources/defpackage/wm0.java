package defpackage;

import java.util.List;
public final class wm0 implements fa4 {
    public final byte a;
    public final bsa b;

    public wm0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new bsa(35152, 2, "image/png");
                return;
            default:
                this.b = new bsa(16973, 2, "image/bmp");
                return;
        }
    }

    @Override
    public final fa4 a() {
        byte b = this.a;
        return this;
    }

    @Override
    public final int b(ga4 ga4Var, t21 t21Var) {
        byte b = this.a;
        bsa bsaVar = this.b;
        switch (b) {
            case 0:
                return bsaVar.b(ga4Var, t21Var);
            default:
                return bsaVar.b(ga4Var, t21Var);
        }
    }

    @Override
    public final boolean c(ga4 ga4Var) {
        byte b = this.a;
        bsa bsaVar = this.b;
        switch (b) {
            case 0:
                return bsaVar.c(ga4Var);
            default:
                return bsaVar.c(ga4Var);
        }
    }

    @Override
    public final void d(long j, long j2) {
        byte b = this.a;
        bsa bsaVar = this.b;
        switch (b) {
            case 0:
                bsaVar.d(j, j2);
                return;
            default:
                bsaVar.d(j, j2);
                return;
        }
    }

    @Override
    public final List e() {
        byte b = this.a;
        hs5 hs5Var = js5.b;
        return te9.e;
    }

    @Override
    public final void f(ha4 ha4Var) {
        byte b = this.a;
        bsa bsaVar = this.b;
        switch (b) {
            case 0:
                bsaVar.f(ha4Var);
                return;
            default:
                bsaVar.f(ha4Var);
                return;
        }
    }

    @Override
    public final void release() {
        byte b = this.a;
    }

    private final void g() {
    }

    private final void h() {
    }
}
