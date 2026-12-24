package defpackage;
public final class xjb {
    public static final xjb f = new xjb(xec.b, 0, 0, 0);
    public final int a;
    public final xec b;
    public final int c;
    public final int d;
    public final byte e;

    public xjb(xec xecVar, int i, int i2, int i3) {
        byte b;
        this.b = xecVar;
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

    public final xjb a(int i) {
        int i2;
        xec xecVar = this.b;
        int i3 = this.a;
        int i4 = this.d;
        if (i3 == 4 || i3 == 2) {
            int[] iArr = ms5.b[i3];
            i3 = 0;
            int i5 = iArr[0];
            int i6 = 65535 & i5;
            int i7 = i5 >> 16;
            xecVar.getClass();
            i4 += i7;
            xecVar = new q5b(xecVar, i6, i7);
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
        xjb xjbVar = new xjb(xecVar, i3, i9, i4 + i2);
        if (i9 == 2078) {
            return xjbVar.b(i + 1);
        }
        return xjbVar;
    }

    public final xjb b(int i) {
        int i2 = this.c;
        if (i2 == 0) {
            return this;
        }
        xec xecVar = this.b;
        xecVar.getClass();
        return new xjb(new kl0(xecVar, i - i2, i2), this.a, 0, this.d);
    }

    public final boolean c(xjb xjbVar) {
        int i = this.d + (ms5.b[this.a][xjbVar.a] >> 16);
        int i2 = xjbVar.c;
        int i3 = this.c;
        if (i3 < i2) {
            i += xjbVar.e - this.e;
        } else if (i3 > i2 && i2 > 0) {
            i += 10;
        }
        if (i <= xjbVar.d) {
            return true;
        }
        return false;
    }

    public final xjb d(int i, int i2) {
        int i3;
        int i4 = this.d;
        xec xecVar = this.b;
        int i5 = this.a;
        if (i != i5) {
            int i6 = ms5.b[i5][i];
            int i7 = 65535 & i6;
            int i8 = i6 >> 16;
            xecVar.getClass();
            i4 += i8;
            xecVar = new q5b(xecVar, i7, i8);
        }
        if (i == 2) {
            i3 = 4;
        } else {
            i3 = 5;
        }
        xecVar.getClass();
        return new xjb(new q5b(xecVar, i2, i3), i, 0, i4 + i3);
    }

    public final xjb e(int i, int i2) {
        int i3;
        int i4 = this.a;
        if (i4 == 2) {
            i3 = 4;
        } else {
            i3 = 5;
        }
        int i5 = ms5.d[i4][i];
        xec xecVar = this.b;
        xecVar.getClass();
        return new xjb(new q5b(new q5b(xecVar, i5, i3), i2, 5), i4, 0, this.d + i3 + 5);
    }

    public final String toString() {
        return String.format("%s bits=%d bytes=%d", ms5.a[this.a], Integer.valueOf(this.d), Integer.valueOf(this.c));
    }
}
