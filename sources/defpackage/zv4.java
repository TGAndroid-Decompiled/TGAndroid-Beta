package defpackage;
public final class zv4 {
    public static final m03 k = new m03((byte) 22);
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

    public zv4(int i, int i2, int i3, int i4, int i5, int i6, long j, long j2, String str, boolean z) {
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

    public static int a(zv4 zv4Var, zv4 zv4Var2) {
        int i = (zv4Var.d > zv4Var2.d ? 1 : (zv4Var.d == zv4Var2.d ? 0 : -1));
        if (i != 0) {
            if (i <= 0) {
                return 1;
            }
            return -1;
        }
        boolean z = zv4Var.c;
        if (z != zv4Var2.c) {
            if (z) {
                return 1;
            }
            return -1;
        }
        return Integer.compare(zv4Var2.a, zv4Var.a);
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

    public final boolean c(zv4 zv4Var) {
        if (this.a == zv4Var.a && this.c == zv4Var.c && this.b == zv4Var.b && this.d == zv4Var.d && this.f == zv4Var.f && this.g == zv4Var.g && this.h == zv4Var.h && this.i == zv4Var.i && this.j == zv4Var.j) {
            String str = zv4Var.e;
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

    public final boolean d(zv4 zv4Var) {
        if (this.a == zv4Var.a && this.c == zv4Var.c) {
            return true;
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
