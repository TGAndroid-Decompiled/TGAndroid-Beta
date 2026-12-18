package defpackage;

import java.util.List;
public final class zn0 implements pe4 {
    public final byte a;
    public final b4b b;

    public zn0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new b4b(35152, 2, "image/png");
                return;
            default:
                this.b = new b4b(16973, 2, "image/bmp");
                return;
        }
    }

    @Override
    public final pe4 a() {
        byte b = this.a;
        return this;
    }

    @Override
    public final int b(qe4 qe4Var, w31 w31Var) {
        byte b = this.a;
        b4b b4bVar = this.b;
        switch (b) {
            case 0:
                return b4bVar.b(qe4Var, w31Var);
            default:
                return b4bVar.b(qe4Var, w31Var);
        }
    }

    @Override
    public final boolean c(qe4 qe4Var) {
        byte b = this.a;
        b4b b4bVar = this.b;
        switch (b) {
            case 0:
                return b4bVar.c(qe4Var);
            default:
                return b4bVar.c(qe4Var);
        }
    }

    @Override
    public final void d(long j, long j2) {
        byte b = this.a;
        b4b b4bVar = this.b;
        switch (b) {
            case 0:
                b4bVar.d(j, j2);
                return;
            default:
                b4bVar.d(j, j2);
                return;
        }
    }

    @Override
    public final List e() {
        byte b = this.a;
        xu4 xu4Var = uz5.b;
        return hp9.e;
    }

    @Override
    public final void f(re4 re4Var) {
        byte b = this.a;
        b4b b4bVar = this.b;
        switch (b) {
            case 0:
                b4bVar.f(re4Var);
                return;
            default:
                b4bVar.f(re4Var);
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
