package defpackage;

import java.util.List;
public final class xm0 implements ea4 {
    public final byte a;
    public final nta b;

    public xm0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new nta(35152, 2, "image/png");
                return;
            default:
                this.b = new nta(16973, 2, "image/bmp");
                return;
        }
    }

    @Override
    public final ea4 a() {
        byte b = this.a;
        return this;
    }

    @Override
    public final int b(fa4 fa4Var, u21 u21Var) {
        byte b = this.a;
        nta ntaVar = this.b;
        switch (b) {
            case 0:
                return ntaVar.b(fa4Var, u21Var);
            default:
                return ntaVar.b(fa4Var, u21Var);
        }
    }

    @Override
    public final boolean c(fa4 fa4Var) {
        byte b = this.a;
        nta ntaVar = this.b;
        switch (b) {
            case 0:
                return ntaVar.c(fa4Var);
            default:
                return ntaVar.c(fa4Var);
        }
    }

    @Override
    public final void d(long j, long j2) {
        byte b = this.a;
        nta ntaVar = this.b;
        switch (b) {
            case 0:
                ntaVar.d(j, j2);
                return;
            default:
                ntaVar.d(j, j2);
                return;
        }
    }

    @Override
    public final List e() {
        byte b = this.a;
        ps5 ps5Var = rs5.b;
        return yf9.e;
    }

    @Override
    public final void f(ga4 ga4Var) {
        byte b = this.a;
        nta ntaVar = this.b;
        switch (b) {
            case 0:
                ntaVar.f(ga4Var);
                return;
            default:
                ntaVar.f(ga4Var);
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
