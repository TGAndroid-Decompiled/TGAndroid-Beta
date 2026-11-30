package defpackage;
public final class z70 extends qj2 {
    public final w70 a;

    public z70(w70 w70Var) {
        this.a = w70Var;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof qj2) {
                qj2 qj2Var = (qj2) obj;
                Object obj2 = pj2.a;
                if (obj2.equals(obj2)) {
                    if (this.a.equals(((z70) qj2Var).a)) {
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
        return ((pj2.a.hashCode() ^ 1000003) * 1000003) ^ this.a.hashCode();
    }

    public final String toString() {
        return "ClientInfo{clientType=" + pj2.a + ", androidClientInfo=" + this.a + "}";
    }
}
