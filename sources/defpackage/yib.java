package defpackage;
public final class yib {
    public static final yib f = new yib(ndc.b, 0, 0, 0);
    public final int a;
    public final ndc b;
    public final int c;
    public final int d;
    public final byte e;

    public yib(ndc ndcVar, int i, int i2, int i3) {
        byte b;
        this.b = ndcVar;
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

    public final yib a(int i) {
        int i2;
        ndc ndcVar = this.b;
        int i3 = this.a;
        int i4 = this.d;
        if (i3 == 4 || i3 == 2) {
            int[] iArr = is5.b[i3];
            i3 = 0;
            int i5 = iArr[0];
            int i6 = 65535 & i5;
            int i7 = i5 >> 16;
            ndcVar.getClass();
            i4 += i7;
            ndcVar = new r4b(ndcVar, i6, i7);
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
        yib yibVar = new yib(ndcVar, i3, i9, i4 + i2);
        if (i9 == 2078) {
            return yibVar.b(i + 1);
        }
        return yibVar;
    }

    public final yib b(int i) {
        int i2 = this.c;
        if (i2 == 0) {
            return this;
        }
        ndc ndcVar = this.b;
        ndcVar.getClass();
        return new yib(new kl0(ndcVar, i - i2, i2), this.a, 0, this.d);
    }

    public final boolean c(yib yibVar) {
        int i = this.d + (is5.b[this.a][yibVar.a] >> 16);
        int i2 = yibVar.c;
        int i3 = this.c;
        if (i3 < i2) {
            i += yibVar.e - this.e;
        } else if (i3 > i2 && i2 > 0) {
            i += 10;
        }
        if (i <= yibVar.d) {
            return true;
        }
        return false;
    }

    public final yib d(int i, int i2) {
        int i3;
        int i4 = this.d;
        ndc ndcVar = this.b;
        int i5 = this.a;
        if (i != i5) {
            int i6 = is5.b[i5][i];
            int i7 = 65535 & i6;
            int i8 = i6 >> 16;
            ndcVar.getClass();
            i4 += i8;
            ndcVar = new r4b(ndcVar, i7, i8);
        }
        if (i == 2) {
            i3 = 4;
        } else {
            i3 = 5;
        }
        ndcVar.getClass();
        return new yib(new r4b(ndcVar, i2, i3), i, 0, i4 + i3);
    }

    public final yib e(int i, int i2) {
        int i3;
        int i4 = this.a;
        if (i4 == 2) {
            i3 = 4;
        } else {
            i3 = 5;
        }
        int i5 = is5.d[i4][i];
        ndc ndcVar = this.b;
        ndcVar.getClass();
        return new yib(new r4b(new r4b(ndcVar, i5, i3), i2, 5), i4, 0, this.d + i3 + 5);
    }

    public final String toString() {
        return String.format("%s bits=%d bytes=%d", is5.a[this.a], Integer.valueOf(this.d), Integer.valueOf(this.c));
    }
}
