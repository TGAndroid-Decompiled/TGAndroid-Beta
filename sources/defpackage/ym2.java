package defpackage;
public final class ym2 implements x57, w57 {
    public final x57 a;
    public final boolean b;
    public w57 c;
    public xm2[] d = new xm2[0];
    public long e;
    public boolean f;
    public boolean h;
    public long n;
    public long r;
    public long s;
    public an2 w;
    public boolean x;

    public ym2(x57 x57Var, boolean z, long j, long j2, boolean z2) {
        long j3;
        this.a = x57Var;
        if (z) {
            j3 = j;
        } else {
            j3 = -9223372036854775807L;
        }
        this.e = j3;
        this.n = -9223372036854775807L;
        this.b = z2;
        b(j, j2);
    }

    public static void d(bb4 bb4Var, long j, long j2) {
        ew4 ew4Var = (ew4) bb4Var.c;
        ew4Var.getClass();
        int i = ew4Var.S;
        int i2 = ew4Var.R;
        if (i2 == 0 && i == 0) {
            return;
        }
        if (j != 0) {
            i2 = 0;
        }
        if (j2 != Long.MIN_VALUE) {
            i = 0;
        }
        dw4 a = ew4Var.a();
        a.Q = i2;
        a.R = i;
        bb4Var.c = new ew4(a);
    }

    @Override
    public final void V(ipa ipaVar) {
        x57 x57Var = (x57) ipaVar;
        w57 w57Var = this.c;
        w57Var.getClass();
        w57Var.V(this);
    }

    public final boolean a() {
        if (this.e != -9223372036854775807L && !this.f) {
            return true;
        }
        return false;
    }

    public final void b(long j, long j2) {
        boolean z;
        this.r = j;
        this.s = j2;
        if (this.b) {
            long c = this.a.c(j2);
            boolean z2 = true;
            if (c != Long.MIN_VALUE && c != j2) {
                z = false;
            } else {
                z = true;
            }
            nif.r(z, "Period updating end positions not supported, %s!=%s", c, j2);
            if (c != j2) {
                z2 = false;
            }
            this.x = z2;
        }
    }

    @Override
    public final long c(long j) {
        return Long.MIN_VALUE;
    }

    @Override
    public final long e(defpackage.id4[] r18, boolean[] r19, defpackage.o9a[] r20, boolean[] r21, long r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ym2.e(id4[], boolean[], o9a[], boolean[], long):long");
    }

    @Override
    public final boolean f() {
        return this.a.f();
    }

    @Override
    public final void h() {
        this.h = true;
        this.a.h();
    }

    @Override
    public final long i() {
        long i = this.a.i();
        if (this.x) {
            long j = this.s;
            if (j != Long.MIN_VALUE && i != Long.MIN_VALUE) {
                return Math.min(j, i);
            }
        } else {
            if (i != Long.MIN_VALUE) {
                long j2 = this.s;
                if (j2 == Long.MIN_VALUE || i < j2) {
                }
            }
            return Long.MIN_VALUE;
        }
        return i;
    }

    @Override
    public final long j(long j, tfa tfaVar) {
        long j2;
        long j3 = this.r;
        if (j == j3) {
            return j3;
        }
        long k = ovc.k(tfaVar.a, 0L, j - j3);
        long j4 = tfaVar.b;
        long j5 = this.s;
        if (j5 == Long.MIN_VALUE) {
            j2 = Long.MAX_VALUE;
        } else {
            j2 = j5 - j;
        }
        long k2 = ovc.k(j4, 0L, j2);
        if (k != tfaVar.a || k2 != tfaVar.b) {
            tfaVar = new tfa(k, k2);
        }
        return this.a.j(j, tfaVar);
    }

    @Override
    public final void l() {
        an2 an2Var = this.w;
        if (an2Var == null) {
            this.a.l();
            return;
        }
        throw an2Var;
    }

    @Override
    public final long m(long j) {
        xm2[] xm2VarArr;
        this.e = -9223372036854775807L;
        for (xm2 xm2Var : this.d) {
            if (xm2Var != null) {
                xm2Var.c = false;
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
    public final long q() {
        if (a()) {
            this.f = true;
            long j = this.e;
            this.e = -9223372036854775807L;
            this.n = j;
            long q = q();
            if (q != -9223372036854775807L) {
                return q;
            }
            return j;
        }
        long q2 = this.a.q();
        if (q2 != -9223372036854775807L) {
            long j2 = this.r;
            long j3 = this.s;
            long max = Math.max(q2, j2);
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
    public final void r(x57 x57Var) {
        if (this.w != null) {
            return;
        }
        w57 w57Var = this.c;
        w57Var.getClass();
        w57Var.r(this);
    }

    @Override
    public final void s(w57 w57Var, long j) {
        this.c = w57Var;
        this.a.s(this, j);
    }

    @Override
    public final okc t() {
        return this.a.t();
    }

    @Override
    public final boolean u(wm6 wm6Var) {
        return this.a.u(wm6Var);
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
