package defpackage;

import java.util.List;
public final class y27 {
    public final wu5 a;
    public final int b;
    public final long c;

    public y27(List list, int i, long j) {
        this.a = wu5.q(list);
        this.b = i;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y27)) {
            return false;
        }
        y27 y27Var = (y27) obj;
        if (this.a.equals(y27Var.a) && this.b == y27Var.b && this.c == y27Var.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return t3f.b(this.c) + (((this.a.hashCode() * 31) + this.b) * 31);
    }
}
