package defpackage;

import android.graphics.Insets;
public final class xw5 {
    public static final xw5 e = new xw5(0, 0, 0, 0);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public xw5(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static xw5 a(xw5 xw5Var, xw5 xw5Var2) {
        return b(Math.max(xw5Var.a, xw5Var2.a), Math.max(xw5Var.b, xw5Var2.b), Math.max(xw5Var.c, xw5Var2.c), Math.max(xw5Var.d, xw5Var2.d));
    }

    public static xw5 b(int i, int i2, int i3, int i4) {
        if (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            return e;
        }
        return new xw5(i, i2, i3, i4);
    }

    public static xw5 c(Insets insets) {
        int i;
        int i2;
        int i3;
        int i4;
        i = insets.left;
        i2 = insets.top;
        i3 = insets.right;
        i4 = insets.bottom;
        return b(i, i2, i3, i4);
    }

    public final Insets d() {
        return td.m(this.a, this.b, this.c, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || xw5.class != obj.getClass()) {
            return false;
        }
        xw5 xw5Var = (xw5) obj;
        if (this.d == xw5Var.d && this.a == xw5Var.a && this.c == xw5Var.c && this.b == xw5Var.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        return "Insets{left=" + this.a + ", top=" + this.b + ", right=" + this.c + ", bottom=" + this.d + '}';
    }
}
