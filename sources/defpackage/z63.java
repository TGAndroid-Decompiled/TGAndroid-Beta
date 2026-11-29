package defpackage;
public final class z63 {
    public final z29 a;
    public final boolean b;

    public z63(z29 z29Var, boolean z) {
        this.a = z29Var;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof z63) {
            z63 z63Var = (z63) obj;
            if (z63Var.a.equals(this.a) && z63Var.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.b).hashCode();
    }
}
