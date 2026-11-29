package defpackage;

import j$.util.Objects;
public final class wc6 {
    public final long a;
    public final float b;
    public final long c;

    public wc6(vc6 vc6Var) {
        this.a = vc6Var.a;
        this.b = vc6Var.b;
        this.c = vc6Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wc6)) {
            return false;
        }
        wc6 wc6Var = (wc6) obj;
        if (this.a == wc6Var.a && this.b == wc6Var.b && this.c == wc6Var.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Float.valueOf(this.b), Long.valueOf(this.c));
    }
}
