package defpackage;

import java.io.Serializable;
import java.util.Arrays;
public final class xv4 {
    public int a;
    public int b;
    public int c;
    public int d;
    public Serializable e;

    public xv4(int i) {
        boolean z;
        if (i >= 0 && i <= 1073741824) {
            z = true;
        } else {
            z = false;
        }
        a7i.f(z);
        i = i == 0 ? 1 : i;
        i = Integer.bitCount(i) != 1 ? Integer.highestOneBit(i - 1) << 1 : i;
        this.a = 0;
        this.b = -1;
        this.c = 0;
        this.e = new long[i];
        this.d = i - 1;
    }

    public final void a(int i, int i2, int i3) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    this.d += i3;
                }
            } else {
                this.c += i3;
            }
        } else {
            this.b += i3;
        }
        int i4 = this.a;
        if (i4 > 0) {
            int i5 = (i4 - 1) * 3;
            int[] iArr = (int[]) this.e;
            if (iArr[i5] == i) {
                int i6 = i5 + 1;
                if (i == 0) {
                    if (iArr[i6] == i2) {
                        int i7 = i5 + 2;
                        iArr[i7] = iArr[i7] + i3;
                        return;
                    }
                } else {
                    int i8 = iArr[i6];
                    int i9 = i5 + 2;
                    int i10 = iArr[i9];
                    if (i8 + i10 == i2) {
                        iArr[i9] = i10 + i3;
                        return;
                    }
                }
            }
        }
        int i11 = (i4 + 1) * 3;
        int[] iArr2 = (int[]) this.e;
        int length = iArr2.length;
        int[] iArr3 = iArr2;
        if (i11 > length) {
            ?? copyOf = Arrays.copyOf(iArr2, iArr2.length << 1);
            this.e = copyOf;
            iArr3 = copyOf;
        }
        int i12 = this.a;
        int i13 = i12 * 3;
        iArr3[i13] = i;
        iArr3[i13 + 1] = i2;
        iArr3[i13 + 2] = i3;
        this.a = i12 + 1;
    }

    public final void b(long j) {
        int i = this.c;
        long[] jArr = (long[]) this.e;
        if (i == jArr.length) {
            int length = jArr.length << 1;
            if (length >= 0) {
                ?? r2 = new long[length];
                int length2 = jArr.length;
                int i2 = this.a;
                int i3 = length2 - i2;
                System.arraycopy(jArr, i2, r2, 0, i3);
                System.arraycopy((long[]) this.e, 0, r2, i3, i2);
                this.a = 0;
                int i4 = this.c;
                this.b = i4 - 1;
                this.e = r2;
                this.d = length - 1;
                i = i4;
                jArr = r2;
            } else {
                une.a();
                return;
            }
        }
        int i5 = (this.b + 1) & this.d;
        this.b = i5;
        jArr[i5] = j;
        this.c = i + 1;
    }

    public final void c() {
        boolean z;
        int i;
        int i2 = this.c;
        if (i2 >= 0 && (i2 < (i = this.a) || (i2 == i && this.d == 0))) {
            z = true;
        } else {
            z = false;
        }
        a7i.q(z);
    }

    public final boolean d(int i) {
        int i2 = this.c;
        int i3 = i / 8;
        int i4 = i2 + i3;
        int i5 = (this.d + i) - (i3 << 3);
        if (i5 > 7) {
            i4++;
            i5 -= 8;
        }
        while (true) {
            i2++;
            if (i2 > i4 || i4 > this.a) {
                break;
            } else if (l(i2)) {
                i4++;
                i2 += 2;
            }
        }
        int i6 = this.a;
        if (i4 < i6 || (i4 == i6 && i5 == 0)) {
            return true;
        }
        return false;
    }

    public final boolean e() {
        boolean z;
        int i = this.c;
        int i2 = this.d;
        int i3 = 0;
        while (this.c < this.a && !g()) {
            i3++;
        }
        if (this.c == this.a) {
            z = true;
        } else {
            z = false;
        }
        this.c = i;
        this.d = i2;
        if (z || !d((i3 << 1) + 1)) {
            return false;
        }
        return true;
    }

    public final long f() {
        if (this.c != 0) {
            return ((long[]) this.e)[this.a];
        }
        c85.o();
        return 0L;
    }

    public final boolean g() {
        boolean z;
        if ((((byte[]) this.e)[this.c] & (128 >> this.d)) != 0) {
            z = true;
        } else {
            z = false;
        }
        m();
        return z;
    }

    public final int h(int i) {
        int i2;
        int i3;
        this.d += i;
        int i4 = 0;
        while (true) {
            i2 = this.d;
            i3 = 2;
            if (i2 <= 8) {
                break;
            }
            int i5 = i2 - 8;
            this.d = i5;
            int i6 = this.c;
            i4 |= (((byte[]) this.e)[i6] & 255) << i5;
            if (!l(i6 + 1)) {
                i3 = 1;
            }
            this.c = i6 + i3;
        }
        int i7 = this.c;
        int i8 = (i4 | ((((byte[]) this.e)[i7] & 255) >> (8 - i2))) & ((-1) >>> (32 - i));
        if (i2 == 8) {
            this.d = 0;
            if (!l(i7 + 1)) {
                i3 = 1;
            }
            this.c = i7 + i3;
        }
        c();
        return i8;
    }

    public final int i() {
        int i = 0;
        int i2 = 0;
        while (!g()) {
            i2++;
        }
        int i3 = (1 << i2) - 1;
        if (i2 > 0) {
            i = h(i2);
        }
        return i3 + i;
    }

    public final int j() {
        int i;
        int i2 = i();
        if (i2 % 2 == 0) {
            i = -1;
        } else {
            i = 1;
        }
        return ((i2 + 1) / 2) * i;
    }

    public final long k() {
        int i = this.c;
        if (i != 0) {
            int i2 = this.a;
            long j = ((long[]) this.e)[i2];
            this.a = (i2 + 1) & this.d;
            this.c = i - 1;
            return j;
        }
        c85.o();
        return 0L;
    }

    public final boolean l(int i) {
        int i2 = i - 2;
        if (this.b <= i2 && i < this.a) {
            byte[] bArr = (byte[]) this.e;
            if (bArr[i] == 3 && bArr[i2] == 0 && bArr[i - 1] == 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void m() {
        int i = 1;
        int i2 = this.d + 1;
        this.d = i2;
        if (i2 == 8) {
            this.d = 0;
            int i3 = this.c;
            if (l(i3 + 1)) {
                i = 2;
            }
            this.c = i3 + i;
        }
        c();
    }

    public final void n(int i) {
        int i2 = this.c;
        int i3 = i / 8;
        int i4 = i2 + i3;
        this.c = i4;
        int i5 = (i - (i3 << 3)) + this.d;
        this.d = i5;
        if (i5 > 7) {
            this.c = i4 + 1;
            this.d = i5 - 8;
        }
        while (true) {
            i2++;
            if (i2 <= this.c) {
                if (l(i2)) {
                    this.c++;
                    i2 += 2;
                }
            } else {
                c();
                return;
            }
        }
    }

    public xv4(byte[] bArr, int i, int i2) {
        this.e = bArr;
        this.b = i;
        this.c = i;
        this.a = i2;
        this.d = 0;
        c();
    }
}
