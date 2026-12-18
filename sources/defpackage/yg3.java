package defpackage;

import java.util.List;
public final class yg3 implements pe4 {
    public final byte a;
    public final Object b;

    public yg3() {
        this.a = (byte) 1;
        this.b = new fu7(wwb.E, 16);
    }

    @Override
    public final pe4 a() {
        switch (this.a) {
            case 0:
                return this;
            default:
                return (fu7) this.b;
        }
    }

    @Override
    public final int b(qe4 qe4Var, w31 w31Var) {
        switch (this.a) {
            case 0:
                if (((tf3) qe4Var).g(Integer.MAX_VALUE) == -1) {
                    return -1;
                }
                return 0;
            default:
                return ((fu7) this.b).b(qe4Var, w31Var);
        }
    }

    @Override
    public final boolean c(qe4 qe4Var) {
        switch (this.a) {
            case 0:
                return true;
            default:
                return ((fu7) this.b).c(qe4Var);
        }
    }

    @Override
    public final void d(long j, long j2) {
        switch (this.a) {
            case 0:
                return;
            default:
                ((fu7) this.b).d(j, j2);
                return;
        }
    }

    @Override
    public final List e() {
        switch (this.a) {
            case 0:
                xu4 xu4Var = uz5.b;
                return hp9.e;
            default:
                return ((fu7) this.b).m;
        }
    }

    @Override
    public final void f(re4 re4Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                rkc I1 = re4Var.I1(0, 3);
                re4Var.S1(new ke0(-9223372036854775807L));
                re4Var.E0();
                ew4 ew4Var = (ew4) obj;
                dw4 a = ew4Var.a();
                a.s = ns7.n("text/x-unknown");
                a.k = ew4Var.t;
                cyb.t(a, I1);
                return;
            default:
                ((fu7) obj).f(new kf8(re4Var, (byte) 19));
                return;
        }
    }

    @Override
    public final void release() {
        byte b = this.a;
    }

    public yg3(ew4 ew4Var) {
        this.a = (byte) 0;
        this.b = ew4Var;
    }

    private final void g() {
    }

    private final void h() {
    }

    private final void i(long j, long j2) {
    }
}
