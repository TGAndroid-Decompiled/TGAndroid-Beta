package defpackage;

import java.util.Arrays;
public final class wp5 {
    public static final wp5 b;
    public final float a;

    static {
        ?? obj = new Object();
        obj.a = 0.5f;
        b = new wp5(obj);
    }

    public wp5(dn4 dn4Var) {
        this.a = dn4Var.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof wp5)) {
            return false;
        }
        wp5 wp5Var = (wp5) obj;
        if (wp5.class.equals(wp5.class) && Float.compare(this.a, wp5Var.a) == 0 && t5i.a(null, null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{wp5.class, Float.valueOf(this.a), null});
    }
}
