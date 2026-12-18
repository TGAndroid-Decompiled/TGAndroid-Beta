package defpackage;
public final class z57 {
    public final sb7 a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;

    public z57(sb7 sb7Var, long j, long j2, long j3, long j4, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        boolean z6;
        boolean z7 = true;
        if (z4 && !z2) {
            z5 = false;
        } else {
            z5 = true;
        }
        nif.f(z5);
        if (z3 && !z2) {
            z6 = false;
        } else {
            z6 = true;
        }
        nif.f(z6);
        if (z && (z2 || z3 || z4)) {
            z7 = false;
        }
        nif.f(z7);
        this.a = sb7Var;
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = j4;
        this.f = z;
        this.g = z2;
        this.h = z3;
        this.i = z4;
    }

    public final z57 a(long j) {
        if (j == this.d) {
            return this;
        }
        return new z57(this.a, this.b, this.c, j, this.e, this.f, this.g, this.h, this.i);
    }

    public final z57 b(long j, long j2) {
        if (j == this.b && j2 == this.c) {
            return this;
        }
        return new z57(this.a, j, j2, this.d, this.e, this.f, this.g, this.h, this.i);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && z57.class == obj.getClass()) {
                z57 z57Var = (z57) obj;
                if (this.b == z57Var.b && this.d == z57Var.d && this.e == z57Var.e && this.f == z57Var.f && this.g == z57Var.g && this.h == z57Var.h && this.i == z57Var.i && this.a.equals(z57Var.a)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return ((((((((((((((this.a.hashCode() + 527) * 31) + ((int) this.b)) * 31) + ((int) this.d)) * 31) + ((int) this.e)) * 31) + (this.f ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + (this.h ? 1 : 0)) * 31) + (this.i ? 1 : 0);
    }
}
