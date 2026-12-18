package defpackage;

import java.io.IOException;
public final class ye3 {
    public final o51 a;
    public final vr9 b;
    public final si0 c;
    public final ka3 d;
    public final long e;
    public final long f;

    public ye3(long j, vr9 vr9Var, si0 si0Var, o51 o51Var, long j2, ka3 ka3Var) {
        this.e = j;
        this.b = vr9Var;
        this.c = si0Var;
        this.f = j2;
        this.a = o51Var;
        this.d = ka3Var;
    }

    public final ye3 a(long j, vr9 vr9Var) {
        long n0;
        long j2;
        ka3 b = this.b.b();
        ka3 b2 = vr9Var.b();
        if (b != null && b2 != null && b.G0() && b.n1(j) != 0 && b2.n1(j) != 0) {
            long n1 = b.n1(j);
            long O0 = b.O0();
            long d = b.d(O0);
            long j3 = n1 + O0;
            long j4 = j3 - 1;
            long o = b.o(j4, j) + b.d(j4);
            long O02 = b2.O0();
            long d2 = b2.d(O02);
            int i = (o > d2 ? 1 : (o == d2 ? 0 : -1));
            long j5 = this.f;
            if (i == 0) {
                j2 = (j3 - O02) + j5;
            } else if (i >= 0) {
                if (d2 < d) {
                    n0 = j5 - (b2.n0(d, j) - O0);
                } else {
                    n0 = (b.n0(d2, j) - O02) + j5;
                }
                j2 = n0;
            } else {
                throw new IOException();
            }
            return new ye3(j, vr9Var, this.c, this.a, j2, b2);
        }
        return new ye3(j, vr9Var, this.c, this.a, this.f, b2);
    }

    public final long b(long j) {
        ka3 ka3Var = this.d;
        ka3Var.getClass();
        long j2 = this.e;
        ka3Var.getClass();
        return (ka3Var.o1(j2, j) + (ka3Var.C(j2, j) + this.f)) - 1;
    }

    public final long c() {
        ka3 ka3Var = this.d;
        ka3Var.getClass();
        return ka3Var.n1(this.e);
    }

    public final long d(long j) {
        long e = e(j);
        ka3 ka3Var = this.d;
        ka3Var.getClass();
        return ka3Var.o(j - this.f, this.e) + e;
    }

    public final long e(long j) {
        ka3 ka3Var = this.d;
        ka3Var.getClass();
        return ka3Var.d(j - this.f);
    }

    public final boolean f(long j, long j2) {
        ka3 ka3Var = this.d;
        ka3Var.getClass();
        if (!ka3Var.G0() && j2 != -9223372036854775807L && d(j) > j2) {
            return false;
        }
        return true;
    }
}
