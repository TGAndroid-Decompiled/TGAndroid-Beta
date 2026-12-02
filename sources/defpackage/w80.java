package defpackage;
public final class w80 extends wk2 {
    public final t80 a;

    public w80(t80 t80Var) {
        this.a = t80Var;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof wk2) {
                wk2 wk2Var = (wk2) obj;
                Object obj2 = vk2.a;
                if (obj2.equals(obj2)) {
                    if (this.a.equals(((w80) wk2Var).a)) {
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
        return ((vk2.a.hashCode() ^ 1000003) * 1000003) ^ this.a.hashCode();
    }

    public final String toString() {
        return "ClientInfo{clientType=" + vk2.a + ", androidClientInfo=" + this.a + "}";
    }
}
