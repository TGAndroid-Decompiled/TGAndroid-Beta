package defpackage;
public final class xb0 extends sb4 {
    public final wb0 a;

    public xb0(wb0 wb0Var) {
        this.a = wb0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof sb4) {
            return this.a.equals(((xb0) ((sb4) obj)).a);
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
