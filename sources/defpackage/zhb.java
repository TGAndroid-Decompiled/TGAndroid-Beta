package defpackage;
public final class zhb {
    public static final zhb f = new zhb(rcc.b, 0, 0, 0);
    public final int a;
    public final rcc b;
    public final int c;
    public final int d;
    public final byte e;

    public zhb(rcc rccVar, int i, int i2, int i3) {
        byte b;
        this.b = rccVar;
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

    public final zhb a(int i) {
        int i2;
        rcc rccVar = this.b;
        int i3 = this.a;
        int i4 = this.d;
        if (i3 == 4 || i3 == 2) {
            int[] iArr = fr5.b[i3];
            i3 = 0;
            int i5 = iArr[0];
            int i6 = 65535 & i5;
            int i7 = i5 >> 16;
            rccVar.getClass();
            i4 += i7;
            rccVar = new u3b(rccVar, i6, i7);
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
        zhb zhbVar = new zhb(rccVar, i3, i9, i4 + i2);
        if (i9 == 2078) {
            return zhbVar.b(i + 1);
        }
        return zhbVar;
    }

    public final zhb b(int i) {
        int i2 = this.c;
        if (i2 == 0) {
            return this;
        }
        rcc rccVar = this.b;
        rccVar.getClass();
        return new zhb(new kk0(rccVar, i - i2, i2), this.a, 0, this.d);
    }

    public final boolean c(zhb zhbVar) {
        int i = this.d + (fr5.b[this.a][zhbVar.a] >> 16);
        int i2 = zhbVar.c;
        int i3 = this.c;
        if (i3 < i2) {
            i += zhbVar.e - this.e;
        } else if (i3 > i2 && i2 > 0) {
            i += 10;
        }
        if (i <= zhbVar.d) {
            return true;
        }
        return false;
    }

    public final zhb d(int i, int i2) {
        int i3;
        int i4 = this.d;
        rcc rccVar = this.b;
        int i5 = this.a;
        if (i != i5) {
            int i6 = fr5.b[i5][i];
            int i7 = 65535 & i6;
            int i8 = i6 >> 16;
            rccVar.getClass();
            i4 += i8;
            rccVar = new u3b(rccVar, i7, i8);
        }
        if (i == 2) {
            i3 = 4;
        } else {
            i3 = 5;
        }
        rccVar.getClass();
        return new zhb(new u3b(rccVar, i2, i3), i, 0, i4 + i3);
    }

    public final zhb e(int i, int i2) {
        int i3;
        int i4 = this.a;
        if (i4 == 2) {
            i3 = 4;
        } else {
            i3 = 5;
        }
        int i5 = fr5.d[i4][i];
        rcc rccVar = this.b;
        rccVar.getClass();
        return new zhb(new u3b(new u3b(rccVar, i5, i3), i2, 5), i4, 0, this.d + i3 + 5);
    }

    public final String toString() {
        return String.format("%s bits=%d bytes=%d", fr5.a[this.a], Integer.valueOf(this.d), Integer.valueOf(this.c));
    }
}
