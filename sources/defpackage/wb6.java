package defpackage;
public final class wb6 {
    public final Object a;
    public final String b;

    public wb6(Object obj, String str) {
        this.a = obj;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof wb6) {
                wb6 wb6Var = (wb6) obj;
                if (this.a == wb6Var.a && this.b.equals(wb6Var.b)) {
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
