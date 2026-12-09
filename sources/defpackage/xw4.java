package defpackage;
public final class xw4 {
    public static final l23 k = new l23((byte) 21);
    public final int a;
    public final int b;
    public final boolean c;
    public final long d;
    public final String e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final long j;

    public xw4(int i, int i2, int i3, int i4, int i5, int i6, long j, long j2, String str, boolean z) {
        this.a = i;
        this.b = i2;
        this.c = z;
        this.d = j;
        this.e = str;
        this.f = i3;
        this.g = i4;
        this.h = i5;
        this.i = i6;
        this.j = j2;
    }

    public static int a(xw4 xw4Var, xw4 xw4Var2) {
        int i = (xw4Var.d > xw4Var2.d ? 1 : (xw4Var.d == xw4Var2.d ? 0 : -1));
        if (i != 0) {
            if (i <= 0) {
                return 1;
            }
            return -1;
        }
        boolean z = xw4Var.c;
        if (z != xw4Var2.c) {
            if (z) {
                return 1;
            }
            return -1;
        }
        return Integer.compare(xw4Var2.a, xw4Var.a);
    }

    public final long b() {
        long j;
        if (this.c) {
            j = 4294967296L;
        } else {
            j = 0;
        }
        return j | (this.a & 4294967295L);
    }

    public final boolean c(xw4 xw4Var) {
        if (this.a == xw4Var.a && this.c == xw4Var.c && this.b == xw4Var.b && this.d == xw4Var.d && this.f == xw4Var.f && this.g == xw4Var.g && this.h == xw4Var.h && this.i == xw4Var.i && this.j == xw4Var.j) {
            String str = xw4Var.e;
            String str2 = this.e;
            if (str2 == null) {
                if (str == null) {
                    return true;
                }
                return false;
            } else if (str2.equals(str)) {
                return true;
            } else {
                return false;
            }
        }
        return false;
    }

    public final String toString() {
        String str;
        if (this.c) {
            str = "v";
        } else {
            str = "p";
        }
        return str + this.a + "@" + this.d;
    }
}
