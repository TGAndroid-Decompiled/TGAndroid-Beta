package defpackage;
public final class zn2 implements u67, t67 {
    public final u67 a;
    public final boolean b;
    public t67 c;
    public yn2[] d = new yn2[0];
    public long e;
    public boolean f;
    public boolean h;
    public long n;
    public long r;
    public long s;
    public bo2 w;
    public boolean x;

    public zn2(u67 u67Var, boolean z, long j, long j2, boolean z2) {
        long j3;
        this.a = u67Var;
        if (z) {
            j3 = j;
        } else {
            j3 = -9223372036854775807L;
        }
        this.e = j3;
        this.n = -9223372036854775807L;
        this.b = z2;
        c(j, j2);
    }

    public static void g(yi4 yi4Var, long j, long j2) {
        gx4 gx4Var = (gx4) yi4Var.c;
        gx4Var.getClass();
        int i = gx4Var.S;
        int i2 = gx4Var.R;
        if (i2 == 0 && i == 0) {
            return;
        }
        if (j != 0) {
            i2 = 0;
        }
        if (j2 != Long.MIN_VALUE) {
            i = 0;
        }
        fx4 a = gx4Var.a();
        a.Q = i2;
        a.R = i;
        yi4Var.c = new gx4(a);
    }

    @Override
    public final void R(zpa zpaVar) {
        u67 u67Var = (u67) zpaVar;
        t67 t67Var = this.c;
        t67Var.getClass();
        t67Var.R(this);
    }

    public final boolean a() {
        if (this.e != -9223372036854775807L && !this.f) {
            return true;
        }
        return false;
    }

    @Override
    public final long b(long j) {
        return Long.MIN_VALUE;
    }

    public final void c(long j, long j2) {
        boolean z;
        this.r = j;
        this.s = j2;
        if (this.b) {
            long b = this.a.b(j2);
            boolean z2 = true;
            if (b != Long.MIN_VALUE && b != j2) {
                z = false;
            } else {
                z = true;
            }
            tjf.r(z, "Period updating end positions not supported, %s!=%s", b, j2);
            if (b != j2) {
                z2 = false;
            }
            this.x = z2;
        }
    }

    @Override
    public final long d(defpackage.le4[] r18, boolean[] r19, defpackage.caa[] r20, boolean[] r21, long r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zn2.d(le4[], boolean[], caa[], boolean[], long):long");
    }

    @Override
    public final void e() {
        this.h = true;
        this.a.e();
    }

    @Override
    public final boolean f() {
        return this.a.f();
    }

    @Override
    public final long h() {
        long h = this.a.h();
        if (this.x) {
            long j = this.s;
            if (j != Long.MIN_VALUE && h != Long.MIN_VALUE) {
                return Math.min(j, h);
            }
        } else {
            if (h != Long.MIN_VALUE) {
                long j2 = this.s;
                if (j2 == Long.MIN_VALUE || h < j2) {
                }
            }
            return Long.MIN_VALUE;
        }
        return h;
    }

    @Override
    public final long i(long j, jga jgaVar) {
        long j2;
        long j3 = this.r;
        if (j == j3) {
            return j3;
        }
        long k = swc.k(jgaVar.a, 0L, j - j3);
        long j4 = jgaVar.b;
        long j5 = this.s;
        if (j5 == Long.MIN_VALUE) {
            j2 = Long.MAX_VALUE;
        } else {
            j2 = j5 - j;
        }
        long k2 = swc.k(j4, 0L, j2);
        if (k != jgaVar.a || k2 != jgaVar.b) {
            jgaVar = new jga(k, k2);
        }
        return this.a.i(j, jgaVar);
    }

    @Override
    public final void k() {
        bo2 bo2Var = this.w;
        if (bo2Var == null) {
            this.a.k();
            return;
        }
        throw bo2Var;
    }

    @Override
    public final long m(long j) {
        yn2[] yn2VarArr;
        this.e = -9223372036854775807L;
        for (yn2 yn2Var : this.d) {
            if (yn2Var != null) {
                yn2Var.c = false;
            }
        }
        long m = this.a.m(j);
        long j2 = this.r;
        long j3 = this.s;
        long max = Math.max(m, j2);
        if (j3 != Long.MIN_VALUE) {
            return Math.min(max, j3);
        }
        return max;
    }

    @Override
    public final void n(long j) {
        this.a.n(j);
    }

    @Override
    public final long p() {
        if (a()) {
            this.f = true;
            long j = this.e;
            this.e = -9223372036854775807L;
            this.n = j;
            long p = p();
            if (p != -9223372036854775807L) {
                return p;
            }
            return j;
        }
        long p2 = this.a.p();
        if (p2 != -9223372036854775807L) {
            long j2 = this.r;
            long j3 = this.s;
            long max = Math.max(p2, j2);
            if (j3 != Long.MIN_VALUE) {
                max = Math.min(max, j3);
            }
            if (max != this.n) {
                this.n = max;
                return max;
            }
        }
        return -9223372036854775807L;
    }

    @Override
    public final void q(t67 t67Var, long j) {
        this.c = t67Var;
        this.a.q(this, j);
    }

    @Override
    public final void r(u67 u67Var) {
        if (this.w != null) {
            return;
        }
        t67 t67Var = this.c;
        t67Var.getClass();
        t67Var.r(this);
    }

    @Override
    public final ilc s() {
        return this.a.s();
    }

    @Override
    public final boolean t(co6 co6Var) {
        return this.a.t(co6Var);
    }

    @Override
    public final long v() {
        long v = this.a.v();
        if (this.x) {
            long j = this.s;
            if (j != Long.MIN_VALUE && v != Long.MIN_VALUE) {
                return Math.min(j, v);
            }
        } else {
            if (v != Long.MIN_VALUE) {
                long j2 = this.s;
                if (j2 == Long.MIN_VALUE || v < j2) {
                }
            }
            return Long.MIN_VALUE;
        }
        return v;
    }

    @Override
    public final void w(long j) {
        this.a.w(j);
    }
}
