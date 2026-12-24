package defpackage;

import java.util.List;
public final class zo0 implements tf4 {
    public final byte a;
    public final x5b b;

    public zo0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new x5b(35152, 2, "image/png");
                return;
            default:
                this.b = new x5b(16973, 2, "image/bmp");
                return;
        }
    }

    @Override
    public final tf4 a() {
        byte b = this.a;
        return this;
    }

    @Override
    public final int b(uf4 uf4Var, w41 w41Var) {
        byte b = this.a;
        x5b x5bVar = this.b;
        switch (b) {
            case 0:
                return x5bVar.b(uf4Var, w41Var);
            default:
                return x5bVar.b(uf4Var, w41Var);
        }
    }

    @Override
    public final boolean c(uf4 uf4Var) {
        byte b = this.a;
        x5b x5bVar = this.b;
        switch (b) {
            case 0:
                return x5bVar.c(uf4Var);
            default:
                return x5bVar.c(uf4Var);
        }
    }

    @Override
    public final void d(long j, long j2) {
        byte b = this.a;
        x5b x5bVar = this.b;
        switch (b) {
            case 0:
                x5bVar.d(j, j2);
                return;
            default:
                x5bVar.d(j, j2);
                return;
        }
    }

    @Override
    public final List e() {
        byte b = this.a;
        bw4 bw4Var = b16.b;
        return zq9.e;
    }

    @Override
    public final void f(vf4 vf4Var) {
        byte b = this.a;
        x5b x5bVar = this.b;
        switch (b) {
            case 0:
                x5bVar.f(vf4Var);
                return;
            default:
                x5bVar.f(vf4Var);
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
