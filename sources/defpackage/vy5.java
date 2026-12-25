package defpackage;

import java.util.Arrays;
public final class vy5 {
    public static final vy5 b;
    public final float a;

    static {
        ?? obj = new Object();
        obj.a = 0.5f;
        b = new vy5(obj);
    }

    public vy5(rt4 rt4Var) {
        this.a = rt4Var.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof vy5)) {
            return false;
        }
        vy5 vy5Var = (vy5) obj;
        if (vy5.class.equals(vy5.class) && Float.compare(this.a, vy5Var.a) == 0 && lif.a(null, null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{vy5.class, Float.valueOf(this.a), null});
    }
}
