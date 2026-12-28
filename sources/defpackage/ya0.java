package defpackage;

import java.util.List;
public final class ya0 extends l13 {
    public final List a;
    public final ab0 b;
    public final x03 c;
    public final c13 d;
    public final bb0 e;
    public final List f;

    public ya0(List list, ab0 ab0Var, x03 x03Var, c13 c13Var, bb0 bb0Var, List list2) {
        this.a = list;
        this.b = ab0Var;
        this.c = x03Var;
        this.d = c13Var;
        this.e = bb0Var;
        this.f = list2;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof l13) {
                l13 l13Var = (l13) obj;
                List list = this.a;
                if (list == null) {
                    if (((ya0) l13Var).a != null) {
                        return false;
                    }
                } else if (!list.equals(((ya0) l13Var).a)) {
                    return false;
                }
                ab0 ab0Var = this.b;
                if (ab0Var == null) {
                    if (((ya0) l13Var).b != null) {
                        return false;
                    }
                } else if (!ab0Var.equals(((ya0) l13Var).b)) {
                    return false;
                }
                x03 x03Var = this.c;
                if (x03Var == null) {
                    if (((ya0) l13Var).c != null) {
                        return false;
                    }
                } else if (!x03Var.equals(((ya0) l13Var).c)) {
                    return false;
                }
                c13 c13Var = this.d;
                if (c13Var == null) {
                    if (((ya0) l13Var).d != null) {
                        return false;
                    }
                } else if (!c13Var.equals(((ya0) l13Var).d)) {
                    return false;
                }
                ya0 ya0Var = (ya0) l13Var;
                if (this.e.equals(ya0Var.e) && this.f.equals(ya0Var.f)) {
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
        ab0 ab0Var = this.b;
        if (ab0Var == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = ab0Var.hashCode();
        }
        int i3 = (i2 ^ hashCode2) * 1000003;
        x03 x03Var = this.c;
        if (x03Var == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = x03Var.hashCode();
        }
        int i4 = (i3 ^ hashCode3) * 1000003;
        c13 c13Var = this.d;
        if (c13Var != null) {
            i = c13Var.hashCode();
        }
        return ((((i4 ^ i) * 1000003) ^ this.e.hashCode()) * 1000003) ^ this.f.hashCode();
    }

    public final String toString() {
        return "Execution{threads=" + this.a + ", exception=" + this.b + ", appExitInfo=" + this.c + ", profilingManagerInfo=" + this.d + ", signal=" + this.e + ", binaries=" + this.f + "}";
    }
}
