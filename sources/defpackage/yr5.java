package defpackage;

import java.util.Arrays;
public final class yr5 {
    public static final yr5 b;
    public final float a;

    static {
        ?? obj = new Object();
        obj.a = 0.5f;
        b = new yr5(obj);
    }

    public yr5(fo4 fo4Var) {
        this.a = fo4Var.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof yr5)) {
            return false;
        }
        yr5 yr5Var = (yr5) obj;
        if (yr5.class.equals(yr5.class) && Float.compare(this.a, yr5Var.a) == 0 && m4f.a(null, null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{yr5.class, Float.valueOf(this.a), null});
    }
}
