package defpackage;

import java.util.List;
public final class zn0 implements xb4 {
    public final byte a;
    public final jwa b;

    public zn0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new jwa(35152, 2, "image/png");
                return;
            default:
                this.b = new jwa(16973, 2, "image/bmp");
                return;
        }
    }

    @Override
    public final xb4 a() {
        byte b = this.a;
        return this;
    }

    @Override
    public final int b(yb4 yb4Var, p31 p31Var) {
        byte b = this.a;
        jwa jwaVar = this.b;
        switch (b) {
            case 0:
                return jwaVar.b(yb4Var, p31Var);
            default:
                return jwaVar.b(yb4Var, p31Var);
        }
    }

    @Override
    public final boolean c(yb4 yb4Var) {
        byte b = this.a;
        jwa jwaVar = this.b;
        switch (b) {
            case 0:
                return jwaVar.c(yb4Var);
            default:
                return jwaVar.c(yb4Var);
        }
    }

    @Override
    public final void d(long j, long j2) {
        byte b = this.a;
        jwa jwaVar = this.b;
        switch (b) {
            case 0:
                jwaVar.d(j, j2);
                return;
            default:
                jwaVar.d(j, j2);
                return;
        }
    }

    @Override
    public final List e() {
        byte b = this.a;
        yr4 yr4Var = fv5.b;
        return gj9.e;
    }

    @Override
    public final void f(zb4 zb4Var) {
        byte b = this.a;
        jwa jwaVar = this.b;
        switch (b) {
            case 0:
                jwaVar.f(zb4Var);
                return;
            default:
                jwaVar.f(zb4Var);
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
