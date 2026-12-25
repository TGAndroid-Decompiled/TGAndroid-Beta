package defpackage;

import java.io.IOException;
public final class zf3 {
    public final m61 a;
    public final ns9 b;
    public final sj0 c;
    public final mb3 d;
    public final long e;
    public final long f;

    public zf3(long j, ns9 ns9Var, sj0 sj0Var, m61 m61Var, long j2, mb3 mb3Var) {
        this.e = j;
        this.b = ns9Var;
        this.c = sj0Var;
        this.f = j2;
        this.a = m61Var;
        this.d = mb3Var;
    }

    public final zf3 a(long j, ns9 ns9Var) {
        long A0;
        long j2;
        mb3 b = this.b.b();
        mb3 b2 = ns9Var.b();
        if (b != null && b2 != null && b.v1() && b.W1(j) != 0 && b2.W1(j) != 0) {
            long W1 = b.W1(j);
            long O1 = b.O1();
            long d = b.d(O1);
            long j3 = W1 + O1;
            long j4 = j3 - 1;
            long l = b.l(j4, j) + b.d(j4);
            long O12 = b2.O1();
            long d2 = b2.d(O12);
            int i = (l > d2 ? 1 : (l == d2 ? 0 : -1));
            long j5 = this.f;
            if (i == 0) {
                j2 = (j3 - O12) + j5;
            } else if (i >= 0) {
                if (d2 < d) {
                    A0 = j5 - (b2.A0(d, j) - O1);
                } else {
                    A0 = (b.A0(d2, j) - O12) + j5;
                }
                j2 = A0;
            } else {
                throw new IOException();
            }
            return new zf3(j, ns9Var, this.c, this.a, j2, b2);
        }
        return new zf3(j, ns9Var, this.c, this.a, this.f, b2);
    }

    public final long b(long j) {
        mb3 mb3Var = this.d;
        mb3Var.getClass();
        long j2 = this.e;
        mb3Var.getClass();
        return (mb3Var.Y1(j2, j) + (mb3Var.u(j2, j) + this.f)) - 1;
    }

    public final long c() {
        mb3 mb3Var = this.d;
        mb3Var.getClass();
        return mb3Var.W1(this.e);
    }

    public final long d(long j) {
        long e = e(j);
        mb3 mb3Var = this.d;
        mb3Var.getClass();
        return mb3Var.l(j - this.f, this.e) + e;
    }

    public final long e(long j) {
        mb3 mb3Var = this.d;
        mb3Var.getClass();
        return mb3Var.d(j - this.f);
    }

    public final boolean f(long j, long j2) {
        mb3 mb3Var = this.d;
        mb3Var.getClass();
        if (!mb3Var.v1() && j2 != -9223372036854775807L && d(j) > j2) {
            return false;
        }
        return true;
    }
}
