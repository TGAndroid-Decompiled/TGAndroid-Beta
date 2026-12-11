package defpackage;
public final class zg3 {
    public final i89 a;
    public final byte b;
    public final byte c;

    public zg3(i89 i89Var, int i, int i2) {
        h5f.a(i89Var, "Null dependency anInterface.");
        this.a = i89Var;
        this.b = i;
        this.c = i2;
    }

    public static zg3 a(i89 i89Var) {
        return new zg3(i89Var, 1, 0);
    }

    public static zg3 b(Class cls) {
        return new zg3(1, 0, cls);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zg3) {
            zg3 zg3Var = (zg3) obj;
            if (this.a.equals(zg3Var.a) && this.b == zg3Var.b && this.c == zg3Var.c) {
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
                    k47.b(gp9.k(b2, "Unsupported injection: "));
                    return null;
                }
            } else {
                str2 = "provider";
            }
        } else {
            str2 = "direct";
        }
        return j10.k(sb, str2, "}");
    }

    public zg3(int i, int i2, Class cls) {
        this(i89.a(cls), i, i2);
    }
}
