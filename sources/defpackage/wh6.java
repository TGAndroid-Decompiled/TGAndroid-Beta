package defpackage;

import j$.util.Objects;
public final class wh6 {
    public final long a;
    public final float b;
    public final long c;

    public wh6(vh6 vh6Var) {
        this.a = vh6Var.a;
        this.b = vh6Var.b;
        this.c = vh6Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wh6)) {
            return false;
        }
        wh6 wh6Var = (wh6) obj;
        if (this.a == wh6Var.a && this.b == wh6Var.b && this.c == wh6Var.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Float.valueOf(this.b), Long.valueOf(this.c));
    }
}
