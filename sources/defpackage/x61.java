package defpackage;

import java.io.Serializable;
import java.util.Arrays;
public final class x61 extends q48 implements Serializable {
    public final hx4 a;
    public final q48 b;

    public x61(hx4 hx4Var, q48 q48Var) {
        this.a = hx4Var;
        this.b = q48Var;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        hx4 hx4Var = this.a;
        return this.b.compare(hx4Var.apply(obj), hx4Var.apply(obj2));
    }

    @Override
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof x61) {
                x61 x61Var = (x61) obj;
                if (this.a.equals(x61Var.a) && this.b.equals(x61Var.b)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        return this.b + ".onResultOf(" + this.a + ")";
    }
}
