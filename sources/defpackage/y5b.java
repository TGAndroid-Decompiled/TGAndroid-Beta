package defpackage;
public final class y5b {
    public static final y5b f = new y5b(vzb.b, 0, 0, 0);
    public final int a;
    public final vzb b;
    public final int c;
    public final int d;
    public final byte e;

    public y5b(vzb vzbVar, int i, int i2, int i3) {
        byte b;
        this.b = vzbVar;
        this.a = i;
        this.c = i2;
        this.d = i3;
        if (i2 > 62) {
            b = 21;
        } else if (i2 > 31) {
            b = 20;
        } else if (i2 > 0) {
            b = 10;
        } else {
            b = 0;
        }
        this.e = b;
    }

    public final y5b a(int i) {
        int i2;
        vzb vzbVar = this.b;
        int i3 = this.a;
        int i4 = this.d;
        if (i3 == 4 || i3 == 2) {
            int[] iArr = uj5.b[i3];
            i3 = 0;
            int i5 = iArr[0];
            int i6 = 65535 & i5;
            int i7 = i5 >> 16;
            vzbVar.getClass();
            i4 += i7;
            vzbVar = new ura(vzbVar, i6, i7);
        }
        int i8 = this.c;
        if (i8 != 0 && i8 != 31) {
            if (i8 == 62) {
                i2 = 9;
            } else {
                i2 = 8;
            }
        } else {
            i2 = 18;
        }
        int i9 = i8 + 1;
        y5b y5bVar = new y5b(vzbVar, i3, i9, i4 + i2);
        if (i9 == 2078) {
            return y5bVar.b(i + 1);
        }
        return y5bVar;
    }

    public final y5b b(int i) {
        int i2 = this.c;
        if (i2 == 0) {
            return this;
        }
        vzb vzbVar = this.b;
        vzbVar.getClass();
        return new y5b(new nj0(vzbVar, i - i2, i2), this.a, 0, this.d);
    }

    public final boolean c(y5b y5bVar) {
        int i = this.d + (uj5.b[this.a][y5bVar.a] >> 16);
        int i2 = y5bVar.c;
        int i3 = this.c;
        if (i3 < i2) {
            i += y5bVar.e - this.e;
        } else if (i3 > i2 && i2 > 0) {
            i += 10;
        }
        if (i <= y5bVar.d) {
            return true;
        }
        return false;
    }

    public final y5b d(int i, int i2) {
        int i3;
        int i4 = this.d;
        vzb vzbVar = this.b;
        int i5 = this.a;
        if (i != i5) {
            int i6 = uj5.b[i5][i];
            int i7 = 65535 & i6;
            int i8 = i6 >> 16;
            vzbVar.getClass();
            i4 += i8;
            vzbVar = new ura(vzbVar, i7, i8);
        }
        if (i == 2) {
            i3 = 4;
        } else {
            i3 = 5;
        }
        vzbVar.getClass();
        return new y5b(new ura(vzbVar, i2, i3), i, 0, i4 + i3);
    }

    public final y5b e(int i, int i2) {
        int i3;
        int i4 = this.a;
        if (i4 == 2) {
            i3 = 4;
        } else {
            i3 = 5;
        }
        int i5 = uj5.d[i4][i];
        vzb vzbVar = this.b;
        vzbVar.getClass();
        return new y5b(new ura(new ura(vzbVar, i5, i3), i2, 5), i4, 0, this.d + i3 + 5);
    }

    public final String toString() {
        return String.format("%s bits=%d bytes=%d", uj5.a[this.a], Integer.valueOf(this.d), Integer.valueOf(this.c));
    }
}
