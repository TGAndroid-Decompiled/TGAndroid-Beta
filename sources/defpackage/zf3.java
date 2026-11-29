package defpackage;
public final class zf3 {
    public final z29 a;
    public final byte b;
    public final byte c;

    public zf3(z29 z29Var, int i, int i2) {
        nze.a(z29Var, "Null dependency anInterface.");
        this.a = z29Var;
        this.b = i;
        this.c = i2;
    }

    public static zf3 a(z29 z29Var) {
        return new zf3(z29Var, 1, 0);
    }

    public static zf3 b(Class cls) {
        return new zf3(1, 0, cls);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zf3) {
            zf3 zf3Var = (zf3) obj;
            if (this.a.equals(zf3Var.a) && this.b == zf3Var.b && this.c == zf3Var.c) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.c;
    }

    public final String toString() {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder("Dependency{anInterface=");
        sb.append(this.a);
        sb.append(", type=");
        byte b = this.b;
        if (b == 1) {
            str = "required";
        } else if (b == 0) {
            str = "optional";
        } else {
            str = "set";
        }
        sb.append(str);
        sb.append(", injection=");
        byte b2 = this.c;
        if (b2 != 0) {
            if (b2 != 1) {
                if (b2 == 2) {
                    str2 = "deferred";
                } else {
                    c17.c(mk9.k(b2, "Unsupported injection: "));
                    return null;
                }
            } else {
                str2 = "provider";
            }
        } else {
            str2 = "direct";
        }
        return b10.k(sb, str2, "}");
    }

    public zf3(int i, int i2, Class cls) {
        this(z29.a(cls), i, i2);
    }
}
