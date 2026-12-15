package defpackage;
public final class z57 {
    public final Object a;
    public final int b;
    public final int c;
    public final long d;
    public final int e;

    public z57(Object obj, int i, int i2, long j, int i3) {
        this.a = obj;
        this.b = i;
        this.c = i2;
        this.d = j;
        this.e = i3;
    }

    public final z57 a(Object obj) {
        if (this.a.equals(obj)) {
            return this;
        }
        return new z57(obj, this.b, this.c, this.d, this.e);
    }

    public final boolean b(z57 z57Var) {
        if (z57Var == null) {
            return false;
        }
        if (this == z57Var) {
            return true;
        }
        if (!this.a.equals(z57Var.a) || this.b != z57Var.b || this.c != z57Var.c || this.d != z57Var.d) {
            return false;
        }
        return true;
    }

    public final boolean c() {
        if (this.b != -1) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z57)) {
            return false;
        }
        z57 z57Var = (z57) obj;
        if (b(z57Var) && this.e == z57Var.e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((this.a.hashCode() + 527) * 31) + this.b) * 31) + this.c) * 31) + ((int) this.d)) * 31) + this.e;
    }

    public z57(long j, Object obj) {
        this(obj, -1, -1, j, -1);
    }

    public z57(Object obj, long j, int i) {
        this(obj, -1, -1, j, i);
    }

    public z57(Object obj) {
        this(-1L, obj);
    }
}
