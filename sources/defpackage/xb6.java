package defpackage;
public final class xb6 {
    public final Object a;
    public final String b;

    public xb6(Object obj, String str) {
        this.a = obj;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof xb6) {
                xb6 xb6Var = (xb6) obj;
                if (this.a == xb6Var.a && this.b.equals(xb6Var.b)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.b.hashCode() + (System.identityHashCode(this.a) * 31);
    }
}
