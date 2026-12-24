package defpackage;
public final class xa3 {
    public final ei9 a;
    public final boolean b;

    public xa3(ei9 ei9Var, boolean z) {
        this.a = ei9Var;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof xa3) {
            xa3 xa3Var = (xa3) obj;
            if (xa3Var.a.equals(this.a) && xa3Var.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.b).hashCode();
    }
}
