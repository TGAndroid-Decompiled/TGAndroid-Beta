package defpackage;

import android.graphics.Insets;
public final class yv5 {
    public static final yv5 e = new yv5(0, 0, 0, 0);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public yv5(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static yv5 a(yv5 yv5Var, yv5 yv5Var2) {
        return b(Math.max(yv5Var.a, yv5Var2.a), Math.max(yv5Var.b, yv5Var2.b), Math.max(yv5Var.c, yv5Var2.c), Math.max(yv5Var.d, yv5Var2.d));
    }

    public static yv5 b(int i, int i2, int i3, int i4) {
        if (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            return e;
        }
        return new yv5(i, i2, i3, i4);
    }

    public static yv5 c(Insets insets) {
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
        if (obj == null || yv5.class != obj.getClass()) {
            return false;
        }
        yv5 yv5Var = (yv5) obj;
        if (this.d == yv5Var.d && this.a == yv5Var.a && this.c == yv5Var.c && this.b == yv5Var.b) {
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
