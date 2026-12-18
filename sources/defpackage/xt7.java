package defpackage;

import java.io.EOFException;
import java.util.List;
public final class xt7 implements pe4 {
    public static final tr7 w = new tr7((byte) 1);
    public final int a;
    public final long b;
    public final jd8 c;
    public final nu7 d;
    public final x25 e;
    public final ah3 f;
    public final eu3 g;
    public re4 h;
    public rkc i;
    public rkc j;
    public int k;
    public es7 l;
    public es7 m;
    public long n;
    public long o;
    public long p;
    public long q;
    public int r;
    public xfa s;
    public boolean t;
    public boolean u;
    public long v;

    public xt7(int i, long j) {
        this.a = i;
        this.b = j;
        this.c = new jd8(10);
        this.d = new Object();
        this.e = new x25();
        this.n = -9223372036854775807L;
        this.f = new ah3((byte) 15);
        eu3 eu3Var = new eu3();
        this.g = eu3Var;
        this.j = eu3Var;
        this.q = -1L;
    }

    @Override
    public final int b(defpackage.qe4 r50, defpackage.w31 r51) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xt7.b(qe4, w31):int");
    }

    @Override
    public final boolean c(qe4 qe4Var) {
        return j((tf3) qe4Var, true);
    }

    @Override
    public final void d(long j, long j2) {
        this.k = 0;
        this.n = -9223372036854775807L;
        this.o = 0L;
        this.r = 0;
        this.q = -1L;
        this.v = j2;
        xfa xfaVar = this.s;
        if (xfaVar instanceof t06) {
            rd rdVar = ((t06) xfaVar).d.b;
            int i = rdVar.b;
            if (i == 0 || j2 - rdVar.n0(i - 1) >= 100000) {
                this.u = true;
                this.j = this.g;
            }
        }
    }

    @Override
    public final List e() {
        xu4 xu4Var = uz5.b;
        return hp9.e;
    }

    @Override
    public final void f(re4 re4Var) {
        this.h = re4Var;
        rkc I1 = re4Var.I1(0, 1);
        this.i = I1;
        this.j = I1;
        this.h.E0();
    }

    public final fx2 g(tf3 tf3Var) {
        jd8 jd8Var = this.c;
        boolean z = false;
        tf3Var.l(jd8Var.a, 0, 4, false);
        jd8Var.N(0);
        int m = jd8Var.m();
        nu7 nu7Var = this.d;
        nu7Var.a(m);
        long j = tf3Var.c;
        long j2 = tf3Var.d;
        if ((this.a & 2) != 0) {
            z = true;
        }
        return new fx2(j, j2, nu7Var.f, nu7Var.c, z, true, -9223372036854775807L);
    }

    public final void h() {
        xfa xfaVar = this.s;
        if ((xfaVar instanceof fx2) && ((ex2) xfaVar).c()) {
            long j = this.q;
            if (j != -1 && j != this.s.a()) {
                fx2 fx2Var = (fx2) this.s;
                this.s = new fx2(this.q, fx2Var.b, fx2Var.e, fx2Var.c, fx2Var.g, false, fx2Var.i);
                re4 re4Var = this.h;
                re4Var.getClass();
                re4Var.S1(this.s);
                rkc rkcVar = this.i;
                rkcVar.getClass();
                rkcVar.d(this.s.h());
            }
        }
    }

    public final boolean i(defpackage.tf3 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xt7.i(tf3):boolean");
    }

    public final boolean j(tf3 tf3Var, boolean z) {
        int i;
        int i2;
        int a;
        boolean z2;
        boolean z3;
        yw5 yw5Var;
        tf3Var.f = 0;
        if (tf3Var.d == 0) {
            int i3 = this.a;
            if ((i3 & 8) == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if ((i3 & 16) != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!z2) {
                yw5Var = w;
            } else if (z3) {
                yw5Var = ax5.c;
            } else {
                yw5Var = null;
            }
            es7 J0 = this.f.J0(tf3Var, yw5Var, 131072);
            this.l = J0;
            if (J0 != null) {
                this.e.b(J0);
            }
            i = (int) tf3Var.m();
            if (!z) {
                tf3Var.h(i, false);
            }
            i2 = 0;
        } else {
            i = 0;
            i2 = 0;
        }
        int i4 = i2;
        int i5 = i4;
        while (true) {
            if (i(tf3Var)) {
                if (i4 <= 0) {
                    h();
                    throw new EOFException();
                }
            } else {
                jd8 jd8Var = this.c;
                jd8Var.N(0);
                int m = jd8Var.m();
                if ((i2 != 0 && ((-128000) & m) != (i2 & (-128000))) || (a = e1e.a(m)) == -1) {
                    int i6 = i5 + 1;
                    if (i5 == 131072) {
                        if (z) {
                            return false;
                        }
                        h();
                        throw new EOFException();
                    }
                    if (z) {
                        tf3Var.f = 0;
                        tf3Var.a(i + i6, false);
                    } else {
                        tf3Var.h(1, false);
                    }
                    i4 = 0;
                    i5 = i6;
                    i2 = 0;
                } else {
                    i4++;
                    if (i4 == 1) {
                        this.d.a(m);
                        i2 = m;
                    } else if (i4 == 4) {
                        break;
                    }
                    tf3Var.a(a - 4, false);
                }
            }
        }
        if (z) {
            tf3Var.h(i + i5, false);
        } else {
            tf3Var.f = 0;
        }
        this.k = i2;
        return true;
    }

    @Override
    public final pe4 a() {
        return this;
    }

    @Override
    public final void release() {
    }

    public xt7(int i) {
        this(i, -9223372036854775807L);
    }
}
