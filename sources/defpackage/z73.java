package defpackage;
public final class z73 {
    public final i89 a;
    public final boolean b;

    public z73(i89 i89Var, boolean z) {
        this.a = i89Var;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof z73) {
            z73 z73Var = (z73) obj;
            if (z73Var.a.equals(this.a) && z73Var.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.b).hashCode();
    }
}
