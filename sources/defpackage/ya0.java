package defpackage;
public final class ya0 {
    public final za0 a;
    public final bb0 b;
    public final ab0 c;

    public ya0(za0 za0Var, bb0 bb0Var, ab0 ab0Var) {
        this.a = za0Var;
        this.b = bb0Var;
        this.c = ab0Var;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof ya0) {
                ya0 ya0Var = (ya0) obj;
                if (this.a.equals(ya0Var.a) && this.b.equals(ya0Var.b) && this.c.equals(ya0Var.c)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode();
    }

    public final String toString() {
        return "StaticSessionData{appData=" + this.a + ", osData=" + this.b + ", deviceData=" + this.c + "}";
    }
}
