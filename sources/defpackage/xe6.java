package defpackage;

import j$.util.Objects;
public final class xe6 {
    public final long a;
    public final float b;
    public final long c;

    public xe6(we6 we6Var) {
        this.a = we6Var.a;
        this.b = we6Var.b;
        this.c = we6Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xe6)) {
            return false;
        }
        xe6 xe6Var = (xe6) obj;
        if (this.a == xe6Var.a && this.b == xe6Var.b && this.c == xe6Var.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Float.valueOf(this.b), Long.valueOf(this.c));
    }
}
