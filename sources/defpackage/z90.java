package defpackage;

import java.util.List;
public final class z90 extends r13 {
    public final List a;
    public final ba0 b;
    public final d13 c;
    public final i13 d;
    public final ca0 e;
    public final List f;

    public z90(List list, ba0 ba0Var, d13 d13Var, i13 i13Var, ca0 ca0Var, List list2) {
        this.a = list;
        this.b = ba0Var;
        this.c = d13Var;
        this.d = i13Var;
        this.e = ca0Var;
        this.f = list2;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof r13) {
                r13 r13Var = (r13) obj;
                List list = this.a;
                if (list == null) {
                    if (((z90) r13Var).a != null) {
                        return false;
                    }
                } else if (!list.equals(((z90) r13Var).a)) {
                    return false;
                }
                ba0 ba0Var = this.b;
                if (ba0Var == null) {
                    if (((z90) r13Var).b != null) {
                        return false;
                    }
                } else if (!ba0Var.equals(((z90) r13Var).b)) {
                    return false;
                }
                d13 d13Var = this.c;
                if (d13Var == null) {
                    if (((z90) r13Var).c != null) {
                        return false;
                    }
                } else if (!d13Var.equals(((z90) r13Var).c)) {
                    return false;
                }
                i13 i13Var = this.d;
                if (i13Var == null) {
                    if (((z90) r13Var).d != null) {
                        return false;
                    }
                } else if (!i13Var.equals(((z90) r13Var).d)) {
                    return false;
                }
                z90 z90Var = (z90) r13Var;
                if (this.e.equals(z90Var.e) && this.f.equals(z90Var.f)) {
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
        ba0 ba0Var = this.b;
        if (ba0Var == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = ba0Var.hashCode();
        }
        int i3 = (i2 ^ hashCode2) * 1000003;
        d13 d13Var = this.c;
        if (d13Var == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = d13Var.hashCode();
        }
        int i4 = (i3 ^ hashCode3) * 1000003;
        i13 i13Var = this.d;
        if (i13Var != null) {
            i = i13Var.hashCode();
        }
        return ((((i4 ^ i) * 1000003) ^ this.e.hashCode()) * 1000003) ^ this.f.hashCode();
    }

    public final String toString() {
        return "Execution{threads=" + this.a + ", exception=" + this.b + ", appExitInfo=" + this.c + ", profilingManagerInfo=" + this.d + ", signal=" + this.e + ", binaries=" + this.f + "}";
    }
}
