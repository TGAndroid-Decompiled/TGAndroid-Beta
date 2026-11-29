package defpackage;

import java.util.List;
public final class zm0 implements h94 {
    public final byte a;
    public final fpa b;

    public zm0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new fpa(35152, 2, "image/png");
                return;
            default:
                this.b = new fpa(16973, 2, "image/bmp");
                return;
        }
    }

    @Override
    public final h94 a() {
        byte b = this.a;
        return this;
    }

    @Override
    public final int b(i94 i94Var, v21 v21Var) {
        byte b = this.a;
        fpa fpaVar = this.b;
        switch (b) {
            case 0:
                return fpaVar.b(i94Var, v21Var);
            default:
                return fpaVar.b(i94Var, v21Var);
        }
    }

    @Override
    public final boolean c(i94 i94Var) {
        byte b = this.a;
        fpa fpaVar = this.b;
        switch (b) {
            case 0:
                return fpaVar.c(i94Var);
            default:
                return fpaVar.c(i94Var);
        }
    }

    @Override
    public final void d(long j, long j2) {
        byte b = this.a;
        fpa fpaVar = this.b;
        switch (b) {
            case 0:
                fpaVar.d(j, j2);
                return;
            default:
                fpaVar.d(j, j2);
                return;
        }
    }

    @Override
    public final List e() {
        byte b = this.a;
        iq5 iq5Var = kq5.b;
        return bc9.e;
    }

    @Override
    public final void f(j94 j94Var) {
        byte b = this.a;
        fpa fpaVar = this.b;
        switch (b) {
            case 0:
                fpaVar.f(j94Var);
                return;
            default:
                fpaVar.f(j94Var);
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
