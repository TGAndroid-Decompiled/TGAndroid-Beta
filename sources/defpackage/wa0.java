package defpackage;
public final class wa0 extends o23 {
    public final String a;

    public wa0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof o23) {
            return this.a.equals(((wa0) ((o23) obj)).a);
        }
        return false;
    }

    public final int hashCode() {
        return 1000003 ^ this.a.hashCode();
    }

    public final String toString() {
        return o40.l(new StringBuilder("User{identifier="), this.a, "}");
    }
}
