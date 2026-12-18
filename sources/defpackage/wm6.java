package defpackage;

import j$.util.Objects;
public final class wm6 {
    public final long a;
    public final float b;
    public final long c;

    public wm6(vm6 vm6Var) {
        this.a = vm6Var.a;
        this.b = vm6Var.b;
        this.c = vm6Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wm6)) {
            return false;
        }
        wm6 wm6Var = (wm6) obj;
        if (this.a == wm6Var.a && this.b == wm6Var.b && this.c == wm6Var.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Float.valueOf(this.b), Long.valueOf(this.c));
    }
}
