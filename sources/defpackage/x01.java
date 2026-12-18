package defpackage;

import android.util.Pair;
import java.nio.charset.StandardCharsets;
public abstract class x01 {
    public static final byte[] a;

    static {
        String str = ovc.a;
        a = "OpusHead".getBytes(StandardCharsets.UTF_8);
    }

    public static void a(jd8 jd8Var) {
        int i = jd8Var.b;
        jd8Var.O(4);
        if (jd8Var.m() != 1751411826) {
            i += 4;
        }
        jd8Var.N(i);
    }

    public static void b(defpackage.jd8 r48, int r49, int r50, int r51, int r52, java.lang.String r53, boolean r54, defpackage.vw3 r55, defpackage.s01 r56, int r57) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x01.b(jd8, int, int, int, int, java.lang.String, boolean, vw3, s01, int):void");
    }

    public static q01 c(int i, jd8 jd8Var) {
        long j;
        jd8Var.N(i + 12);
        jd8Var.O(1);
        d(jd8Var);
        jd8Var.O(2);
        int A = jd8Var.A();
        if ((A & 128) != 0) {
            jd8Var.O(2);
        }
        if ((A & 64) != 0) {
            jd8Var.O(jd8Var.A());
        }
        if ((A & 32) != 0) {
            jd8Var.O(2);
        }
        jd8Var.O(1);
        d(jd8Var);
        String e = ns7.e(jd8Var.A());
        if (!"audio/mpeg".equals(e) && !"audio/vnd.dts".equals(e) && !"audio/vnd.dts.hd".equals(e)) {
            jd8Var.O(4);
            long C = jd8Var.C();
            long C2 = jd8Var.C();
            jd8Var.O(1);
            int d = d(jd8Var);
            long j2 = C2;
            byte[] bArr = new byte[d];
            jd8Var.k(0, d, bArr);
            if (j2 <= 0) {
                j2 = -1;
            }
            if (C > 0) {
                j = C;
            } else {
                j = -1;
            }
            return new q01(e, bArr, j2, j);
        }
        return new q01(e, null, -1L, -1L);
    }

    public static int d(jd8 jd8Var) {
        int A = jd8Var.A();
        int i = A & 127;
        while ((A & 128) == 128) {
            A = jd8Var.A();
            i = (i << 7) | (A & 127);
        }
        return i;
    }

    public static int e(int i) {
        return (i >> 24) & 255;
    }

    public static defpackage.es7 f(defpackage.bu7 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x01.f(bu7):es7");
    }

    public static ju7 g(jd8 jd8Var) {
        long u;
        long u2;
        jd8Var.N(8);
        if (e(jd8Var.m()) == 0) {
            u = jd8Var.C();
            u2 = jd8Var.C();
        } else {
            u = jd8Var.u();
            u2 = jd8Var.u();
        }
        return new ju7(u, u2, jd8Var.C());
    }

    public static Pair h(jd8 jd8Var, int i, int i2) {
        boolean z;
        boolean z2;
        boolean z3;
        Integer num;
        lkc lkcVar;
        Pair create;
        int i3;
        int i4;
        Integer num2;
        boolean z4;
        int i5 = jd8Var.b;
        while (i5 - i < i2) {
            jd8Var.N(i5);
            int m = jd8Var.m();
            boolean z5 = false;
            if (m > 0) {
                z = true;
            } else {
                z = false;
            }
            h7f.a("childAtomSize must be positive", z);
            if (jd8Var.m() == 1936289382) {
                int i6 = i5 + 8;
                int i7 = 0;
                int i8 = -1;
                Integer num3 = null;
                String str = null;
                while (i6 - i5 < m) {
                    jd8Var.N(i6);
                    int m2 = jd8Var.m();
                    int m3 = jd8Var.m();
                    if (m3 == 1718775137) {
                        num3 = Integer.valueOf(jd8Var.m());
                    } else if (m3 == 1935894637) {
                        jd8Var.O(4);
                        str = jd8Var.y(4, StandardCharsets.UTF_8);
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
                    h7f.a("frma atom is mandatory", z2);
                    if (i8 != -1) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    h7f.a("schi atom is mandatory", z3);
                    int i9 = i8 + 8;
                    while (true) {
                        if (i9 - i8 < i7) {
                            jd8Var.N(i9);
                            int m4 = jd8Var.m();
                            if (jd8Var.m() == 1952804451) {
                                int e = e(jd8Var.m());
                                jd8Var.O(1);
                                if (e == 0) {
                                    jd8Var.O(1);
                                    i4 = 0;
                                    i3 = 0;
                                } else {
                                    int A = jd8Var.A();
                                    i3 = A & 15;
                                    i4 = (A & 240) >> 4;
                                }
                                if (jd8Var.A() == 1) {
                                    num2 = num3;
                                    z4 = true;
                                } else {
                                    num2 = num3;
                                    z4 = false;
                                }
                                int A2 = jd8Var.A();
                                byte[] bArr2 = new byte[16];
                                jd8Var.k(0, 16, bArr2);
                                if (z4 && A2 == 0) {
                                    int A3 = jd8Var.A();
                                    byte[] bArr3 = new byte[A3];
                                    jd8Var.k(0, A3, bArr3);
                                    bArr = bArr3;
                                }
                                num = num2;
                                lkcVar = new lkc(z4, str, A2, bArr2, i4, i3, bArr);
                            } else {
                                i9 += m4;
                            }
                        } else {
                            num = num3;
                            lkcVar = null;
                            break;
                        }
                    }
                    if (lkcVar != null) {
                        z5 = true;
                    }
                    h7f.a("tenc atom is mandatory", z5);
                    String str2 = ovc.a;
                    create = Pair.create(num, lkcVar);
                }
                if (create != null) {
                    return create;
                }
            }
            i5 += m;
        }
        return null;
    }

    public static defpackage.s01 i(defpackage.jd8 r66, defpackage.v01 r67, java.lang.String r68, defpackage.vw3 r69, boolean r70) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x01.i(jd8, v01, java.lang.String, vw3, boolean):s01");
    }

    public static java.util.ArrayList j(defpackage.bu7 r58, defpackage.x25 r59, long r60, defpackage.vw3 r62, boolean r63, boolean r64, defpackage.h05 r65, boolean r66) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x01.j(bu7, x25, long, vw3, boolean, boolean, h05, boolean):java.util.ArrayList");
    }

    public static defpackage.es7 k(defpackage.cu7 r24, boolean r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x01.k(cu7, boolean):es7");
    }
}
