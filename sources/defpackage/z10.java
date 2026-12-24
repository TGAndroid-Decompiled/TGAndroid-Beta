package defpackage;

import j$.util.Objects;
public final class z10 {
    public final int a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final int f;
    public final z00 g;
    public final int h;
    public final int i;
    public final boolean j;
    public final boolean k;

    public z10(y10 y10Var) {
        this.a = y10Var.a;
        this.b = y10Var.b;
        this.c = y10Var.c;
        this.d = y10Var.d;
        this.e = y10Var.e;
        this.f = y10Var.f;
        this.g = y10Var.g;
        this.h = y10Var.h;
        this.i = y10Var.i;
        this.j = y10Var.j;
        this.k = y10Var.k;
    }

    public final y10 a() {
        ?? obj = new Object();
        obj.a = this.a;
        obj.b = this.b;
        obj.c = this.c;
        obj.d = this.d;
        obj.e = this.e;
        obj.f = this.f;
        obj.g = this.g;
        obj.h = this.h;
        obj.i = this.i;
        obj.j = this.j;
        obj.k = this.k;
        return obj;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && z10.class == obj.getClass()) {
                z10 z10Var = (z10) obj;
                if (this.a == z10Var.a && this.b == z10Var.b && this.c == z10Var.c && this.d == z10Var.d && this.e == z10Var.e && this.f == z10Var.f && this.h == z10Var.h && this.i == z10Var.i && this.j == z10Var.j && this.k == z10Var.k && this.g.equals(z10Var.g)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), Integer.valueOf(this.b), Integer.valueOf(this.c), Boolean.valueOf(this.d), Boolean.valueOf(this.e), Integer.valueOf(this.f), this.g, Integer.valueOf(this.h), Integer.valueOf(this.i), Boolean.valueOf(this.k), Boolean.valueOf(this.j));
    }
}
