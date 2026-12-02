package defpackage;

import android.util.Pair;
import java.nio.charset.StandardCharsets;
public abstract class xz0 {
    public static final byte[] a;

    static {
        String str = hic.a;
        a = "OpusHead".getBytes(StandardCharsets.UTF_8);
    }

    public static void a(d38 d38Var) {
        int i = d38Var.b;
        d38Var.O(4);
        if (d38Var.m() != 1751411826) {
            i += 4;
        }
        d38Var.N(i);
    }

    public static void b(defpackage.d38 r48, int r49, int r50, int r51, int r52, java.lang.String r53, boolean r54, defpackage.it3 r55, defpackage.tz0 r56, int r57) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xz0.b(d38, int, int, int, int, java.lang.String, boolean, it3, tz0, int):void");
    }

    public static rz0 c(int i, d38 d38Var) {
        long j;
        d38Var.N(i + 12);
        d38Var.O(1);
        d(d38Var);
        d38Var.O(2);
        int A = d38Var.A();
        if ((A & 128) != 0) {
            d38Var.O(2);
        }
        if ((A & 64) != 0) {
            d38Var.O(d38Var.A());
        }
        if ((A & 32) != 0) {
            d38Var.O(2);
        }
        d38Var.O(1);
        d(d38Var);
        String e = jk7.e(d38Var.A());
        if (!"audio/mpeg".equals(e) && !"audio/vnd.dts".equals(e) && !"audio/vnd.dts.hd".equals(e)) {
            d38Var.O(4);
            long C = d38Var.C();
            long C2 = d38Var.C();
            d38Var.O(1);
            int d = d(d38Var);
            long j2 = C2;
            byte[] bArr = new byte[d];
            d38Var.k(0, d, bArr);
            if (j2 <= 0) {
                j2 = -1;
            }
            if (C > 0) {
                j = C;
            } else {
                j = -1;
            }
            return new rz0(e, bArr, j2, j);
        }
        return new rz0(e, null, -1L, -1L);
    }

    public static int d(d38 d38Var) {
        int A = d38Var.A();
        int i = A & 127;
        while ((A & 128) == 128) {
            A = d38Var.A();
            i = (i << 7) | (A & 127);
        }
        return i;
    }

    public static int e(int i) {
        return (i >> 24) & 255;
    }

    public static defpackage.ak7 f(defpackage.xl7 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xz0.f(xl7):ak7");
    }

    public static dm7 g(d38 d38Var) {
        long u;
        long u2;
        d38Var.N(8);
        if (e(d38Var.m()) == 0) {
            u = d38Var.C();
            u2 = d38Var.C();
        } else {
            u = d38Var.u();
            u2 = d38Var.u();
        }
        return new dm7(u, u2, d38Var.C());
    }

    public static Pair h(d38 d38Var, int i, int i2) {
        boolean z;
        boolean z2;
        boolean z3;
        Integer num;
        p7c p7cVar;
        Pair create;
        int i3;
        int i4;
        Integer num2;
        boolean z4;
        int i5 = d38Var.b;
        while (i5 - i < i2) {
            d38Var.N(i5);
            int m = d38Var.m();
            boolean z5 = false;
            if (m > 0) {
                z = true;
            } else {
                z = false;
            }
            qre.a("childAtomSize must be positive", z);
            if (d38Var.m() == 1936289382) {
                int i6 = i5 + 8;
                int i7 = 0;
                int i8 = -1;
                Integer num3 = null;
                String str = null;
                while (i6 - i5 < m) {
                    d38Var.N(i6);
                    int m2 = d38Var.m();
                    int m3 = d38Var.m();
                    if (m3 == 1718775137) {
                        num3 = Integer.valueOf(d38Var.m());
                    } else if (m3 == 1935894637) {
                        d38Var.O(4);
                        str = d38Var.y(4, StandardCharsets.UTF_8);
                    } else if (m3 == 1935894633) {
                        i8 = i6;
                        i7 = m2;
                    }
                    i6 += m2;
                }
                byte[] bArr = null;
                if (!"cenc".equals(str) && !"cbc1".equals(str) && !"cens".equals(str) && !"cbcs".equals(str)) {
                    create = null;
                } else {
                    if (num3 != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    qre.a("frma atom is mandatory", z2);
                    if (i8 != -1) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    qre.a("schi atom is mandatory", z3);
                    int i9 = i8 + 8;
                    while (true) {
                        if (i9 - i8 < i7) {
                            d38Var.N(i9);
                            int m4 = d38Var.m();
                            if (d38Var.m() == 1952804451) {
                                int e = e(d38Var.m());
                                d38Var.O(1);
                                if (e == 0) {
                                    d38Var.O(1);
                                    i4 = 0;
                                    i3 = 0;
                                } else {
                                    int A = d38Var.A();
                                    i3 = A & 15;
                                    i4 = (A & 240) >> 4;
                                }
                                if (d38Var.A() == 1) {
                                    num2 = num3;
                                    z4 = true;
                                } else {
                                    num2 = num3;
                                    z4 = false;
                                }
                                int A2 = d38Var.A();
                                byte[] bArr2 = new byte[16];
                                d38Var.k(0, 16, bArr2);
                                if (z4 && A2 == 0) {
                                    int A3 = d38Var.A();
                                    byte[] bArr3 = new byte[A3];
                                    d38Var.k(0, A3, bArr3);
                                    bArr = bArr3;
                                }
                                num = num2;
                                p7cVar = new p7c(z4, str, A2, bArr2, i4, i3, bArr);
                            } else {
                                i9 += m4;
                            }
                        } else {
                            num = num3;
                            p7cVar = null;
                            break;
                        }
                    }
                    if (p7cVar != null) {
                        z5 = true;
                    }
                    qre.a("tenc atom is mandatory", z5);
                    String str2 = hic.a;
                    create = Pair.create(num, p7cVar);
                }
                if (create != null) {
                    return create;
                }
            }
            i5 += m;
        }
        return null;
    }

    public static defpackage.tz0 i(defpackage.d38 r62, defpackage.vz0 r63, java.lang.String r64, defpackage.it3 r65, boolean r66) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xz0.i(d38, vz0, java.lang.String, it3, boolean):tz0");
    }

    public static java.util.ArrayList j(defpackage.xl7 r58, defpackage.mx4 r59, long r60, defpackage.it3 r62, boolean r63, boolean r64, defpackage.wu4 r65, boolean r66) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xz0.j(xl7, mx4, long, it3, boolean, boolean, wu4, boolean):java.util.ArrayList");
    }

    public static defpackage.ak7 k(defpackage.yl7 r24, boolean r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xz0.k(yl7, boolean):ak7");
    }
}
