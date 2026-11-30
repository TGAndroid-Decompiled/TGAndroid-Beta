package defpackage;
public final class z70 extends pj2 {
    public final w70 a;

    public z70(w70 w70Var) {
        this.a = w70Var;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof pj2) {
                pj2 pj2Var = (pj2) obj;
                Object obj2 = oj2.a;
                if (obj2.equals(obj2)) {
                    if (this.a.equals(((z70) pj2Var).a)) {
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
        return ((oj2.a.hashCode() ^ 1000003) * 1000003) ^ this.a.hashCode();
    }

    public final String toString() {
        return "ClientInfo{clientType=" + oj2.a + ", androidClientInfo=" + this.a + "}";
    }
}
