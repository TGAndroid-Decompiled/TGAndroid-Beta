package defpackage;
public final class x80 extends rr2 {
    public final sa0 a;

    public x80(sa0 sa0Var) {
        qr2 qr2Var = qr2.a;
        this.a = sa0Var;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof rr2) {
                if (this.a.equals(((x80) ((rr2) obj)).a)) {
                    Object obj2 = qr2.a;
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
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ qr2.a.hashCode();
    }

    public final String toString() {
        return "ComplianceData{privacyContext=" + this.a + ", productIdOrigin=" + qr2.a + "}";
    }
}
