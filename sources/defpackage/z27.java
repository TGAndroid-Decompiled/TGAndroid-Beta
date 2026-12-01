package defpackage;
public final class z27 {
    public final Object a;
    public final int b;
    public final int c;
    public final long d;
    public final int e;

    public z27(Object obj, int i, int i2, long j, int i3) {
        this.a = obj;
        this.b = i;
        this.c = i2;
        this.d = j;
        this.e = i3;
    }

    public final z27 a(Object obj) {
        if (this.a.equals(obj)) {
            return this;
        }
        return new z27(obj, this.b, this.c, this.d, this.e);
    }

    public final boolean b(z27 z27Var) {
        if (z27Var == null) {
            return false;
        }
        if (this == z27Var) {
            return true;
        }
        if (!this.a.equals(z27Var.a) || this.b != z27Var.b || this.c != z27Var.c || this.d != z27Var.d) {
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
        if (!(obj instanceof z27)) {
            return false;
        }
        z27 z27Var = (z27) obj;
        if (b(z27Var) && this.e == z27Var.e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((this.a.hashCode() + 527) * 31) + this.b) * 31) + this.c) * 31) + ((int) this.d)) * 31) + this.e;
    }

    public z27(long j, Object obj) {
        this(obj, -1, -1, j, -1);
    }

    public z27(Object obj, long j, int i) {
        this(obj, -1, -1, j, i);
    }

    public z27(Object obj) {
        this(-1L, obj);
    }
}
