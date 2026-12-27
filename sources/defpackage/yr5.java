package defpackage;

import java.util.List;
public final class yr5 implements mf4 {
    public of4 b;
    public pg3 c;
    public gl2 d;
    public nv7 e;
    public int g;
    public long h;
    public int i;
    public final te8 a = new te8(16);
    public long j = -1;
    public byte f = 0;

    @Override
    public final int b(nf4 nf4Var, q41 q41Var) {
        while (true) {
            byte b = this.f;
            if (b != 0) {
                if (b != 1) {
                    if (b != 2) {
                        if (b != 3) {
                            if (b == 4) {
                                return -1;
                            }
                            dld.a();
                            return 0;
                        }
                        if (this.d == null || nf4Var != this.c) {
                            pg3 pg3Var = (pg3) nf4Var;
                            this.c = pg3Var;
                            this.d = new gl2(pg3Var, this.j);
                        }
                        nv7 nv7Var = this.e;
                        nv7Var.getClass();
                        int b2 = nv7Var.b(this.d, q41Var);
                        if (b2 == 1) {
                            q41Var.a += this.j;
                        }
                        return b2;
                    }
                    if (this.e == null) {
                        this.e = new nv7(syb.E, 8);
                    }
                    gl2 gl2Var = new gl2((pg3) nf4Var, this.j);
                    this.d = gl2Var;
                    if (this.e.c(gl2Var)) {
                        nv7 nv7Var2 = this.e;
                        long j = this.j;
                        of4 of4Var = this.b;
                        of4Var.getClass();
                        nv7Var2.f(new gl2(j, of4Var, (byte) 10));
                        this.f = (byte) 3;
                    } else {
                        of4 of4Var2 = this.b;
                        of4Var2.getClass();
                        of4Var2.S();
                        this.b.F0(new if0(-9223372036854775807L));
                        this.f = (byte) 4;
                    }
                } else {
                    ((pg3) nf4Var).j((int) (this.h - this.i), false);
                    this.i = 0;
                    this.f = (byte) 0;
                }
            } else {
                int i = this.i;
                te8 te8Var = this.a;
                if (i == 0) {
                    if (!((pg3) nf4Var).d(te8Var.a, 0, 8, true)) {
                        of4 of4Var3 = this.b;
                        of4Var3.getClass();
                        of4Var3.S();
                        this.b.F0(new if0(-9223372036854775807L));
                        this.f = (byte) 4;
                        return -1;
                    }
                    this.i = 8;
                    te8Var.N(0);
                    this.h = te8Var.C();
                    this.g = te8Var.m();
                }
                long j2 = this.h;
                if (j2 == 1) {
                    ((pg3) nf4Var).d(te8Var.a, 8, 8, false);
                    this.i += 8;
                    j2 = te8Var.G();
                    this.h = j2;
                }
                if (this.g == 1836086884) {
                    long j3 = ((pg3) nf4Var).d;
                    this.j = j3;
                    long j4 = this.i;
                    cv7 cv7Var = new cv7(0L, j3 - j4, -9223372036854775807L, j3, j2 - j4);
                    of4 of4Var4 = this.b;
                    of4Var4.getClass();
                    z5e E0 = of4Var4.E0(1024, 4);
                    bx4 bx4Var = new bx4();
                    bx4Var.r = vt7.n("image/heic");
                    bx4Var.l = new mt7(cv7Var);
                    ayb.t(bx4Var, E0);
                    this.f = (byte) 2;
                } else {
                    this.f = (byte) 1;
                }
            }
        }
    }

    @Override
    public final boolean c(nf4 nf4Var) {
        return hwg.a((pg3) nf4Var, true);
    }

    @Override
    public final void d(long j, long j2) {
        if (j == 0) {
            this.f = (byte) 0;
            this.i = 0;
            this.j = -1L;
            if (this.e != null) {
                this.e = null;
            }
        } else if (this.f == 3) {
            nv7 nv7Var = this.e;
            nv7Var.getClass();
            nv7Var.d(j, j2);
        }
    }

    @Override
    public final List e() {
        vv4 vv4Var = t06.b;
        return tq9.e;
    }

    @Override
    public final void f(of4 of4Var) {
        this.b = of4Var;
    }

    @Override
    public final void release() {
        nv7 nv7Var = this.e;
        if (nv7Var != null) {
            nv7Var.getClass();
            this.e = null;
        }
    }

    @Override
    public final mf4 a() {
        return this;
    }
}
