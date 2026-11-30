package defpackage;

import java.util.List;
public final class zl0 implements p84 {
    public final byte a;
    public final eqa b;

    public zl0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new eqa(35152, 2, "image/png");
                return;
            default:
                this.b = new eqa(16973, 2, "image/bmp");
                return;
        }
    }

    @Override
    public final p84 a() {
        byte b = this.a;
        return this;
    }

    @Override
    public final int b(q84 q84Var, w11 w11Var) {
        byte b = this.a;
        eqa eqaVar = this.b;
        switch (b) {
            case 0:
                return eqaVar.b(q84Var, w11Var);
            default:
                return eqaVar.b(q84Var, w11Var);
        }
    }

    @Override
    public final boolean c(q84 q84Var) {
        byte b = this.a;
        eqa eqaVar = this.b;
        switch (b) {
            case 0:
                return eqaVar.c(q84Var);
            default:
                return eqaVar.c(q84Var);
        }
    }

    @Override
    public final void d(long j, long j2) {
        byte b = this.a;
        eqa eqaVar = this.b;
        switch (b) {
            case 0:
                eqaVar.d(j, j2);
                return;
            default:
                eqaVar.d(j, j2);
                return;
        }
    }

    @Override
    public final List e() {
        byte b = this.a;
        qq5 qq5Var = sq5.b;
        return yc9.e;
    }

    @Override
    public final void f(r84 r84Var) {
        byte b = this.a;
        eqa eqaVar = this.b;
        switch (b) {
            case 0:
                eqaVar.f(r84Var);
                return;
            default:
                eqaVar.f(r84Var);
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
