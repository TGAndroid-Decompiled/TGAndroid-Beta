package defpackage;

import java.util.List;
public final class yo0 implements rf4 {
    public final byte a;
    public final y4b b;

    public yo0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new y4b(35152, 2, "image/png");
                return;
            default:
                this.b = new y4b(16973, 2, "image/bmp");
                return;
        }
    }

    @Override
    public final rf4 a() {
        byte b = this.a;
        return this;
    }

    @Override
    public final int b(sf4 sf4Var, u41 u41Var) {
        byte b = this.a;
        y4b y4bVar = this.b;
        switch (b) {
            case 0:
                return y4bVar.b(sf4Var, u41Var);
            default:
                return y4bVar.b(sf4Var, u41Var);
        }
    }

    @Override
    public final boolean c(sf4 sf4Var) {
        byte b = this.a;
        y4b y4bVar = this.b;
        switch (b) {
            case 0:
                return y4bVar.c(sf4Var);
            default:
                return y4bVar.c(sf4Var);
        }
    }

    @Override
    public final void d(long j, long j2) {
        byte b = this.a;
        y4b y4bVar = this.b;
        switch (b) {
            case 0:
                y4bVar.d(j, j2);
                return;
            default:
                y4bVar.d(j, j2);
                return;
        }
    }

    @Override
    public final List e() {
        byte b = this.a;
        zv4 zv4Var = x06.b;
        return zp9.e;
    }

    @Override
    public final void f(tf4 tf4Var) {
        byte b = this.a;
        y4b y4bVar = this.b;
        switch (b) {
            case 0:
                y4bVar.f(tf4Var);
                return;
            default:
                y4bVar.f(tf4Var);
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
