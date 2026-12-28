package defpackage;

import java.util.List;
public final class zn0 implements wb4 {
    public final byte a;
    public final pua b;

    public zn0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new pua(35152, 2, "image/png");
                return;
            default:
                this.b = new pua(16973, 2, "image/bmp");
                return;
        }
    }

    @Override
    public final wb4 a() {
        byte b = this.a;
        return this;
    }

    @Override
    public final int b(xb4 xb4Var, o31 o31Var) {
        byte b = this.a;
        pua puaVar = this.b;
        switch (b) {
            case 0:
                return puaVar.b(xb4Var, o31Var);
            default:
                return puaVar.b(xb4Var, o31Var);
        }
    }

    @Override
    public final boolean c(xb4 xb4Var) {
        byte b = this.a;
        pua puaVar = this.b;
        switch (b) {
            case 0:
                return puaVar.c(xb4Var);
            default:
                return puaVar.c(xb4Var);
        }
    }

    @Override
    public final void d(long j, long j2) {
        byte b = this.a;
        pua puaVar = this.b;
        switch (b) {
            case 0:
                puaVar.d(j, j2);
                return;
            default:
                puaVar.d(j, j2);
                return;
        }
    }

    @Override
    public final List e() {
        byte b = this.a;
        xr4 xr4Var = dv5.b;
        return oh9.e;
    }

    @Override
    public final void f(yb4 yb4Var) {
        byte b = this.a;
        pua puaVar = this.b;
        switch (b) {
            case 0:
                puaVar.f(yb4Var);
                return;
            default:
                puaVar.f(yb4Var);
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
