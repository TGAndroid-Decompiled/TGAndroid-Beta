package defpackage;

import j$.util.Objects;
public final class xj5 {
    public final String a;
    public final byte b;
    public final double c;
    public final String d;

    public xj5(int i, String str, String str2) {
        boolean z = true;
        if (i == 1 && !str2.startsWith("0x") && !str2.startsWith("0X")) {
            z = false;
        }
        u1f.p(z);
        this.a = str;
        this.b = i;
        this.d = str2;
        this.c = 0.0d;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof xj5) {
                xj5 xj5Var = (xj5) obj;
                if (this.b == xj5Var.b && Double.compare(this.c, xj5Var.c) == 0 && this.a.equals(xj5Var.a) && Objects.equals(this.d, xj5Var.d)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(this.a, Integer.valueOf(this.b), Double.valueOf(this.c), this.d);
    }

    public xj5(String str, double d) {
        this.a = str;
        this.b = (byte) 2;
        this.c = d;
        this.d = null;
    }
}
