package defpackage;
public final class vw4 {
    public static final j23 k = new j23((byte) 21);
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

    public vw4(int i, int i2, int i3, int i4, int i5, int i6, long j, long j2, String str, boolean z) {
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

    public static int a(vw4 vw4Var, vw4 vw4Var2) {
        int i = (vw4Var.d > vw4Var2.d ? 1 : (vw4Var.d == vw4Var2.d ? 0 : -1));
        if (i != 0) {
            if (i <= 0) {
                return 1;
            }
            return -1;
        }
        boolean z = vw4Var.c;
        if (z != vw4Var2.c) {
            if (z) {
                return 1;
            }
            return -1;
        }
        return Integer.compare(vw4Var2.a, vw4Var.a);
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

    public final boolean c(vw4 vw4Var) {
        if (this.a == vw4Var.a && this.c == vw4Var.c && this.b == vw4Var.b && this.d == vw4Var.d && this.f == vw4Var.f && this.g == vw4Var.g && this.h == vw4Var.h && this.i == vw4Var.i && this.j == vw4Var.j) {
            String str = vw4Var.e;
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
