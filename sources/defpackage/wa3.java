package defpackage;

import java.io.IOException;
public final class wa3 {
    public final p31 a;
    public final ee9 b;
    public final xg0 c;
    public final s63 d;
    public final long e;
    public final long f;

    public wa3(long j, ee9 ee9Var, xg0 xg0Var, p31 p31Var, long j2, s63 s63Var) {
        this.e = j;
        this.b = ee9Var;
        this.c = xg0Var;
        this.f = j2;
        this.a = p31Var;
        this.d = s63Var;
    }

    public final wa3 a(long j, ee9 ee9Var) {
        long I;
        long j2;
        s63 b = this.b.b();
        s63 b2 = ee9Var.b();
        if (b != null && b2 != null && b.R() && b.Y(j) != 0 && b2.Y(j) != 0) {
            long Y = b.Y(j);
            long V = b.V();
            long f = b.f(V);
            long j3 = Y + V;
            long j4 = j3 - 1;
            long j5 = b.j(j4, j) + b.f(j4);
            long V2 = b2.V();
            long f2 = b2.f(V2);
            int i = (j5 > f2 ? 1 : (j5 == f2 ? 0 : -1));
            long j6 = this.f;
            if (i == 0) {
                j2 = (j3 - V2) + j6;
            } else if (i >= 0) {
                if (f2 < f) {
                    I = j6 - (b2.I(f, j) - V);
                } else {
                    I = (b.I(f2, j) - V2) + j6;
                }
                j2 = I;
            } else {
                throw new IOException();
            }
            return new wa3(j, ee9Var, this.c, this.a, j2, b2);
        }
        return new wa3(j, ee9Var, this.c, this.a, this.f, b2);
    }

    public final long b(long j) {
        s63 s63Var = this.d;
        s63Var.getClass();
        long j2 = this.e;
        s63Var.getClass();
        return (s63Var.a0(j2, j) + (s63Var.r(j2, j) + this.f)) - 1;
    }

    public final long c() {
        s63 s63Var = this.d;
        s63Var.getClass();
        return s63Var.Y(this.e);
    }

    public final long d(long j) {
        long e = e(j);
        s63 s63Var = this.d;
        s63Var.getClass();
        return s63Var.j(j - this.f, this.e) + e;
    }

    public final long e(long j) {
        s63 s63Var = this.d;
        s63Var.getClass();
        return s63Var.f(j - this.f);
    }

    public final boolean f(long j, long j2) {
        s63 s63Var = this.d;
        s63Var.getClass();
        if (!s63Var.R() && j2 != -9223372036854775807L && d(j) > j2) {
            return false;
        }
        return true;
    }
}
