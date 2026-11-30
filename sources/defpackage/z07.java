package defpackage;
public final class z07 {
    public final Object a;
    public final int b;
    public final int c;
    public final long d;
    public final int e;

    public z07(Object obj, int i, int i2, long j, int i3) {
        this.a = obj;
        this.b = i;
        this.c = i2;
        this.d = j;
        this.e = i3;
    }

    public final z07 a(Object obj) {
        if (this.a.equals(obj)) {
            return this;
        }
        return new z07(obj, this.b, this.c, this.d, this.e);
    }

    public final boolean b(z07 z07Var) {
        if (z07Var == null) {
            return false;
        }
        if (this == z07Var) {
            return true;
        }
        if (!this.a.equals(z07Var.a) || this.b != z07Var.b || this.c != z07Var.c || this.d != z07Var.d) {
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
        if (!(obj instanceof z07)) {
            return false;
        }
        z07 z07Var = (z07) obj;
        if (b(z07Var) && this.e == z07Var.e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((this.a.hashCode() + 527) * 31) + this.b) * 31) + this.c) * 31) + ((int) this.d)) * 31) + this.e;
    }

    public z07(long j, Object obj) {
        this(obj, -1, -1, j, -1);
    }

    public z07(Object obj, long j, int i) {
        this(obj, -1, -1, j, i);
    }

    public z07(Object obj) {
        this(-1L, obj);
    }
}
