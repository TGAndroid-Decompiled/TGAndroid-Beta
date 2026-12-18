package defpackage;
public final class xl1 {
    public static final wl1 b = new Object();
    public final Object a;

    public final boolean equals(Object obj) {
        if (obj instanceof xl1) {
            if (!this.a.equals(((xl1) obj).a)) {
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
        if (obj instanceof vl1) {
            return ((vl1) obj).toString();
        }
        return "Value(" + obj + ')';
    }
}
