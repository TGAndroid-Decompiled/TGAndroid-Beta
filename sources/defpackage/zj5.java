package defpackage;

import java.util.List;
public final class zj5 implements ea4 {
    public ga4 b;
    public bd3 c;
    public oi2 d;
    public mm7 e;
    public int g;
    public long h;
    public int i;
    public final l48 a = new l48(16);
    public long j = -1;
    public byte f = 0;

    @Override
    public final int b(fa4 fa4Var, u21 u21Var) {
        while (true) {
            byte b = this.f;
            if (b != 0) {
                if (b != 1) {
                    if (b != 2) {
                        if (b != 3) {
                            if (b == 4) {
                                return -1;
                            }
                            xob.b();
                            return 0;
                        }
                        if (this.d == null || fa4Var != this.c) {
                            bd3 bd3Var = (bd3) fa4Var;
                            this.c = bd3Var;
                            this.d = new oi2(bd3Var, this.j);
                        }
                        mm7 mm7Var = this.e;
                        mm7Var.getClass();
                        int b2 = mm7Var.b(this.d, u21Var);
                        if (b2 == 1) {
                            u21Var.a += this.j;
                        }
                        return b2;
                    }
                    if (this.e == null) {
                        this.e = new mm7(zlb.B, 8);
                    }
                    oi2 oi2Var = new oi2((bd3) fa4Var, this.j);
                    this.d = oi2Var;
                    if (this.e.c(oi2Var)) {
                        mm7 mm7Var2 = this.e;
                        long j = this.j;
                        ga4 ga4Var = this.b;
                        ga4Var.getClass();
                        mm7Var2.f(new oi2(j, ga4Var, (byte) 8));
                        this.f = (byte) 3;
                    } else {
                        ga4 ga4Var2 = this.b;
                        ga4Var2.getClass();
                        ga4Var2.B();
                        this.b.m0(new od0(-9223372036854775807L));
                        this.f = (byte) 4;
                    }
                } else {
                    ((bd3) fa4Var).l((int) (this.h - this.i), false);
                    this.i = 0;
                    this.f = (byte) 0;
                }
            } else {
                int i = this.i;
                l48 l48Var = this.a;
                if (i == 0) {
                    if (!((bd3) fa4Var).c(l48Var.a, 0, 8, true)) {
                        ga4 ga4Var3 = this.b;
                        ga4Var3.getClass();
                        ga4Var3.B();
                        this.b.m0(new od0(-9223372036854775807L));
                        this.f = (byte) 4;
                        return -1;
                    }
                    this.i = 8;
                    l48Var.N(0);
                    this.h = l48Var.C();
                    this.g = l48Var.m();
                }
                long j2 = this.h;
                if (j2 == 1) {
                    ((bd3) fa4Var).c(l48Var.a, 8, 8, false);
                    this.i += 8;
                    j2 = l48Var.G();
                    this.h = j2;
                }
                if (this.g == 1836086884) {
                    long j3 = ((bd3) fa4Var).d;
                    this.j = j3;
                    long j4 = this.i;
                    bm7 bm7Var = new bm7(0L, j3 - j4, -9223372036854775807L, j3, j2 - j4);
                    ga4 ga4Var4 = this.b;
                    ga4Var4.getClass();
                    j9c e0 = ga4Var4.e0(1024, 4);
                    lr4 lr4Var = new lr4();
                    lr4Var.r = uk7.n("image/heic");
                    lr4Var.l = new lk7(bm7Var);
                    wub.w(lr4Var, e0);
                    this.f = (byte) 2;
                } else {
                    this.f = (byte) 1;
                }
            }
        }
    }

    @Override
    public final boolean c(fa4 fa4Var) {
        return qwe.a((bd3) fa4Var, true);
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
            mm7 mm7Var = this.e;
            mm7Var.getClass();
            mm7Var.d(j, j2);
        }
    }

    @Override
    public final List e() {
        ps5 ps5Var = rs5.b;
        return yf9.e;
    }

    @Override
    public final void f(ga4 ga4Var) {
        this.b = ga4Var;
    }

    @Override
    public final void release() {
        mm7 mm7Var = this.e;
        if (mm7Var != null) {
            mm7Var.getClass();
            this.e = null;
        }
    }

    @Override
    public final ea4 a() {
        return this;
    }
}
