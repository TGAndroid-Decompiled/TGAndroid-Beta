package defpackage;

import j$.util.Objects;
public final class we6 {
    public final long a;
    public final float b;
    public final long c;

    public we6(ve6 ve6Var) {
        this.a = ve6Var.a;
        this.b = ve6Var.b;
        this.c = ve6Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof we6)) {
            return false;
        }
        we6 we6Var = (we6) obj;
        if (this.a == we6Var.a && this.b == we6Var.b && this.c == we6Var.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Float.valueOf(this.b), Long.valueOf(this.c));
    }
}
