package defpackage;
public final class yk6 {
    public final Object a;
    public final String b;

    public yk6(Object obj, String str) {
        this.a = obj;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof yk6) {
                yk6 yk6Var = (yk6) obj;
                if (this.a == yk6Var.a && this.b.equals(yk6Var.b)) {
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
