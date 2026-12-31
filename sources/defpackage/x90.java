package defpackage;
public final class x90 extends iq2 {
    public final sb0 a;

    public x90(sb0 sb0Var) {
        hq2 hq2Var = hq2.a;
        this.a = sb0Var;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof iq2) {
                if (this.a.equals(((x90) ((iq2) obj)).a)) {
                    Object obj2 = hq2.a;
                    if (obj2.equals(obj2)) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ hq2.a.hashCode();
    }

    public final String toString() {
        return "ComplianceData{privacyContext=" + this.a + ", productIdOrigin=" + hq2.a + "}";
    }
}
