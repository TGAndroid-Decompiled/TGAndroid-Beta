package defpackage;

import j$.util.Objects;
public final class xh0 {
    public final String a;
    public final String b;
    public final int c;
    public final int d;

    public xh0(int i, int i2, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xh0)) {
            return false;
        }
        xh0 xh0Var = (xh0) obj;
        if (this.c == xh0Var.c && this.d == xh0Var.d && Objects.equals(this.a, xh0Var.a) && Objects.equals(this.b, xh0Var.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, Integer.valueOf(this.c), Integer.valueOf(this.d));
    }
}
