package defpackage;
public final class zb0 extends ay7 {
    public final zx7 a;
    public final yx7 b;

    public zb0(zx7 zx7Var, yx7 yx7Var) {
        this.a = zx7Var;
        this.b = yx7Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ay7) {
            ay7 ay7Var = (ay7) obj;
            zx7 zx7Var = this.a;
            if (zx7Var != null ? zx7Var.equals(((zb0) ay7Var).a) : ((zb0) ay7Var).a == null) {
                yx7 yx7Var = this.b;
                zb0 zb0Var = (zb0) ay7Var;
                if (yx7Var != null ? yx7Var.equals(zb0Var.b) : zb0Var.b == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i = 0;
        zx7 zx7Var = this.a;
        if (zx7Var == null) {
            hashCode = 0;
        } else {
            hashCode = zx7Var.hashCode();
        }
        int i2 = (hashCode ^ 1000003) * 1000003;
        yx7 yx7Var = this.b;
        if (yx7Var != null) {
            i = yx7Var.hashCode();
        }
        return i2 ^ i;
    }

    public final String toString() {
        return "NetworkConnectionInfo{networkType=" + this.a + ", mobileSubtype=" + this.b + "}";
    }
}
