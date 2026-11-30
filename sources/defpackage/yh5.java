package defpackage;

import java.util.List;
public final class yh5 implements p84 {
    public r84 b;
    public ob3 c;
    public ih2 d;
    public kk7 e;
    public int g;
    public long h;
    public int i;
    public final i18 a = new i18(16);
    public long j = -1;
    public byte f = 0;

    @Override
    public final int b(q84 q84Var, w11 w11Var) {
        while (true) {
            byte b = this.f;
            if (b != 0) {
                if (b != 1) {
                    if (b != 2) {
                        if (b != 3) {
                            if (b == 4) {
                                return -1;
                            }
                            llb.c();
                            return 0;
                        }
                        if (this.d == null || q84Var != this.c) {
                            ob3 ob3Var = (ob3) q84Var;
                            this.c = ob3Var;
                            this.d = new ih2(ob3Var, this.j);
                        }
                        kk7 kk7Var = this.e;
                        kk7Var.getClass();
                        int b2 = kk7Var.b(this.d, w11Var);
                        if (b2 == 1) {
                            w11Var.a += this.j;
                        }
                        return b2;
                    }
                    if (this.e == null) {
                        this.e = new kk7(nib.B, 8);
                    }
                    ih2 ih2Var = new ih2((ob3) q84Var, this.j);
                    this.d = ih2Var;
                    if (this.e.c(ih2Var)) {
                        kk7 kk7Var2 = this.e;
                        long j = this.j;
                        r84 r84Var = this.b;
                        r84Var.getClass();
                        kk7Var2.f(new ih2(j, r84Var, (byte) 7));
                        this.f = (byte) 3;
                    } else {
                        r84 r84Var2 = this.b;
                        r84Var2.getClass();
                        r84Var2.C();
                        this.b.m0(new qc0(-9223372036854775807L));
                        this.f = (byte) 4;
                    }
                } else {
                    ((ob3) q84Var).m((int) (this.h - this.i), false);
                    this.i = 0;
                    this.f = (byte) 0;
                }
            } else {
                int i = this.i;
                i18 i18Var = this.a;
                if (i == 0) {
                    if (!((ob3) q84Var).c(i18Var.a, 0, 8, true)) {
                        r84 r84Var3 = this.b;
                        r84Var3.getClass();
                        r84Var3.C();
                        this.b.m0(new qc0(-9223372036854775807L));
                        this.f = (byte) 4;
                        return -1;
                    }
                    this.i = 8;
                    i18Var.N(0);
                    this.h = i18Var.C();
                    this.g = i18Var.m();
                }
                long j2 = this.h;
                if (j2 == 1) {
                    ((ob3) q84Var).c(i18Var.a, 8, 8, false);
                    this.i += 8;
                    j2 = i18Var.G();
                    this.h = j2;
                }
                if (this.g == 1836086884) {
                    long j3 = ((ob3) q84Var).d;
                    this.j = j3;
                    long j4 = this.i;
                    zj7 zj7Var = new zj7(0L, j3 - j4, -9223372036854775807L, j3, j2 - j4);
                    r84 r84Var4 = this.b;
                    r84Var4.getClass();
                    v5c e0 = r84Var4.e0(1024, 4);
                    mp4 mp4Var = new mp4();
                    mp4Var.r = oi7.n("image/heic");
                    mp4Var.l = new fi7(zj7Var);
                    irb.w(mp4Var, e0);
                    this.f = (byte) 2;
                } else {
                    this.f = (byte) 1;
                }
            }
        }
    }

    @Override
    public final boolean c(q84 q84Var) {
        return yse.a((ob3) q84Var, true);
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
            kk7 kk7Var = this.e;
            kk7Var.getClass();
            kk7Var.d(j, j2);
        }
    }

    @Override
    public final List e() {
        qq5 qq5Var = sq5.b;
        return yc9.e;
    }

    @Override
    public final void f(r84 r84Var) {
        this.b = r84Var;
    }

    @Override
    public final void release() {
        kk7 kk7Var = this.e;
        if (kk7Var != null) {
            kk7Var.getClass();
            this.e = null;
        }
    }

    @Override
    public final p84 a() {
        return this;
    }
}
