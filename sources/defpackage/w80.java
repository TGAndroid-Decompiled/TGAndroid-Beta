package defpackage;

import java.util.List;
public final class w80 extends a03 {
    public final List a;
    public final y80 b;
    public final mz2 c;
    public final rz2 d;
    public final z80 e;
    public final List f;

    public w80(List list, y80 y80Var, mz2 mz2Var, rz2 rz2Var, z80 z80Var, List list2) {
        this.a = list;
        this.b = y80Var;
        this.c = mz2Var;
        this.d = rz2Var;
        this.e = z80Var;
        this.f = list2;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof a03) {
                a03 a03Var = (a03) obj;
                List list = this.a;
                if (list == null) {
                    if (((w80) a03Var).a != null) {
                        return false;
                    }
                } else if (!list.equals(((w80) a03Var).a)) {
                    return false;
                }
                y80 y80Var = this.b;
                if (y80Var == null) {
                    if (((w80) a03Var).b != null) {
                        return false;
                    }
                } else if (!y80Var.equals(((w80) a03Var).b)) {
                    return false;
                }
                mz2 mz2Var = this.c;
                if (mz2Var == null) {
                    if (((w80) a03Var).c != null) {
                        return false;
                    }
                } else if (!mz2Var.equals(((w80) a03Var).c)) {
                    return false;
                }
                rz2 rz2Var = this.d;
                if (rz2Var == null) {
                    if (((w80) a03Var).d != null) {
                        return false;
                    }
                } else if (!rz2Var.equals(((w80) a03Var).d)) {
                    return false;
                }
                w80 w80Var = (w80) a03Var;
                if (this.e.equals(w80Var.e) && this.f.equals(w80Var.f)) {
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
        y80 y80Var = this.b;
        if (y80Var == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = y80Var.hashCode();
        }
        int i3 = (i2 ^ hashCode2) * 1000003;
        mz2 mz2Var = this.c;
        if (mz2Var == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = mz2Var.hashCode();
        }
        int i4 = (i3 ^ hashCode3) * 1000003;
        rz2 rz2Var = this.d;
        if (rz2Var != null) {
            i = rz2Var.hashCode();
        }
        return ((((i4 ^ i) * 1000003) ^ this.e.hashCode()) * 1000003) ^ this.f.hashCode();
    }

    public final String toString() {
        return "Execution{threads=" + this.a + ", exception=" + this.b + ", appExitInfo=" + this.c + ", profilingManagerInfo=" + this.d + ", signal=" + this.e + ", binaries=" + this.f + "}";
    }
}
