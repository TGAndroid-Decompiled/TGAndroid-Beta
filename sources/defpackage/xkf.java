package defpackage;
public abstract class xkf {
    public static final int[] a = {4, 6, 6, 8, 8, 8, 8, 8, 8, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12};

    public static void a(jm0 jm0Var, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3 += 2) {
            int i4 = i - i3;
            int i5 = i4;
            while (true) {
                int i6 = i + i3;
                if (i5 <= i6) {
                    jm0Var.d(i5, i4);
                    jm0Var.d(i5, i6);
                    jm0Var.d(i4, i5);
                    jm0Var.d(i6, i5);
                    i5++;
                }
            }
        }
        int i7 = i - i2;
        jm0Var.d(i7, i7);
        int i8 = i7 + 1;
        jm0Var.d(i8, i7);
        jm0Var.d(i7, i8);
        int i9 = i + i2;
        jm0Var.d(i9, i7);
        jm0Var.d(i9, i8);
        jm0Var.d(i9, i9 - 1);
    }

    public static im0 b(im0 im0Var, int i, int i2) {
        e45 e45Var;
        int i3;
        int i4 = im0Var.b / i2;
        if (i2 != 4) {
            if (i2 != 6) {
                if (i2 != 8) {
                    if (i2 != 10) {
                        if (i2 == 12) {
                            e45Var = e45.h;
                        } else {
                            po6.j(ayb.i(i2, "Unsupported word size "));
                            return null;
                        }
                    } else {
                        e45Var = e45.i;
                    }
                } else {
                    e45Var = e45.m;
                }
            } else {
                e45Var = e45.j;
            }
        } else {
            e45Var = e45.k;
        }
        us4 us4Var = new us4(e45Var);
        int i5 = i / i2;
        int[] iArr = new int[i5];
        int i6 = im0Var.b / i2;
        for (int i7 = 0; i7 < i6; i7++) {
            int i8 = 0;
            for (int i9 = 0; i9 < i2; i9++) {
                if (im0Var.d((i7 * i2) + i9)) {
                    i3 = 1 << ((i2 - i9) - 1);
                } else {
                    i3 = 0;
                }
                i8 |= i3;
            }
            iArr[i7] = i8;
        }
        us4Var.T(iArr, i5 - i4);
        im0 im0Var2 = new im0();
        im0Var2.b(0, i % i2);
        for (int i10 = 0; i10 < i5; i10++) {
            im0Var2.b(iArr[i10], i2);
        }
        return im0Var2;
    }

    public static im0 c(im0 im0Var, int i) {
        im0 im0Var2 = new im0();
        int i2 = im0Var.b;
        int i3 = (1 << i) - 2;
        int i4 = 0;
        while (i4 < i2) {
            int i5 = 0;
            for (int i6 = 0; i6 < i; i6++) {
                int i7 = i4 + i6;
                if (i7 >= i2 || im0Var.d(i7)) {
                    i5 |= 1 << ((i - 1) - i6);
                }
            }
            int i8 = i5 & i3;
            if (i8 == i3) {
                im0Var2.b(i8, i);
            } else if (i8 == 0) {
                im0Var2.b(i5 | 1, i);
            } else {
                im0Var2.b(i5, i);
                i4 += i;
            }
            i4--;
            i4 += i;
        }
        return im0Var2;
    }
}
