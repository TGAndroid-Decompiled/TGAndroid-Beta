package defpackage;
public final class yb0 extends k43 {
    public final String a;

    public yb0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k43) {
            return this.a.equals(((yb0) ((k43) obj)).a);
        }
        return false;
    }

    public final int hashCode() {
        return 1000003 ^ this.a.hashCode();
    }

    public final String toString() {
        return w50.k(new StringBuilder("Log{content="), this.a, "}");
    }
}
