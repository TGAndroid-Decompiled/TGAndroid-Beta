package defpackage;

import android.graphics.Insets;
public final class x26 {
    public static final x26 e = new x26(0, 0, 0, 0);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public x26(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static x26 a(x26 x26Var, x26 x26Var2) {
        return b(Math.max(x26Var.a, x26Var2.a), Math.max(x26Var.b, x26Var2.b), Math.max(x26Var.c, x26Var2.c), Math.max(x26Var.d, x26Var2.d));
    }

    public static x26 b(int i, int i2, int i3, int i4) {
        if (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            return e;
        }
        return new x26(i, i2, i3, i4);
    }

    public static x26 c(Insets insets) {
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
        return ue.u(this.a, this.b, this.c, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || x26.class != obj.getClass()) {
            return false;
        }
        x26 x26Var = (x26) obj;
        if (this.d == x26Var.d && this.a == x26Var.a && this.c == x26Var.c && this.b == x26Var.b) {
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
