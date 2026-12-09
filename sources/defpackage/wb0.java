package defpackage;
public final class wb0 {
    public final xb0 a;
    public final zb0 b;
    public final yb0 c;

    public wb0(xb0 xb0Var, zb0 zb0Var, yb0 yb0Var) {
        this.a = xb0Var;
        this.b = zb0Var;
        this.c = yb0Var;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof wb0) {
                wb0 wb0Var = (wb0) obj;
                if (this.a.equals(wb0Var.a) && this.b.equals(wb0Var.b) && this.c.equals(wb0Var.c)) {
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
