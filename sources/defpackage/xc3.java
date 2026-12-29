package defpackage;

import java.io.IOException;
public final class xc3 {
    public final g51 a;
    public final tl9 b;
    public final wi0 c;
    public final k83 d;
    public final long e;
    public final long f;

    public xc3(long j, tl9 tl9Var, wi0 wi0Var, g51 g51Var, long j2, k83 k83Var) {
        this.e = j;
        this.b = tl9Var;
        this.c = wi0Var;
        this.f = j2;
        this.a = g51Var;
        this.d = k83Var;
    }

    public final xc3 a(long j, tl9 tl9Var) {
        long p0;
        long j2;
        k83 c = this.b.c();
        k83 c2 = tl9Var.c();
        if (c != null && c2 != null && c.K0() && c.N0(j) != 0 && c2.N0(j) != 0) {
            long N0 = c.N0(j);
            long M0 = c.M0();
            long b = c.b(M0);
            long j3 = N0 + M0;
            long j4 = j3 - 1;
            long q = c.q(j4, j) + c.b(j4);
            long M02 = c2.M0();
            long b2 = c2.b(M02);
            int i = (q > b2 ? 1 : (q == b2 ? 0 : -1));
            long j5 = this.f;
            if (i == 0) {
                j2 = (j3 - M02) + j5;
            } else if (i >= 0) {
                if (b2 < b) {
                    p0 = j5 - (c2.p0(b, j) - M0);
                } else {
                    p0 = (c.p0(b2, j) - M02) + j5;
                }
                j2 = p0;
            } else {
                throw new IOException();
            }
            return new xc3(j, tl9Var, this.c, this.a, j2, c2);
        }
        return new xc3(j, tl9Var, this.c, this.a, this.f, c2);
    }

    public final long b(long j) {
        k83 k83Var = this.d;
        k83Var.getClass();
        long j2 = this.e;
        k83Var.getClass();
        return (k83Var.i1(j2, j) + (k83Var.x(j2, j) + this.f)) - 1;
    }

    public final long c() {
        k83 k83Var = this.d;
        k83Var.getClass();
        return k83Var.N0(this.e);
    }

    public final long d(long j) {
        long e = e(j);
        k83 k83Var = this.d;
        k83Var.getClass();
        return k83Var.q(j - this.f, this.e) + e;
    }

    public final long e(long j) {
        k83 k83Var = this.d;
        k83Var.getClass();
        return k83Var.b(j - this.f);
    }

    public final boolean f(long j, long j2) {
        k83 k83Var = this.d;
        k83Var.getClass();
        if (!k83Var.K0() && j2 != -9223372036854775807L && d(j) > j2) {
            return false;
        }
        return true;
    }
}
