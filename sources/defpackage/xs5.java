package defpackage;

import java.util.Arrays;
public final class xs5 {
    public static final xs5 b;
    public final float a;

    static {
        ?? obj = new Object();
        obj.a = 0.5f;
        b = new xs5(obj);
    }

    public xs5(vo4 vo4Var) {
        this.a = vo4Var.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof xs5)) {
            return false;
        }
        xs5 xs5Var = (xs5) obj;
        if (xs5.class.equals(xs5.class) && Float.compare(this.a, xs5Var.a) == 0 && l6f.a(null, null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{xs5.class, Float.valueOf(this.a), null});
    }
}
