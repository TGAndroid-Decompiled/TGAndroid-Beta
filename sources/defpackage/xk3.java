package defpackage;
public final class xk3 {
    public final yh9 a;
    public final byte b;
    public final byte c;

    public xk3(yh9 yh9Var, int i, int i2) {
        k4h.a(yh9Var, "Null dependency anInterface.");
        this.a = yh9Var;
        this.b = i;
        this.c = i2;
    }

    public static xk3 a(yh9 yh9Var) {
        return new xk3(yh9Var, 1, 0);
    }

    public static xk3 b(Class cls) {
        return new xk3(1, 0, cls);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof xk3) {
            xk3 xk3Var = (xk3) obj;
            if (this.a.equals(xk3Var.a) && this.b == xk3Var.b && this.c == xk3Var.c) {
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
                    bt7.j(ayb.i(b2, "Unsupported injection: "));
                    return null;
                }
            } else {
                str2 = "provider";
            }
        } else {
            str2 = "direct";
        }
        return w50.k(sb, str2, "}");
    }

    public xk3(int i, int i2, Class cls) {
        this(yh9.a(cls), i, i2);
    }
}
