package defpackage;

import java.util.Arrays;
public final class xr5 {
    public static final xr5 b;
    public final float a;

    static {
        ?? obj = new Object();
        obj.a = 0.5f;
        b = new xr5(obj);
    }

    public xr5(eo4 eo4Var) {
        this.a = eo4Var.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof xr5)) {
            return false;
        }
        xr5 xr5Var = (xr5) obj;
        if (xr5.class.equals(xr5.class) && Float.compare(this.a, xr5Var.a) == 0 && d4f.a(null, null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{xr5.class, Float.valueOf(this.a), null});
    }
}
