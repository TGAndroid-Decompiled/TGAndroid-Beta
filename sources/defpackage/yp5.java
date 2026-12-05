package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
public final class yp5 extends l7f {
    public static final ea5 b = new ea5((byte) 2);
    public static final ea5 c = new ea5((byte) 3);
    public final wp5 a;

    public yp5(wp5 wp5Var) {
        this.a = wp5Var;
    }

    public static wo d(l48 l48Var, int i, int i2) {
        int v;
        String str;
        byte[] copyOfRange;
        int A = l48Var.A();
        Charset s = s(A);
        int i3 = i - 1;
        byte[] bArr = new byte[i3];
        l48Var.k(0, i3, bArr);
        if (i2 == 2) {
            str = "image/" + wzd.c(new String(bArr, 0, 3, StandardCharsets.ISO_8859_1));
            if ("image/jpg".equals(str)) {
                str = "image/jpeg";
            }
            v = 2;
        } else {
            v = v(0, bArr);
            String c2 = wzd.c(new String(bArr, 0, v, StandardCharsets.ISO_8859_1));
            if (c2.indexOf(47) == -1) {
                str = "image/".concat(c2);
            } else {
                str = c2;
            }
        }
        int i4 = bArr[v + 1] & 255;
        int i5 = v + 2;
        int u = u(i5, A, bArr);
        String str2 = new String(bArr, i5, u - i5, s);
        int r = r(A) + u;
        if (i3 <= r) {
            copyOfRange = wjc.b;
        } else {
            copyOfRange = Arrays.copyOfRange(bArr, r, i3);
        }
        return new wo(i4, str, str2, copyOfRange);
    }

    public static tk1 e(l48 l48Var, int i, int i2, boolean z, int i3, wp5 wp5Var) {
        long j;
        int i4 = l48Var.b;
        int v = v(i4, l48Var.a);
        String str = new String(l48Var.a, i4, v - i4, StandardCharsets.ISO_8859_1);
        l48Var.N(v + 1);
        int m = l48Var.m();
        int m2 = l48Var.m();
        if (m > m2) {
            return null;
        }
        long C = l48Var.C();
        if (C == 4294967295L) {
            C = -1;
        }
        long C2 = l48Var.C();
        if (C2 == 4294967295L) {
            j = -1;
        } else {
            j = C2;
        }
        ArrayList arrayList = new ArrayList();
        int i5 = i4 + i;
        while (l48Var.b < i5) {
            zp5 h = h(i2, l48Var, z, i3, wp5Var);
            if (h != null) {
                arrayList.add(h);
            }
        }
        return new tk1(str, m, m2, C, j, (zp5[]) arrayList.toArray(new zp5[0]));
    }

    public static vk1 f(l48 l48Var, int i, int i2, boolean z, int i3, wp5 wp5Var) {
        boolean z2;
        boolean z3;
        int i4 = l48Var.b;
        int v = v(i4, l48Var.a);
        String str = new String(l48Var.a, i4, v - i4, StandardCharsets.ISO_8859_1);
        l48Var.N(v + 1);
        int A = l48Var.A();
        if ((A & 2) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((A & 1) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        int A2 = l48Var.A();
        String[] strArr = new String[A2];
        for (int i5 = 0; i5 < A2; i5++) {
            int i6 = l48Var.b;
            int v2 = v(i6, l48Var.a);
            strArr[i5] = new String(l48Var.a, i6, v2 - i6, StandardCharsets.ISO_8859_1);
            l48Var.N(v2 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i7 = i4 + i;
        while (l48Var.b < i7) {
            zp5 h = h(i2, l48Var, z, i3, wp5Var);
            if (h != null) {
                arrayList.add(h);
            }
        }
        return new vk1(str, z2, z3, strArr, (zp5[]) arrayList.toArray(new zp5[0]));
    }

    public static uo2 g(int i, l48 l48Var) {
        if (i < 4) {
            return null;
        }
        int A = l48Var.A();
        Charset s = s(A);
        byte[] bArr = new byte[3];
        l48Var.k(0, 3, bArr);
        String str = new String(bArr, 0, 3);
        int i2 = i - 4;
        byte[] bArr2 = new byte[i2];
        l48Var.k(0, i2, bArr2);
        int u = u(0, A, bArr2);
        String str2 = new String(bArr2, 0, u, s);
        int r = r(A) + u;
        return new uo2(str, str2, l(bArr2, r, u(r, A, bArr2), s));
    }

    public static defpackage.zp5 h(int r19, defpackage.l48 r20, boolean r21, int r22, defpackage.wp5 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yp5.h(int, l48, boolean, int, wp5):zp5");
    }

    public static gy4 i(int i, l48 l48Var) {
        byte[] copyOfRange;
        int A = l48Var.A();
        Charset s = s(A);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        l48Var.k(0, i2, bArr);
        int v = v(0, bArr);
        String n = uk7.n(new String(bArr, 0, v, StandardCharsets.ISO_8859_1));
        int i3 = v + 1;
        int u = u(i3, A, bArr);
        String l = l(bArr, i3, u, s);
        int r = r(A) + u;
        int u2 = u(r, A, bArr);
        String l2 = l(bArr, r, u2, s);
        int r2 = r(A) + u2;
        if (i2 <= r2) {
            copyOfRange = wjc.b;
        } else {
            copyOfRange = Arrays.copyOfRange(bArr, r2, i2);
        }
        return new gy4(n, copyOfRange, l, l2);
    }

    public static dl7 j(int i, l48 l48Var) {
        int H = l48Var.H();
        int D = l48Var.D();
        int D2 = l48Var.D();
        int A = l48Var.A();
        int A2 = l48Var.A();
        af1 af1Var = new af1();
        af1Var.k(l48Var);
        int i2 = ((i - 10) << 3) / (A + A2);
        int[] iArr = new int[i2];
        int[] iArr2 = new int[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            int f = af1Var.f(A);
            int f2 = af1Var.f(A2);
            iArr[i3] = f;
            iArr2[i3] = f2;
        }
        return new dl7(H, D, D2, iArr, iArr2);
    }

    public static pt8 k(int i, l48 l48Var) {
        byte[] copyOfRange;
        byte[] bArr = new byte[i];
        l48Var.k(0, i, bArr);
        int v = v(0, bArr);
        String str = new String(bArr, 0, v, StandardCharsets.ISO_8859_1);
        int i2 = v + 1;
        if (i <= i2) {
            copyOfRange = wjc.b;
        } else {
            copyOfRange = Arrays.copyOfRange(bArr, i2, i);
        }
        return new pt8(str, copyOfRange);
    }

    public static String l(byte[] bArr, int i, int i2, Charset charset) {
        if (i2 > i && i2 <= bArr.length) {
            return new String(bArr, i, i2 - i, charset);
        }
        return "";
    }

    public static usb m(int i, l48 l48Var, String str) {
        if (i < 1) {
            return null;
        }
        int A = l48Var.A();
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        l48Var.k(0, i2, bArr);
        return new usb(str, null, n(A, 0, bArr));
    }

    public static yf9 n(int i, int i2, byte[] bArr) {
        if (i2 >= bArr.length) {
            return rs5.u("");
        }
        os5 p = rs5.p();
        int u = u(i2, i, bArr);
        while (i2 < u) {
            p.c(new String(bArr, i2, u - i2, s(i)));
            i2 = r(i) + u;
            u = u(i2, i, bArr);
        }
        yf9 f = p.f();
        if (f.isEmpty()) {
            return rs5.u("");
        }
        return f;
    }

    public static usb o(int i, l48 l48Var) {
        if (i < 1) {
            return null;
        }
        int A = l48Var.A();
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        l48Var.k(0, i2, bArr);
        int u = u(0, A, bArr);
        return new usb("TXXX", new String(bArr, 0, u, s(A)), n(A, r(A) + u, bArr));
    }

    public static hic p(int i, l48 l48Var, String str) {
        byte[] bArr = new byte[i];
        l48Var.k(0, i, bArr);
        return new hic(str, null, new String(bArr, 0, v(0, bArr), StandardCharsets.ISO_8859_1));
    }

    public static hic q(int i, l48 l48Var) {
        if (i < 1) {
            return null;
        }
        int A = l48Var.A();
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        l48Var.k(0, i2, bArr);
        int u = u(0, A, bArr);
        String str = new String(bArr, 0, u, s(A));
        int r = r(A) + u;
        return new hic("WXXX", str, l(bArr, r, v(r, bArr), StandardCharsets.ISO_8859_1));
    }

    public static int r(int i) {
        if (i != 0 && i != 3) {
            return 2;
        }
        return 1;
    }

    public static Charset s(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return StandardCharsets.ISO_8859_1;
                }
                return StandardCharsets.UTF_8;
            }
            return StandardCharsets.UTF_16BE;
        }
        return StandardCharsets.UTF_16;
    }

    public static String t(int i, int i2, int i3, int i4, int i5) {
        if (i == 2) {
            return String.format(Locale.US, "%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4));
        }
        return String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5));
    }

    public static int u(int i, int i2, byte[] bArr) {
        int v = v(i, bArr);
        if (i2 != 0 && i2 != 3) {
            while (v < bArr.length - 1) {
                if ((v - i) % 2 == 0 && bArr[v + 1] == 0) {
                    return v;
                }
                v = v(v + 1, bArr);
            }
            return bArr.length;
        }
        return v;
    }

    public static int v(int i, byte[] bArr) {
        while (i < bArr.length) {
            if (bArr[i] == 0) {
                return i;
            }
            i++;
        }
        return bArr.length;
    }

    public static int w(int i, l48 l48Var) {
        byte[] bArr = l48Var.a;
        int i2 = l48Var.b;
        int i3 = i2;
        while (true) {
            int i4 = i3 + 1;
            if (i4 < i2 + i) {
                if ((bArr[i3] & 255) == 255 && bArr[i4] == 0) {
                    System.arraycopy(bArr, i3 + 2, bArr, i4, (i - (i3 - i2)) - 2);
                    i--;
                }
                i3 = i4;
            } else {
                return i;
            }
        }
    }

    public static boolean x(defpackage.l48 r18, int r19, int r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yp5.x(l48, int, int, boolean):boolean");
    }

    @Override
    public final lk7 b(nk7 nk7Var, ByteBuffer byteBuffer) {
        return c(byteBuffer.limit(), byteBuffer.array());
    }

    public final defpackage.lk7 c(int r13, byte[] r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yp5.c(int, byte[]):lk7");
    }
}
