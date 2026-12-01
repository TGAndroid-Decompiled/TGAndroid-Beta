package defpackage;
public final class y63 {
    public final x49 a;
    public final boolean b;

    public y63(x49 x49Var, boolean z) {
        this.a = x49Var;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof y63) {
            y63 y63Var = (y63) obj;
            if (y63Var.a.equals(this.a) && y63Var.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.b).hashCode();
    }
}
