package defpackage;
public final class wk1 {
    public static final vk1 b = new Object();
    public final Object a;

    public final boolean equals(Object obj) {
        if (obj instanceof wk1) {
            if (!this.a.equals(((wk1) obj).a)) {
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
        if (obj instanceof uk1) {
            return ((uk1) obj).toString();
        }
        return "Value(" + obj + ')';
    }
}
