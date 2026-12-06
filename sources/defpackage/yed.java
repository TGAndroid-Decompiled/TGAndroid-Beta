package defpackage;

import java.util.Arrays;
public final class yed {
    public final zo a;
    public final eb4 b;

    public yed(zo zoVar, eb4 eb4Var) {
        this.a = zoVar;
        this.b = eb4Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof yed) {
            yed yedVar = (yed) obj;
            if (o3f.a(this.a, yedVar.a) && o3f.a(this.b, yedVar.b)) {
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
        et4 et4Var = new et4(this);
        et4Var.d(this.a, "key");
        et4Var.d(this.b, "feature");
        return et4Var.toString();
    }
}
