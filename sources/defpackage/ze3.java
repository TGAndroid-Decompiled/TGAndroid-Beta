package defpackage;
public final class ze3 {
    public final q29 a;
    public final byte b;
    public final byte c;

    public ze3(q29 q29Var, int i, int i2) {
        bze.a(q29Var, "Null dependency anInterface.");
        this.a = q29Var;
        this.b = i;
        this.c = i2;
    }

    public static ze3 a(q29 q29Var) {
        return new ze3(q29Var, 1, 0);
    }

    public static ze3 b(Class cls) {
        return new ze3(1, 0, cls);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ze3) {
            ze3 ze3Var = (ze3) obj;
            if (this.a.equals(ze3Var.a) && this.b == ze3Var.b && this.c == ze3Var.c) {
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
                    l07.e(ck9.k(b2, "Unsupported injection: "));
                    return null;
                }
            } else {
                str2 = "provider";
            }
        } else {
            str2 = "direct";
        }
        return b00.k(sb, str2, "}");
    }

    public ze3(int i, int i2, Class cls) {
        this(q29.a(cls), i, i2);
    }
}
