package defpackage;
public final class w57 {
    public final Object a;
    public final int b;
    public final int c;
    public final long d;
    public final int e;

    public w57(Object obj, int i, int i2, long j, int i3) {
        this.a = obj;
        this.b = i;
        this.c = i2;
        this.d = j;
        this.e = i3;
    }

    public final w57 a(Object obj) {
        if (this.a.equals(obj)) {
            return this;
        }
        return new w57(obj, this.b, this.c, this.d, this.e);
    }

    public final boolean b(w57 w57Var) {
        if (w57Var == null) {
            return false;
        }
        if (this == w57Var) {
            return true;
        }
        if (!this.a.equals(w57Var.a) || this.b != w57Var.b || this.c != w57Var.c || this.d != w57Var.d) {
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
        if (!(obj instanceof w57)) {
            return false;
        }
        w57 w57Var = (w57) obj;
        if (b(w57Var) && this.e == w57Var.e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((this.a.hashCode() + 527) * 31) + this.b) * 31) + this.c) * 31) + ((int) this.d)) * 31) + this.e;
    }

    public w57(long j, Object obj) {
        this(obj, -1, -1, j, -1);
    }

    public w57(Object obj, long j, int i) {
        this(obj, -1, -1, j, i);
    }

    public w57(Object obj) {
        this(-1L, obj);
    }
}
