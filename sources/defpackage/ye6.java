package defpackage;

import j$.util.Objects;
public final class ye6 {
    public final long a;
    public final float b;
    public final long c;

    public ye6(xe6 xe6Var) {
        this.a = xe6Var.a;
        this.b = xe6Var.b;
        this.c = xe6Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ye6)) {
            return false;
        }
        ye6 ye6Var = (ye6) obj;
        if (this.a == ye6Var.a && this.b == ye6Var.b && this.c == ye6Var.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Float.valueOf(this.b), Long.valueOf(this.c));
    }
}
