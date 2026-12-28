package defpackage;

import java.io.Serializable;
import java.util.Arrays;
public final class w61 extends z28 implements Serializable {
    public final gx4 a;
    public final z28 b;

    public w61(gx4 gx4Var, z28 z28Var) {
        this.a = gx4Var;
        this.b = z28Var;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        gx4 gx4Var = this.a;
        return this.b.compare(gx4Var.apply(obj), gx4Var.apply(obj2));
    }

    @Override
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof w61) {
                w61 w61Var = (w61) obj;
                if (this.a.equals(w61Var.a) && this.b.equals(w61Var.b)) {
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
