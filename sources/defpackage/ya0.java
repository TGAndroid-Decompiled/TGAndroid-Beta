package defpackage;
public final class ya0 extends ha4 {
    public final xa0 a;

    public ya0(xa0 xa0Var) {
        this.a = xa0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ha4) {
            return this.a.equals(((ya0) ((ha4) obj)).a);
        }
        return false;
    }

    public final int hashCode() {
        return 1000003 ^ this.a.hashCode();
    }

    public final String toString() {
        return "ExternalPrivacyContext{prequest=" + this.a + "}";
    }
}
