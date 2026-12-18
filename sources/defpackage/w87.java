package defpackage;

import java.util.List;
public final class w87 {
    public final uz5 a;
    public final int b;
    public final long c;

    public w87(List list, int i, long j) {
        this.a = uz5.q(list);
        this.b = i;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w87)) {
            return false;
        }
        w87 w87Var = (w87) obj;
        if (this.a.equals(w87Var.a) && this.b == w87Var.b && this.c == w87Var.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return tef.b(this.c) + (((this.a.hashCode() * 31) + this.b) * 31);
    }
}
