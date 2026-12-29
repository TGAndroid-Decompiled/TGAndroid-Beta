package defpackage;
public final class xd5 {
    public int A;
    public float B;
    public float C;
    public float D;
    public float E;
    public float F;
    public float G;
    public float H;
    public float I;
    public final int a;
    public final int b;
    public final int[] c;
    public final int[] d;
    public final int[] e;
    public final int[] f;
    public final int[] g;
    public final int[] h;
    public final int[] i;
    public boolean j;
    public boolean k;
    public int l;
    public int m;
    public int n;
    public boolean o;
    public float p;
    public float q;
    public float r;
    public float s;
    public int t;
    public float u;
    public int v = -1;
    public int w = -1;
    public float x;
    public float y;
    public int z;

    public xd5(int[] iArr) {
        if (iArr.length >= 2) {
            for (int i = 1; i < iArr.length; i++) {
                int i2 = iArr[i];
                int i3 = iArr[i - 1];
                if (i2 <= i3 || i3 < 1) {
                    ej6.j("counts ascend from 1");
                    throw null;
                }
            }
            this.c = (int[]) iArr.clone();
            this.a = iArr[0];
            int i4 = iArr[iArr.length - 1];
            this.b = i4;
            int i5 = i4 + 1;
            this.d = new int[i5];
            this.e = new int[i5];
            this.f = new int[i5];
            this.g = new int[i5];
            this.h = new int[i5];
            this.i = new int[i5];
            return;
        }
        ej6.j("two counts at least");
        throw null;
    }

    public static float i(float f, float f2, float f3) {
        return sh4.z(f2, f, f3, f);
    }

    public final float a(int i) {
        float f = this.I;
        if (i == 0) {
            return (this.z * this.F) + f;
        }
        return f;
    }

    public final float b(float f, int i) {
        int i2;
        float f2 = this.q;
        if (i < 1) {
            i2 = 0;
        } else {
            boolean z = this.k;
            i2 = ((((q(i) ? 1 : 0) + (((z ? 1 : 0) + this.l) + (this.j ? 1 : 0))) + i) - 1) / i;
        }
        float n = f2 - (((n(i) * i2) + this.i[i]) + this.n);
        if (f < n) {
            f = n;
        }
        float f3 = this.p;
        if (f > f3) {
            return f3;
        }
        return f;
    }

    public final int c(int i) {
        if (i == 0) {
            return this.v;
        }
        return this.w;
    }

    public final int d(int r7, int r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xd5.d(int, int):int");
    }

    public final void e(int i, float[] fArr) {
        int i2;
        float f = this.H;
        int i3 = 0;
        if (i == 0) {
            i2 = this.A;
        } else {
            i2 = 0;
        }
        float f2 = (i2 * this.E) + f;
        fArr[0] = f2;
        float f3 = this.I;
        if (i == 0) {
            i3 = this.z;
        }
        fArr[1] = (i3 * this.F) + f3;
        fArr[2] = ((c(i) * this.E) + f2) - this.D;
    }

    public final float f() {
        int i = this.v;
        int[] iArr = this.g;
        return i(iArr[i], iArr[this.w], this.G);
    }

    public final int g(int i) {
        int i2 = 0;
        while (true) {
            int[] iArr = this.c;
            if (i2 < iArr.length) {
                if (iArr[i2] == i) {
                    return i2;
                }
                i2++;
            } else {
                return -1;
            }
        }
    }

    public final boolean h(float r13, int[] r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xd5.h(float, int[]):boolean");
    }

    public final int j(float f) {
        int[] iArr = this.c;
        int i = this.a;
        float f2 = Float.MAX_VALUE;
        for (int i2 : iArr) {
            float abs = Math.abs((float) Math.log(f / this.d[i2]));
            if (abs < f2) {
                i = i2;
                f2 = abs;
            }
        }
        return i;
    }

    public final int k(int i, int i2) {
        boolean z = this.k;
        int max = Math.max(0, Math.min(((q(i) ? 1 : 0) + (((z ? 1 : 0) + this.l) + (this.j ? 1 : 0))) - 1, i2));
        if (q(i)) {
            if (max == i) {
                return 0;
            }
            if (max > i) {
                return max - 1;
            }
            return max;
        }
        return max;
    }

    public final boolean l(int i, int i2, float[] fArr) {
        int i3;
        int i4;
        int i5 = 0;
        if (i2 == -2) {
            if (this.m <= 0) {
                return false;
            }
            fArr[0] = f();
            float f = this.I;
            if (i == 0) {
                i5 = this.z;
            }
            fArr[1] = ((i5 * this.F) + f) - this.m;
            return true;
        }
        int c = c(i);
        int m = m(c, i2);
        if (m < 0) {
            return false;
        }
        int i6 = m / c;
        int i7 = m % c;
        if (i == 0) {
            i3 = this.z;
            i4 = this.A;
        } else {
            i3 = 0;
            i4 = 0;
        }
        fArr[0] = ((i7 + i4) * this.E) + this.H;
        fArr[1] = ((i6 + i3) * this.F) + this.I;
        return true;
    }

    public final int m(int r3, int r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xd5.m(int, int):int");
    }

    public final float n(int i) {
        return this.e[i] + this.f[i];
    }

    public final void o(float f) {
        int[] iArr;
        int[] iArr2;
        float f2;
        float f3;
        float f4;
        int g;
        int i;
        int i2;
        int round;
        int i3;
        int i4;
        int i5;
        float f5;
        float f6;
        int i6;
        int[] iArr3 = this.d;
        int i7 = this.b;
        int i8 = this.a;
        float max = Math.max(iArr3[i7], Math.min(iArr3[i8], f));
        this.B = max;
        while (true) {
            int i9 = this.v;
            int[] iArr4 = this.f;
            iArr = this.g;
            if (i9 < 0) {
                int i10 = this.t;
                int i11 = (max > iArr3[i10] ? 1 : (max == iArr3[i10] ? 0 : -1));
                int[] iArr5 = this.c;
                if ((i11 > 0 || i10 == i7) && (g = g(i10)) > 0) {
                    i10 = iArr5[g - 1];
                }
                this.v = i10;
                int g2 = g(i10);
                if (g2 >= 0 && (i6 = g2 + 1) < iArr5.length) {
                    i = iArr5[i6];
                } else {
                    i = i10;
                }
                this.w = i;
                if (this.t == i10) {
                    i2 = i;
                } else {
                    i2 = i10;
                }
                if (this.j) {
                    round = 0;
                } else {
                    round = Math.round(zt6.z(this.r - iArr[i10], Math.max(1, this.h[i10]), 1.0f, 0.0f) * (i - i10));
                }
                this.A = round;
                if (this.o) {
                    this.z = 0;
                    f5 = this.u;
                    iArr2 = iArr4;
                } else {
                    float max2 = Math.max(0.0f, (this.s - this.u) / n(this.t));
                    int floor = (int) Math.floor(max2);
                    iArr2 = iArr4;
                    int max3 = Math.max(0, Math.min(this.t - 1, (int) Math.floor((this.r - iArr[i3]) / (iArr3[i3] + iArr4[i3]))));
                    int i12 = this.t;
                    int k = k(i12, (floor * i12) + max3);
                    if (q(i2) && k >= i2) {
                        k++;
                    }
                    int i13 = k / i2;
                    if (this.t == i10) {
                        i5 = i13;
                        i4 = floor;
                    } else {
                        i4 = i13;
                        i5 = floor;
                    }
                    this.z = i5 - i4;
                    float n = this.s - (n(i2) * ((max2 - floor) + i13));
                    float b = b(n, i2);
                    if (b != n) {
                        int i14 = this.t;
                        float f7 = this.u;
                        if (i14 == i10) {
                            f6 = f7;
                            f7 = b;
                        } else {
                            f6 = b;
                        }
                        this.z = Math.round(((f6 - f7) * 2.0f) / (n(i) + n(i10)));
                    }
                    f5 = b;
                }
                if (this.t == i10) {
                    this.x = this.u;
                    this.y = f5;
                } else {
                    this.x = f5;
                    this.y = this.u;
                }
            } else {
                iArr2 = iArr4;
            }
            int i15 = this.v;
            f2 = iArr3[i15];
            if (max > f2 && i15 > i8) {
                this.t = i15;
                this.u = this.x;
                this.v = -1;
            } else {
                int i16 = this.w;
                f3 = iArr3[i16];
                if (max >= f3 || i16 >= i7) {
                    break;
                }
                this.t = i16;
                this.u = this.y;
                this.v = -1;
            }
        }
        if (f2 > f3) {
            f4 = Math.max(0.0f, Math.min(1.0f, (f2 - max) / (f2 - f3)));
        } else {
            f4 = 0.0f;
        }
        this.G = f4;
        this.D = i(iArr2[this.v], iArr2[this.w], f4);
        int i17 = this.v;
        int[] iArr6 = this.e;
        float i18 = i(iArr6[i17], iArr6[this.w], this.G);
        this.C = i18;
        float f8 = this.D;
        this.E = max + f8;
        this.F = i18 + f8;
        int i19 = this.v;
        this.H = i(iArr[i19] - ((iArr3[i19] + iArr2[i19]) * this.A), iArr[this.w], this.G);
        this.I = i(this.x - (n(this.v) * this.z), this.y, this.G);
    }

    public final void p(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        this.d[i] = i2;
        this.e[i] = i3;
        this.f[i] = i4;
        this.g[i] = i5;
        this.h[i] = i6;
        this.i[i] = i7;
    }

    public final boolean q(int i) {
        if (this.j) {
            boolean z = this.k;
            if ((z ? 1 : 0) + this.l + 1 > i) {
                return true;
            }
            return false;
        }
        return false;
    }
}
