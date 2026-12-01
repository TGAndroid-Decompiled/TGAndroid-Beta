package defpackage;
public final class y27 {
    public final Object a;
    public final int b;
    public final int c;
    public final long d;
    public final int e;

    public y27(Object obj, int i, int i2, long j, int i3) {
        this.a = obj;
        this.b = i;
        this.c = i2;
        this.d = j;
        this.e = i3;
    }

    public final y27 a(Object obj) {
        if (this.a.equals(obj)) {
            return this;
        }
        return new y27(obj, this.b, this.c, this.d, this.e);
    }

    public final boolean b(y27 y27Var) {
        if (y27Var == null) {
            return false;
        }
        if (this == y27Var) {
            return true;
        }
        if (!this.a.equals(y27Var.a) || this.b != y27Var.b || this.c != y27Var.c || this.d != y27Var.d) {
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
        if (!(obj instanceof y27)) {
            return false;
        }
        y27 y27Var = (y27) obj;
        if (b(y27Var) && this.e == y27Var.e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((this.a.hashCode() + 527) * 31) + this.b) * 31) + this.c) * 31) + ((int) this.d)) * 31) + this.e;
    }

    public y27(long j, Object obj) {
        this(obj, -1, -1, j, -1);
    }

    public y27(Object obj, long j, int i) {
        this(obj, -1, -1, j, i);
    }

    public y27(Object obj) {
        this(-1L, obj);
    }
}
