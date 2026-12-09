package defpackage;

import java.io.IOException;
public final class wc3 {
    public final x41 a;
    public final ak9 b;
    public final fi0 c;
    public final s83 d;
    public final long e;
    public final long f;

    public wc3(long j, ak9 ak9Var, fi0 fi0Var, x41 x41Var, long j2, s83 s83Var) {
        this.e = j;
        this.b = ak9Var;
        this.c = fi0Var;
        this.f = j2;
        this.a = x41Var;
        this.d = s83Var;
    }

    public final wc3 a(long j, ak9 ak9Var) {
        long I;
        long j2;
        s83 b = this.b.b();
        s83 b2 = ak9Var.b();
        if (b != null && b2 != null && b.R() && b.X(j) != 0 && b2.X(j) != 0) {
            long X = b.X(j);
            long U = b.U();
            long e = b.e(U);
            long j3 = X + U;
            long j4 = j3 - 1;
            long j5 = b.j(j4, j) + b.e(j4);
            long U2 = b2.U();
            long e2 = b2.e(U2);
            int i = (j5 > e2 ? 1 : (j5 == e2 ? 0 : -1));
            long j6 = this.f;
            if (i == 0) {
                j2 = (j3 - U2) + j6;
            } else if (i >= 0) {
                if (e2 < e) {
                    I = j6 - (b2.I(e, j) - U);
                } else {
                    I = (b.I(e2, j) - U2) + j6;
                }
                j2 = I;
            } else {
                throw new IOException();
            }
            return new wc3(j, ak9Var, this.c, this.a, j2, b2);
        }
        return new wc3(j, ak9Var, this.c, this.a, this.f, b2);
    }

    public final long b(long j) {
        s83 s83Var = this.d;
        s83Var.getClass();
        long j2 = this.e;
        s83Var.getClass();
        return (s83Var.Z(j2, j) + (s83Var.r(j2, j) + this.f)) - 1;
    }

    public final long c() {
        s83 s83Var = this.d;
        s83Var.getClass();
        return s83Var.X(this.e);
    }

    public final long d(long j) {
        long e = e(j);
        s83 s83Var = this.d;
        s83Var.getClass();
        return s83Var.j(j - this.f, this.e) + e;
    }

    public final long e(long j) {
        s83 s83Var = this.d;
        s83Var.getClass();
        return s83Var.e(j - this.f);
    }

    public final boolean f(long j, long j2) {
        s83 s83Var = this.d;
        s83Var.getClass();
        if (!s83Var.R() && j2 != -9223372036854775807L && d(j) > j2) {
            return false;
        }
        return true;
    }
}
