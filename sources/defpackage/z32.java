package defpackage;
public final class z32 {
    public int a = 1;
    public int b;
    public int c;
    public int d;
    public int e;

    public final boolean a() {
        int i;
        int i2;
        int i3;
        int i4 = this.a;
        int i5 = 2;
        if ((i4 & 7) != 0) {
            int i6 = this.d;
            int i7 = this.b;
            if (i6 > i7) {
                i3 = 1;
            } else if (i6 == i7) {
                i3 = 2;
            } else {
                i3 = 4;
            }
            if ((i3 & i4) == 0) {
                return false;
            }
        }
        if ((i4 & 112) != 0) {
            int i8 = this.d;
            int i9 = this.c;
            if (i8 > i9) {
                i2 = 1;
            } else if (i8 == i9) {
                i2 = 2;
            } else {
                i2 = 4;
            }
            if (((i2 << 4) & i4) == 0) {
                return false;
            }
        }
        if ((i4 & 1792) != 0) {
            int i10 = this.e;
            int i11 = this.b;
            if (i10 > i11) {
                i = 1;
            } else if (i10 == i11) {
                i = 2;
            } else {
                i = 4;
            }
            if (((i << 8) & i4) == 0) {
                return false;
            }
        }
        if ((i4 & 28672) != 0) {
            int i12 = this.e;
            int i13 = this.c;
            if (i12 > i13) {
                i5 = 1;
            } else if (i12 != i13) {
                i5 = 4;
            }
            if ((i4 & (i5 << 12)) == 0) {
                return false;
            }
        }
        return true;
    }

    public final void b(int i, int i2, int i3, int i4) {
        int max = Math.max(1, i3);
        int max2 = Math.max(0, i4);
        int max3 = Math.max(i2, max2);
        int max4 = Math.max(0, i - (max3 << 1));
        int i5 = (max - 1) * max2;
        int max5 = Math.max(0, (max4 - i5) / max);
        int max6 = Math.max(0, (max4 - (max5 * max)) - i5);
        int i6 = max6 / 2;
        this.a = max;
        this.b = max2;
        this.c = max5;
        this.d = max3 + i6;
        this.e = ((max6 - i6) + max3) - max2;
    }
}
