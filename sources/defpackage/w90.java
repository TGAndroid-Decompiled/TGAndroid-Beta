package defpackage;

import java.util.List;
public final class w90 extends v03 {
    public final List a;
    public final y90 b;
    public final h03 c;
    public final m03 d;
    public final z90 e;
    public final List f;

    public w90(List list, y90 y90Var, h03 h03Var, m03 m03Var, z90 z90Var, List list2) {
        this.a = list;
        this.b = y90Var;
        this.c = h03Var;
        this.d = m03Var;
        this.e = z90Var;
        this.f = list2;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof v03) {
                v03 v03Var = (v03) obj;
                List list = this.a;
                if (list == null) {
                    if (((w90) v03Var).a != null) {
                        return false;
                    }
                } else if (!list.equals(((w90) v03Var).a)) {
                    return false;
                }
                y90 y90Var = this.b;
                if (y90Var == null) {
                    if (((w90) v03Var).b != null) {
                        return false;
                    }
                } else if (!y90Var.equals(((w90) v03Var).b)) {
                    return false;
                }
                h03 h03Var = this.c;
                if (h03Var == null) {
                    if (((w90) v03Var).c != null) {
                        return false;
                    }
                } else if (!h03Var.equals(((w90) v03Var).c)) {
                    return false;
                }
                m03 m03Var = this.d;
                if (m03Var == null) {
                    if (((w90) v03Var).d != null) {
                        return false;
                    }
                } else if (!m03Var.equals(((w90) v03Var).d)) {
                    return false;
                }
                w90 w90Var = (w90) v03Var;
                if (this.e.equals(w90Var.e) && this.f.equals(w90Var.f)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int i = 0;
        List list = this.a;
        if (list == null) {
            hashCode = 0;
        } else {
            hashCode = list.hashCode();
        }
        int i2 = (hashCode ^ 1000003) * 1000003;
        y90 y90Var = this.b;
        if (y90Var == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = y90Var.hashCode();
        }
        int i3 = (i2 ^ hashCode2) * 1000003;
        h03 h03Var = this.c;
        if (h03Var == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = h03Var.hashCode();
        }
        int i4 = (i3 ^ hashCode3) * 1000003;
        m03 m03Var = this.d;
        if (m03Var != null) {
            i = m03Var.hashCode();
        }
        return ((((i4 ^ i) * 1000003) ^ this.e.hashCode()) * 1000003) ^ this.f.hashCode();
    }

    public final String toString() {
        return "Execution{threads=" + this.a + ", exception=" + this.b + ", appExitInfo=" + this.c + ", profilingManagerInfo=" + this.d + ", signal=" + this.e + ", binaries=" + this.f + "}";
    }
}
