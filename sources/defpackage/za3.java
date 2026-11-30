package defpackage;

import java.io.IOException;
public final class za3 {
    public final p31 a;
    public final lf9 b;
    public final xg0 c;
    public final v63 d;
    public final long e;
    public final long f;

    public za3(long j, lf9 lf9Var, xg0 xg0Var, p31 p31Var, long j2, v63 v63Var) {
        this.e = j;
        this.b = lf9Var;
        this.c = xg0Var;
        this.f = j2;
        this.a = p31Var;
        this.d = v63Var;
    }

    public final za3 a(long j, lf9 lf9Var) {
        long G;
        long j2;
        v63 b = this.b.b();
        v63 b2 = lf9Var.b();
        if (b != null && b2 != null && b.N() && b.W(j) != 0 && b2.W(j) != 0) {
            long W = b.W(j);
            long T = b.T();
            long f = b.f(T);
            long j3 = W + T;
            long j4 = j3 - 1;
            long k = b.k(j4, j) + b.f(j4);
            long T2 = b2.T();
            long f2 = b2.f(T2);
            int i = (k > f2 ? 1 : (k == f2 ? 0 : -1));
            long j5 = this.f;
            if (i == 0) {
                j2 = (j3 - T2) + j5;
            } else if (i >= 0) {
                if (f2 < f) {
                    G = j5 - (b2.G(f, j) - T);
                } else {
                    G = (b.G(f2, j) - T2) + j5;
                }
                j2 = G;
            } else {
                throw new IOException();
            }
            return new za3(j, lf9Var, this.c, this.a, j2, b2);
        }
        return new za3(j, lf9Var, this.c, this.a, this.f, b2);
    }

    public final long b(long j) {
        v63 v63Var = this.d;
        v63Var.getClass();
        long j2 = this.e;
        v63Var.getClass();
        return (v63Var.Z(j2, j) + (v63Var.p(j2, j) + this.f)) - 1;
    }

    public final long c() {
        v63 v63Var = this.d;
        v63Var.getClass();
        return v63Var.W(this.e);
    }

    public final long d(long j) {
        long e = e(j);
        v63 v63Var = this.d;
        v63Var.getClass();
        return v63Var.k(j - this.f, this.e) + e;
    }

    public final long e(long j) {
        v63 v63Var = this.d;
        v63Var.getClass();
        return v63Var.f(j - this.f);
    }

    public final boolean f(long j, long j2) {
        v63 v63Var = this.d;
        v63Var.getClass();
        if (!v63Var.N() && j2 != -9223372036854775807L && d(j) > j2) {
            return false;
        }
        return true;
    }
}
