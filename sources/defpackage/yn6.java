package defpackage;

import j$.util.Objects;
public final class yn6 {
    public final long a;
    public final float b;
    public final long c;

    public yn6(xn6 xn6Var) {
        this.a = xn6Var.a;
        this.b = xn6Var.b;
        this.c = xn6Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yn6)) {
            return false;
        }
        yn6 yn6Var = (yn6) obj;
        if (this.a == yn6Var.a && this.b == yn6Var.b && this.c == yn6Var.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Float.valueOf(this.b), Long.valueOf(this.c));
    }
}
