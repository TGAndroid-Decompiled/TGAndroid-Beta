package defpackage;

import j$.util.Objects;
public final class zs5 {
    public final String a;
    public final byte b;
    public final double c;
    public final String d;

    public zs5(int i, String str, String str2) {
        boolean z = true;
        if (i == 1 && !str2.startsWith("0x") && !str2.startsWith("0X")) {
            z = false;
        }
        i4h.q(z);
        this.a = str;
        this.b = i;
        this.d = str2;
        this.c = 0.0d;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof zs5) {
                zs5 zs5Var = (zs5) obj;
                if (this.b == zs5Var.b && Double.compare(this.c, zs5Var.c) == 0 && this.a.equals(zs5Var.a) && Objects.equals(this.d, zs5Var.d)) {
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

    public zs5(String str, double d) {
        this.a = str;
        this.b = (byte) 2;
        this.c = d;
        this.d = null;
    }
}
