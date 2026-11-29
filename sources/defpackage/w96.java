package defpackage;
public final class w96 {
    public final Object a;
    public final String b;

    public w96(Object obj, String str) {
        this.a = obj;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof w96) {
                w96 w96Var = (w96) obj;
                if (this.a == w96Var.a && this.b.equals(w96Var.b)) {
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
