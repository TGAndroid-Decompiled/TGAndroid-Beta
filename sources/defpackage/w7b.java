package defpackage;
public final class w7b {
    public static final w7b f = new w7b(s1c.b, 0, 0, 0);
    public final int a;
    public final s1c b;
    public final int c;
    public final int d;
    public final byte e;

    public w7b(s1c s1cVar, int i, int i2, int i3) {
        byte b;
        this.b = s1cVar;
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

    public final w7b a(int i) {
        int i2;
        s1c s1cVar = this.b;
        int i3 = this.a;
        int i4 = this.d;
        if (i3 == 4 || i3 == 2) {
            int[] iArr = kk5.b[i3];
            i3 = 0;
            int i5 = iArr[0];
            int i6 = 65535 & i5;
            int i7 = i5 >> 16;
            s1cVar.getClass();
            i4 += i7;
            s1cVar = new uta(s1cVar, i6, i7);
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
        w7b w7bVar = new w7b(s1cVar, i3, i9, i4 + i2);
        if (i9 == 2078) {
            return w7bVar.b(i + 1);
        }
        return w7bVar;
    }

    public final w7b b(int i) {
        int i2 = this.c;
        if (i2 == 0) {
            return this;
        }
        s1c s1cVar = this.b;
        s1cVar.getClass();
        return new w7b(new tj0(s1cVar, i - i2, i2), this.a, 0, this.d);
    }

    public final boolean c(w7b w7bVar) {
        int i = this.d + (kk5.b[this.a][w7bVar.a] >> 16);
        int i2 = w7bVar.c;
        int i3 = this.c;
        if (i3 < i2) {
            i += w7bVar.e - this.e;
        } else if (i3 > i2 && i2 > 0) {
            i += 10;
        }
        if (i <= w7bVar.d) {
            return true;
        }
        return false;
    }

    public final w7b d(int i, int i2) {
        int i3;
        int i4 = this.d;
        s1c s1cVar = this.b;
        int i5 = this.a;
        if (i != i5) {
            int i6 = kk5.b[i5][i];
            int i7 = 65535 & i6;
            int i8 = i6 >> 16;
            s1cVar.getClass();
            i4 += i8;
            s1cVar = new uta(s1cVar, i7, i8);
        }
        if (i == 2) {
            i3 = 4;
        } else {
            i3 = 5;
        }
        s1cVar.getClass();
        return new w7b(new uta(s1cVar, i2, i3), i, 0, i4 + i3);
    }

    public final w7b e(int i, int i2) {
        int i3;
        int i4 = this.a;
        if (i4 == 2) {
            i3 = 4;
        } else {
            i3 = 5;
        }
        int i5 = kk5.d[i4][i];
        s1c s1cVar = this.b;
        s1cVar.getClass();
        return new w7b(new uta(new uta(s1cVar, i5, i3), i2, 5), i4, 0, this.d + i3 + 5);
    }

    public final String toString() {
        return String.format("%s bits=%d bytes=%d", kk5.a[this.a], Integer.valueOf(this.d), Integer.valueOf(this.c));
    }
}
