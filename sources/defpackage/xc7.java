package defpackage;
public final class xc7 {
    public final Object a;
    public final int b;
    public final int c;
    public final long d;
    public final int e;

    public xc7(Object obj, int i, int i2, long j, int i3) {
        this.a = obj;
        this.b = i;
        this.c = i2;
        this.d = j;
        this.e = i3;
    }

    public final xc7 a(Object obj) {
        if (this.a.equals(obj)) {
            return this;
        }
        return new xc7(obj, this.b, this.c, this.d, this.e);
    }

    public final boolean b(xc7 xc7Var) {
        if (xc7Var == null) {
            return false;
        }
        if (this == xc7Var) {
            return true;
        }
        if (!this.a.equals(xc7Var.a) || this.b != xc7Var.b || this.c != xc7Var.c || this.d != xc7Var.d) {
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
        if (!(obj instanceof xc7)) {
            return false;
        }
        xc7 xc7Var = (xc7) obj;
        if (b(xc7Var) && this.e == xc7Var.e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((this.a.hashCode() + 527) * 31) + this.b) * 31) + this.c) * 31) + ((int) this.d)) * 31) + this.e;
    }

    public xc7(long j, Object obj) {
        this(obj, -1, -1, j, -1);
    }

    public xc7(Object obj, long j, int i) {
        this(obj, -1, -1, j, i);
    }

    public xc7(Object obj) {
        this(-1L, obj);
    }
}
