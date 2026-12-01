package defpackage;

import java.util.List;
public final class wi5 implements l94 {
    public n94 b;
    public ic3 c;
    public bi2 d;
    public ll7 e;
    public int g;
    public long h;
    public int i;
    public final m28 a = new m28(16);
    public long j = -1;
    public byte f = 0;

    @Override
    public final int b(m94 m94Var, h21 h21Var) {
        while (true) {
            byte b = this.f;
            if (b != 0) {
                if (b != 1) {
                    if (b != 2) {
                        if (b != 3) {
                            if (b == 4) {
                                return -1;
                            }
                            qmb.c();
                            return 0;
                        }
                        if (this.d == null || m94Var != this.c) {
                            ic3 ic3Var = (ic3) m94Var;
                            this.c = ic3Var;
                            this.d = new bi2(ic3Var, this.j);
                        }
                        ll7 ll7Var = this.e;
                        ll7Var.getClass();
                        int b2 = ll7Var.b(this.d, h21Var);
                        if (b2 == 1) {
                            h21Var.a += this.j;
                        }
                        return b2;
                    }
                    if (this.e == null) {
                        this.e = new ll7(sjb.B, 8);
                    }
                    bi2 bi2Var = new bi2((ic3) m94Var, this.j);
                    this.d = bi2Var;
                    if (this.e.c(bi2Var)) {
                        ll7 ll7Var2 = this.e;
                        long j = this.j;
                        n94 n94Var = this.b;
                        n94Var.getClass();
                        ll7Var2.f(new bi2(j, n94Var, (byte) 8));
                        this.f = (byte) 3;
                    } else {
                        n94 n94Var2 = this.b;
                        n94Var2.getClass();
                        n94Var2.B();
                        this.b.f0(new ad0(-9223372036854775807L));
                        this.f = (byte) 4;
                    }
                } else {
                    ((ic3) m94Var).l((int) (this.h - this.i), false);
                    this.i = 0;
                    this.f = (byte) 0;
                }
            } else {
                int i = this.i;
                m28 m28Var = this.a;
                if (i == 0) {
                    if (!((ic3) m94Var).c(m28Var.a, 0, 8, true)) {
                        n94 n94Var3 = this.b;
                        n94Var3.getClass();
                        n94Var3.B();
                        this.b.f0(new ad0(-9223372036854775807L));
                        this.f = (byte) 4;
                        return -1;
                    }
                    this.i = 8;
                    m28Var.N(0);
                    this.h = m28Var.C();
                    this.g = m28Var.m();
                }
                long j2 = this.h;
                if (j2 == 1) {
                    ((ic3) m94Var).c(m28Var.a, 8, 8, false);
                    this.i += 8;
                    j2 = m28Var.G();
                    this.h = j2;
                }
                if (this.g == 1836086884) {
                    long j3 = ((ic3) m94Var).d;
                    this.j = j3;
                    long j4 = this.i;
                    al7 al7Var = new al7(0L, j3 - j4, -9223372036854775807L, j3, j2 - j4);
                    n94 n94Var4 = this.b;
                    n94Var4.getClass();
                    a7c c0 = n94Var4.c0(1024, 4);
                    jq4 jq4Var = new jq4();
                    jq4Var.r = pj7.n("image/heic");
                    jq4Var.l = new gj7(al7Var);
                    nsb.w(jq4Var, c0);
                    this.f = (byte) 2;
                } else {
                    this.f = (byte) 1;
                }
            }
        }
    }

    @Override
    public final boolean c(m94 m94Var) {
        return bue.a((ic3) m94Var, true);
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
            ll7 ll7Var = this.e;
            ll7Var.getClass();
            ll7Var.d(j, j2);
        }
    }

    @Override
    public final List e() {
        nr5 nr5Var = pr5.b;
        return ce9.e;
    }

    @Override
    public final void f(n94 n94Var) {
        this.b = n94Var;
    }

    @Override
    public final void release() {
        ll7 ll7Var = this.e;
        if (ll7Var != null) {
            ll7Var.getClass();
            this.e = null;
        }
    }

    @Override
    public final l94 a() {
        return this;
    }
}
