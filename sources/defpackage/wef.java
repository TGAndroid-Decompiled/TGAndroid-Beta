package defpackage;

import java.io.IOException;
import java.util.Arrays;
public final class wef {
    public static final wef f = new wef(0, new int[0], new Object[0], false);
    public int a;
    public int[] b;
    public Object[] c;
    public int d = -1;
    public boolean e;

    public wef(int i, int[] iArr, Object[] objArr, boolean z) {
        this.a = i;
        this.b = iArr;
        this.c = objArr;
        this.e = z;
    }

    public static wef b() {
        return new wef(0, new int[8], new Object[8], true);
    }

    public final void a(int i, Object obj) {
        int i2;
        if (this.e) {
            int i3 = this.a;
            int[] iArr = this.b;
            if (i3 == iArr.length) {
                if (i3 < 4) {
                    i2 = 8;
                } else {
                    i2 = i3 >> 1;
                }
                int i4 = i3 + i2;
                this.b = Arrays.copyOf(iArr, i4);
                this.c = Arrays.copyOf(this.c, i4);
            }
            int[] iArr2 = this.b;
            int i5 = this.a;
            iArr2[i5] = i;
            this.c[i5] = obj;
            this.a = i5 + 1;
            return;
        }
        oad.b();
    }

    public final void c(mid midVar) {
        if (this.a != 0) {
            midVar.getClass();
            rye ryeVar = (rye) midVar.b;
            for (int i = 0; i < this.a; i++) {
                int i2 = this.b[i];
                Object obj = this.c[i];
                int i3 = i2 >>> 3;
                int i4 = i2 & 7;
                if (i4 != 0) {
                    if (i4 != 1) {
                        if (i4 != 2) {
                            if (i4 != 3) {
                                if (i4 == 5) {
                                    int intValue = ((Integer) obj).intValue();
                                    ryeVar.c(i3, 5);
                                    ryeVar.l(intValue);
                                } else {
                                    irb.c(new IOException("Protocol message tag had invalid wire type."));
                                    return;
                                }
                            } else {
                                ryeVar.c(i3, 3);
                                ((wef) obj).c(midVar);
                                ryeVar.c(i3, 4);
                            }
                        } else {
                            midVar.i(i3, (yxe) obj);
                        }
                    } else {
                        long longValue = ((Long) obj).longValue();
                        ryeVar.c(i3, 1);
                        ryeVar.j(longValue);
                    }
                } else {
                    long longValue2 = ((Long) obj).longValue();
                    ryeVar.c(i3, 0);
                    ryeVar.d(longValue2);
                }
            }
        }
    }

    public final int d() {
        int n;
        int i = this.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.a; i3++) {
            int i4 = this.b[i3];
            int i5 = i4 >>> 3;
            int i6 = i4 & 7;
            if (i6 != 0) {
                if (i6 != 1) {
                    if (i6 != 2) {
                        if (i6 != 3) {
                            if (i6 == 5) {
                                ((Integer) this.c[i3]).getClass();
                                n = rye.v(i5);
                            } else {
                                gja.l(new IOException("Protocol message tag had invalid wire type."));
                                return 0;
                            }
                        } else {
                            i2 = ((wef) this.c[i3]).d() + (rye.m(i5) << 1) + i2;
                        }
                    } else {
                        n = rye.i(i5, (yxe) this.c[i3]);
                    }
                } else {
                    ((Long) this.c[i3]).getClass();
                    n = rye.r(i5);
                }
            } else {
                n = rye.n(i5, ((Long) this.c[i3]).longValue());
            }
            i2 = n + i2;
        }
        this.d = i2;
        return i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof wef)) {
            return false;
        }
        wef wefVar = (wef) obj;
        int i = this.a;
        if (i == wefVar.a) {
            int[] iArr = this.b;
            int[] iArr2 = wefVar.b;
            int i2 = 0;
            while (true) {
                if (i2 < i) {
                    if (iArr[i2] != iArr2[i2]) {
                        break;
                    }
                    i2++;
                } else {
                    Object[] objArr = this.c;
                    Object[] objArr2 = wefVar.c;
                    int i3 = this.a;
                    for (int i4 = 0; i4 < i3; i4++) {
                        if (objArr[i4].equals(objArr2[i4])) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.a;
        int i2 = (i + 527) * 31;
        int[] iArr = this.b;
        int i3 = 17;
        int i4 = 17;
        for (int i5 = 0; i5 < i; i5++) {
            i4 = (i4 * 31) + iArr[i5];
        }
        int i6 = (i2 + i4) * 31;
        Object[] objArr = this.c;
        int i7 = this.a;
        for (int i8 = 0; i8 < i7; i8++) {
            i3 = (i3 * 31) + objArr[i8].hashCode();
        }
        return i6 + i3;
    }
}
