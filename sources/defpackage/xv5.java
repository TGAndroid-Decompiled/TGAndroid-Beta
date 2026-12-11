package defpackage;

import android.graphics.Insets;
public final class xv5 {
    public static final xv5 e = new xv5(0, 0, 0, 0);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public xv5(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static xv5 a(xv5 xv5Var, xv5 xv5Var2) {
        return b(Math.max(xv5Var.a, xv5Var2.a), Math.max(xv5Var.b, xv5Var2.b), Math.max(xv5Var.c, xv5Var2.c), Math.max(xv5Var.d, xv5Var2.d));
    }

    public static xv5 b(int i, int i2, int i3, int i4) {
        if (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            return e;
        }
        return new xv5(i, i2, i3, i4);
    }

    public static xv5 c(Insets insets) {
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
        return sd.m(this.a, this.b, this.c, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || xv5.class != obj.getClass()) {
            return false;
        }
        xv5 xv5Var = (xv5) obj;
        if (this.d == xv5Var.d && this.a == xv5Var.a && this.c == xv5Var.c && this.b == xv5Var.b) {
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
