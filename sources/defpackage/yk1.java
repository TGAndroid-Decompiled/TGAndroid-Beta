package defpackage;
public final class yk1 {
    public static final xk1 b = new Object();
    public final Object a;

    public final boolean equals(Object obj) {
        if (obj instanceof yk1) {
            if (!this.a.equals(((yk1) obj).a)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        Object obj = this.a;
        if (obj instanceof wk1) {
            return ((wk1) obj).toString();
        }
        return "Value(" + obj + ')';
    }
}
