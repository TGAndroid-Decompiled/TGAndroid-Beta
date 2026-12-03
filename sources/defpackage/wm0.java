package defpackage;

import java.util.List;
public final class wm0 implements ea4 {
    public final byte a;
    public final asa b;

    public wm0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new asa(35152, 2, "image/png");
                return;
            default:
                this.b = new asa(16973, 2, "image/bmp");
                return;
        }
    }

    @Override
    public final ea4 a() {
        byte b = this.a;
        return this;
    }

    @Override
    public final int b(fa4 fa4Var, t21 t21Var) {
        byte b = this.a;
        asa asaVar = this.b;
        switch (b) {
            case 0:
                return asaVar.b(fa4Var, t21Var);
            default:
                return asaVar.b(fa4Var, t21Var);
        }
    }

    @Override
    public final boolean c(fa4 fa4Var) {
        byte b = this.a;
        asa asaVar = this.b;
        switch (b) {
            case 0:
                return asaVar.c(fa4Var);
            default:
                return asaVar.c(fa4Var);
        }
    }

    @Override
    public final void d(long j, long j2) {
        byte b = this.a;
        asa asaVar = this.b;
        switch (b) {
            case 0:
                asaVar.d(j, j2);
                return;
            default:
                asaVar.d(j, j2);
                return;
        }
    }

    @Override
    public final List e() {
        byte b = this.a;
        gs5 gs5Var = is5.b;
        return se9.e;
    }

    @Override
    public final void f(ga4 ga4Var) {
        byte b = this.a;
        asa asaVar = this.b;
        switch (b) {
            case 0:
                asaVar.f(ga4Var);
                return;
            default:
                asaVar.f(ga4Var);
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
