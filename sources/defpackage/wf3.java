package defpackage;
public final class wf3 {
    public final c59 a;
    public final byte b;
    public final byte c;

    public wf3(c59 c59Var, int i, int i2) {
        z1f.a(c59Var, "Null dependency anInterface.");
        this.a = c59Var;
        this.b = i;
        this.c = i2;
    }

    public static wf3 a(c59 c59Var) {
        return new wf3(c59Var, 1, 0);
    }

    public static wf3 b(Class cls) {
        return new wf3(1, 0, cls);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof wf3) {
            wf3 wf3Var = (wf3) obj;
            if (this.a.equals(wf3Var.a) && this.b == wf3Var.b && this.c == wf3Var.c) {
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
                    h27.c(nm9.j(b2, "Unsupported injection: "));
                    return null;
                }
            } else {
                str2 = "provider";
            }
        } else {
            str2 = "direct";
        }
        return m00.k(sb, str2, "}");
    }

    public wf3(int i, int i2, Class cls) {
        this(c59.a(cls), i, i2);
    }
}
