package defpackage;
public final class z80 extends ok2 {
    public final w80 a;

    public z80(w80 w80Var) {
        this.a = w80Var;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof ok2) {
                ok2 ok2Var = (ok2) obj;
                Object obj2 = nk2.a;
                if (obj2.equals(obj2)) {
                    if (this.a.equals(((z80) ok2Var).a)) {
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
        return ((nk2.a.hashCode() ^ 1000003) * 1000003) ^ this.a.hashCode();
    }

    public final String toString() {
        return "ClientInfo{clientType=" + nk2.a + ", androidClientInfo=" + this.a + "}";
    }
}
