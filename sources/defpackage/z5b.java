package defpackage;
public final class z5b {
    public static final z5b f = new z5b(wzb.b, 0, 0, 0);
    public final int a;
    public final wzb b;
    public final int c;
    public final int d;
    public final byte e;

    public z5b(wzb wzbVar, int i, int i2, int i3) {
        byte b;
        this.b = wzbVar;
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
        wzb wzbVar = this.b;
        int i3 = this.a;
        int i4 = this.d;
        if (i3 == 4 || i3 == 2) {
            int[] iArr = vj5.b[i3];
            i3 = 0;
            int i5 = iArr[0];
            int i6 = 65535 & i5;
            int i7 = i5 >> 16;
            wzbVar.getClass();
            i4 += i7;
            wzbVar = new vra(wzbVar, i6, i7);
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
        z5b z5bVar = new z5b(wzbVar, i3, i9, i4 + i2);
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
        wzb wzbVar = this.b;
        wzbVar.getClass();
        return new z5b(new nj0(wzbVar, i - i2, i2), this.a, 0, this.d);
    }

    public final boolean c(z5b z5bVar) {
        int i = this.d + (vj5.b[this.a][z5bVar.a] >> 16);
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
        wzb wzbVar = this.b;
        int i5 = this.a;
        if (i != i5) {
            int i6 = vj5.b[i5][i];
            int i7 = 65535 & i6;
            int i8 = i6 >> 16;
            wzbVar.getClass();
            i4 += i8;
            wzbVar = new vra(wzbVar, i7, i8);
        }
        if (i == 2) {
            i3 = 4;
        } else {
            i3 = 5;
        }
        wzbVar.getClass();
        return new z5b(new vra(wzbVar, i2, i3), i, 0, i4 + i3);
    }

    public final z5b e(int i, int i2) {
        int i3;
        int i4 = this.a;
        if (i4 == 2) {
            i3 = 4;
        } else {
            i3 = 5;
        }
        int i5 = vj5.d[i4][i];
        wzb wzbVar = this.b;
        wzbVar.getClass();
        return new z5b(new vra(new vra(wzbVar, i5, i3), i2, 5), i4, 0, this.d + i3 + 5);
    }

    public final String toString() {
        return String.format("%s bits=%d bytes=%d", vj5.a[this.a], Integer.valueOf(this.d), Integer.valueOf(this.c));
    }
}
