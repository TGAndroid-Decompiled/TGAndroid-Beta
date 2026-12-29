package defpackage;
public final class xe6 {
    public final Object a;
    public final String b;

    public xe6(Object obj, String str) {
        this.a = obj;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof xe6) {
                xe6 xe6Var = (xe6) obj;
                if (this.a == xe6Var.a && this.b.equals(xe6Var.b)) {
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
