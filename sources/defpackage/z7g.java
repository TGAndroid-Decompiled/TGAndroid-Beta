package defpackage;

import java.util.Arrays;
public final class z7g {
    public final tp a;
    public final tc4 b;

    public z7g(tp tpVar, tc4 tc4Var) {
        this.a = tpVar;
        this.b = tc4Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof z7g) {
            z7g z7gVar = (z7g) obj;
            if (kxh.a(this.a, z7gVar.a) && kxh.a(this.b, z7gVar.b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        kf4 kf4Var = new kf4(this);
        kf4Var.r(this.a, "key");
        kf4Var.r(this.b, "feature");
        return kf4Var.toString();
    }
}
