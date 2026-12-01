package defpackage;
public final class x90 extends d13 {
    public final String a;

    public x90(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof d13) {
            return this.a.equals(((x90) ((d13) obj)).a);
        }
        return false;
    }

    public final int hashCode() {
        return 1000003 ^ this.a.hashCode();
    }

    public final String toString() {
        return m00.k(new StringBuilder("User{identifier="), this.a, "}");
    }
}
