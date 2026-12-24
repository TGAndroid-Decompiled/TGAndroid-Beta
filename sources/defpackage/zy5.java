package defpackage;

import java.util.Arrays;
public final class zy5 {
    public static final zy5 b;
    public final float a;

    static {
        ?? obj = new Object();
        obj.a = 0.5f;
        b = new zy5(obj);
    }

    public zy5(tt4 tt4Var) {
        this.a = tt4Var.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zy5)) {
            return false;
        }
        zy5 zy5Var = (zy5) obj;
        if (zy5.class.equals(zy5.class) && Float.compare(this.a, zy5Var.a) == 0 && tjf.a(null, null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{zy5.class, Float.valueOf(this.a), null});
    }
}
