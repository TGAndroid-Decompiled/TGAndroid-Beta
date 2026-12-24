package defpackage;
public final class zc0 extends lz7 {
    public final kz7 a;
    public final jz7 b;

    public zc0(kz7 kz7Var, jz7 jz7Var) {
        this.a = kz7Var;
        this.b = jz7Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof lz7) {
            lz7 lz7Var = (lz7) obj;
            kz7 kz7Var = this.a;
            if (kz7Var != null ? kz7Var.equals(((zc0) lz7Var).a) : ((zc0) lz7Var).a == null) {
                jz7 jz7Var = this.b;
                zc0 zc0Var = (zc0) lz7Var;
                if (jz7Var != null ? jz7Var.equals(zc0Var.b) : zc0Var.b == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i = 0;
        kz7 kz7Var = this.a;
        if (kz7Var == null) {
            hashCode = 0;
        } else {
            hashCode = kz7Var.hashCode();
        }
        int i2 = (hashCode ^ 1000003) * 1000003;
        jz7 jz7Var = this.b;
        if (jz7Var != null) {
            i = jz7Var.hashCode();
        }
        return i2 ^ i;
    }

    public final String toString() {
        return "NetworkConnectionInfo{networkType=" + this.a + ", mobileSubtype=" + this.b + "}";
    }
}
