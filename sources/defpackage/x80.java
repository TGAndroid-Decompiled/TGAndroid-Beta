package defpackage;
public final class x80 extends xk2 {
    public final u80 a;

    public x80(u80 u80Var) {
        this.a = u80Var;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof xk2) {
                xk2 xk2Var = (xk2) obj;
                Object obj2 = wk2.a;
                if (obj2.equals(obj2)) {
                    if (this.a.equals(((x80) xk2Var).a)) {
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
        return ((wk2.a.hashCode() ^ 1000003) * 1000003) ^ this.a.hashCode();
    }

    public final String toString() {
        return "ClientInfo{clientType=" + wk2.a + ", androidClientInfo=" + this.a + "}";
    }
}
