package defpackage;

import java.util.List;
public final class zl0 implements n84 {
    public final byte a;
    public final xoa b;

    public zl0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new xoa(35152, 2, "image/png");
                return;
            default:
                this.b = new xoa(16973, 2, "image/bmp");
                return;
        }
    }

    @Override
    public final n84 a() {
        byte b = this.a;
        return this;
    }

    @Override
    public final int b(o84 o84Var, w11 w11Var) {
        byte b = this.a;
        xoa xoaVar = this.b;
        switch (b) {
            case 0:
                return xoaVar.b(o84Var, w11Var);
            default:
                return xoaVar.b(o84Var, w11Var);
        }
    }

    @Override
    public final boolean c(o84 o84Var) {
        byte b = this.a;
        xoa xoaVar = this.b;
        switch (b) {
            case 0:
                return xoaVar.c(o84Var);
            default:
                return xoaVar.c(o84Var);
        }
    }

    @Override
    public final void d(long j, long j2) {
        byte b = this.a;
        xoa xoaVar = this.b;
        switch (b) {
            case 0:
                xoaVar.d(j, j2);
                return;
            default:
                xoaVar.d(j, j2);
                return;
        }
    }

    @Override
    public final List e() {
        byte b = this.a;
        mp5 mp5Var = op5.b;
        return rb9.e;
    }

    @Override
    public final void f(p84 p84Var) {
        byte b = this.a;
        xoa xoaVar = this.b;
        switch (b) {
            case 0:
                xoaVar.f(p84Var);
                return;
            default:
                xoaVar.f(p84Var);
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
