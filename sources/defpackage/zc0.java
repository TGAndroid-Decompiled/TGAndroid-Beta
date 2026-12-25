package defpackage;
public final class zc0 extends xy7 {
    public final wy7 a;
    public final vy7 b;

    public zc0(wy7 wy7Var, vy7 vy7Var) {
        this.a = wy7Var;
        this.b = vy7Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof xy7) {
            xy7 xy7Var = (xy7) obj;
            wy7 wy7Var = this.a;
            if (wy7Var != null ? wy7Var.equals(((zc0) xy7Var).a) : ((zc0) xy7Var).a == null) {
                vy7 vy7Var = this.b;
                zc0 zc0Var = (zc0) xy7Var;
                if (vy7Var != null ? vy7Var.equals(zc0Var.b) : zc0Var.b == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i = 0;
        wy7 wy7Var = this.a;
        if (wy7Var == null) {
            hashCode = 0;
        } else {
            hashCode = wy7Var.hashCode();
        }
        int i2 = (hashCode ^ 1000003) * 1000003;
        vy7 vy7Var = this.b;
        if (vy7Var != null) {
            i = vy7Var.hashCode();
        }
        return i2 ^ i;
    }

    public final String toString() {
        return "NetworkConnectionInfo{networkType=" + this.a + ", mobileSubtype=" + this.b + "}";
    }
}
