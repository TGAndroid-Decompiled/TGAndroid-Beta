package defpackage;
public final class zbb {
    public static final zbb f = new zbb(z6c.b, 0, 0, 0);
    public final int a;
    public final z6c b;
    public final int c;
    public final int d;
    public final byte e;

    public zbb(z6c z6cVar, int i, int i2, int i3) {
        byte b;
        this.b = z6cVar;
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

    public final zbb a(int i) {
        int i2;
        z6c z6cVar = this.b;
        int i3 = this.a;
        int i4 = this.d;
        if (i3 == 4 || i3 == 2) {
            int[] iArr = ym5.b[i3];
            i3 = 0;
            int i5 = iArr[0];
            int i6 = 65535 & i5;
            int i7 = i5 >> 16;
            z6cVar.getClass();
            i4 += i7;
            z6cVar = new yxa(z6cVar, i6, i7);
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
        zbb zbbVar = new zbb(z6cVar, i3, i9, i4 + i2);
        if (i9 == 2078) {
            return zbbVar.b(i + 1);
        }
        return zbbVar;
    }

    public final zbb b(int i) {
        int i2 = this.c;
        if (i2 == 0) {
            return this;
        }
        z6c z6cVar = this.b;
        z6cVar.getClass();
        return new zbb(new yj0(z6cVar, i - i2, i2), this.a, 0, this.d);
    }

    public final boolean c(zbb zbbVar) {
        int i = this.d + (ym5.b[this.a][zbbVar.a] >> 16);
        int i2 = zbbVar.c;
        int i3 = this.c;
        if (i3 < i2) {
            i += zbbVar.e - this.e;
        } else if (i3 > i2 && i2 > 0) {
            i += 10;
        }
        if (i <= zbbVar.d) {
            return true;
        }
        return false;
    }

    public final zbb d(int i, int i2) {
        int i3;
        int i4 = this.d;
        z6c z6cVar = this.b;
        int i5 = this.a;
        if (i != i5) {
            int i6 = ym5.b[i5][i];
            int i7 = 65535 & i6;
            int i8 = i6 >> 16;
            z6cVar.getClass();
            i4 += i8;
            z6cVar = new yxa(z6cVar, i7, i8);
        }
        if (i == 2) {
            i3 = 4;
        } else {
            i3 = 5;
        }
        z6cVar.getClass();
        return new zbb(new yxa(z6cVar, i2, i3), i, 0, i4 + i3);
    }

    public final zbb e(int i, int i2) {
        int i3;
        int i4 = this.a;
        if (i4 == 2) {
            i3 = 4;
        } else {
            i3 = 5;
        }
        int i5 = ym5.d[i4][i];
        z6c z6cVar = this.b;
        z6cVar.getClass();
        return new zbb(new yxa(new yxa(z6cVar, i5, i3), i2, 5), i4, 0, this.d + i3 + 5);
    }

    public final String toString() {
        return String.format("%s bits=%d bytes=%d", ym5.a[this.a], Integer.valueOf(this.d), Integer.valueOf(this.c));
    }
}
