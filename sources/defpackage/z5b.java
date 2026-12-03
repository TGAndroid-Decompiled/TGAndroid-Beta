package defpackage;
public final class z5b {
    public static final z5b f = new z5b(vzb.b, 0, 0, 0);
    public final int a;
    public final vzb b;
    public final int c;
    public final int d;
    public final byte e;

    public z5b(vzb vzbVar, int i, int i2, int i3) {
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

    public final z5b a(int i) {
        int i2;
        vzb vzbVar = this.b;
        int i3 = this.a;
        int i4 = this.d;
        if (i3 == 4 || i3 == 2) {
            int[] iArr = wj5.b[i3];
            i3 = 0;
            int i5 = iArr[0];
            int i6 = 65535 & i5;
            int i7 = i5 >> 16;
            vzbVar.getClass();
            i4 += i7;
            vzbVar = new vra(vzbVar, i6, i7);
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
        z5b z5bVar = new z5b(vzbVar, i3, i9, i4 + i2);
        if (i9 == 2078) {
            return z5bVar.b(i + 1);
        }
        return z5bVar;
    }

    public final z5b b(int i) {
        int i2 = this.c;
        if (i2 == 0) {
            return this;
        }
        vzb vzbVar = this.b;
        vzbVar.getClass();
        return new z5b(new oj0(vzbVar, i - i2, i2), this.a, 0, this.d);
    }

    public final boolean c(z5b z5bVar) {
        int i = this.d + (wj5.b[this.a][z5bVar.a] >> 16);
        int i2 = z5bVar.c;
        int i3 = this.c;
        if (i3 < i2) {
            i += z5bVar.e - this.e;
        } else if (i3 > i2 && i2 > 0) {
            i += 10;
        }
        if (i <= z5bVar.d) {
            return true;
        }
        return false;
    }

    public final z5b d(int i, int i2) {
        int i3;
        int i4 = this.d;
        vzb vzbVar = this.b;
        int i5 = this.a;
        if (i != i5) {
            int i6 = wj5.b[i5][i];
            int i7 = 65535 & i6;
            int i8 = i6 >> 16;
            vzbVar.getClass();
            i4 += i8;
            vzbVar = new vra(vzbVar, i7, i8);
        }
        if (i == 2) {
            i3 = 4;
        } else {
            i3 = 5;
        }
        vzbVar.getClass();
        return new z5b(new vra(vzbVar, i2, i3), i, 0, i4 + i3);
    }

    public final z5b e(int i, int i2) {
        int i3;
        int i4 = this.a;
        if (i4 == 2) {
            i3 = 4;
        } else {
            i3 = 5;
        }
        int i5 = wj5.d[i4][i];
        vzb vzbVar = this.b;
        vzbVar.getClass();
        return new z5b(new vra(new vra(vzbVar, i5, i3), i2, 5), i4, 0, this.d + i3 + 5);
    }

    public final String toString() {
        return String.format("%s bits=%d bytes=%d", wj5.a[this.a], Integer.valueOf(this.d), Integer.valueOf(this.c));
    }
}
