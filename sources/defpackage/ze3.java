package defpackage;

import java.util.List;
public final class ze3 implements wb4 {
    public final byte a;
    public final Object b;

    public ze3() {
        this.a = (byte) 1;
        this.b = new ko7(vmb.E, 16);
    }

    @Override
    public final wb4 a() {
        switch (this.a) {
            case 0:
                return this;
            default:
                return (ko7) this.b;
        }
    }

    @Override
    public final int b(xb4 xb4Var, o31 o31Var) {
        switch (this.a) {
            case 0:
                if (((sd3) xb4Var).f(Integer.MAX_VALUE) == -1) {
                    return -1;
                }
                return 0;
            default:
                return ((ko7) this.b).b(xb4Var, o31Var);
        }
    }

    @Override
    public final boolean c(xb4 xb4Var) {
        switch (this.a) {
            case 0:
                return true;
            default:
                return ((ko7) this.b).c(xb4Var);
        }
    }

    @Override
    public final void d(long j, long j2) {
        switch (this.a) {
            case 0:
                return;
            default:
                ((ko7) this.b).d(j, j2);
                return;
        }
    }

    @Override
    public final List e() {
        switch (this.a) {
            case 0:
                xr4 xr4Var = dv5.b;
                return oh9.e;
            default:
                return ((ko7) this.b).m;
        }
    }

    @Override
    public final void f(yb4 yb4Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                axe X0 = yb4Var.X0(0, 3);
                yb4Var.Z0(new pe0(-9223372036854775807L));
                yb4Var.n0();
                dt4 dt4Var = (dt4) obj;
                ct4 a = dt4Var.a();
                a.s = sm7.n("text/x-unknown");
                a.k = dt4Var.t;
                emb.u(a, X0);
                return;
            default:
                ((ko7) obj).f(new p77(yb4Var, (byte) 21));
                return;
        }
    }

    @Override
    public final void release() {
        byte b = this.a;
    }

    public ze3(dt4 dt4Var) {
        this.a = (byte) 0;
        this.b = dt4Var;
    }

    private final void g() {
    }

    private final void h() {
    }

    private final void i(long j, long j2) {
    }
}
