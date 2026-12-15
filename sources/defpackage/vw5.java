package defpackage;

import android.graphics.Insets;
public final class vw5 {
    public static final vw5 e = new vw5(0, 0, 0, 0);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public vw5(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static vw5 a(vw5 vw5Var, vw5 vw5Var2) {
        return b(Math.max(vw5Var.a, vw5Var2.a), Math.max(vw5Var.b, vw5Var2.b), Math.max(vw5Var.c, vw5Var2.c), Math.max(vw5Var.d, vw5Var2.d));
    }

    public static vw5 b(int i, int i2, int i3, int i4) {
        if (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            return e;
        }
        return new vw5(i, i2, i3, i4);
    }

    public static vw5 c(Insets insets) {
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
        if (obj == null || vw5.class != obj.getClass()) {
            return false;
        }
        vw5 vw5Var = (vw5) obj;
        if (this.d == vw5Var.d && this.a == vw5Var.a && this.c == vw5Var.c && this.b == vw5Var.b) {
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
