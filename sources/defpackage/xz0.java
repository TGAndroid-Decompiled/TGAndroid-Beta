package defpackage;

import android.util.Pair;
import java.nio.charset.StandardCharsets;
public abstract class xz0 {
    public static final byte[] a;

    static {
        String str = gic.a;
        a = "OpusHead".getBytes(StandardCharsets.UTF_8);
    }

    public static void a(c38 c38Var) {
        int i = c38Var.b;
        c38Var.O(4);
        if (c38Var.m() != 1751411826) {
            i += 4;
        }
        c38Var.N(i);
    }

    public static void b(defpackage.c38 r48, int r49, int r50, int r51, int r52, java.lang.String r53, boolean r54, defpackage.it3 r55, defpackage.tz0 r56, int r57) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xz0.b(c38, int, int, int, int, java.lang.String, boolean, it3, tz0, int):void");
    }

    public static rz0 c(int i, c38 c38Var) {
        long j;
        c38Var.N(i + 12);
        c38Var.O(1);
        d(c38Var);
        c38Var.O(2);
        int A = c38Var.A();
        if ((A & 128) != 0) {
            c38Var.O(2);
        }
        if ((A & 64) != 0) {
            c38Var.O(c38Var.A());
        }
        if ((A & 32) != 0) {
            c38Var.O(2);
        }
        c38Var.O(1);
        d(c38Var);
        String e = ik7.e(c38Var.A());
        if (!"audio/mpeg".equals(e) && !"audio/vnd.dts".equals(e) && !"audio/vnd.dts.hd".equals(e)) {
            c38Var.O(4);
            long C = c38Var.C();
            long C2 = c38Var.C();
            c38Var.O(1);
            int d = d(c38Var);
            long j2 = C2;
            byte[] bArr = new byte[d];
            c38Var.k(0, d, bArr);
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

    public static int d(c38 c38Var) {
        int A = c38Var.A();
        int i = A & 127;
        while ((A & 128) == 128) {
            A = c38Var.A();
            i = (i << 7) | (A & 127);
        }
        return i;
    }

    public static int e(int i) {
        return (i >> 24) & 255;
    }

    public static defpackage.zj7 f(defpackage.wl7 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xz0.f(wl7):zj7");
    }

    public static cm7 g(c38 c38Var) {
        long u;
        long u2;
        c38Var.N(8);
        if (e(c38Var.m()) == 0) {
            u = c38Var.C();
            u2 = c38Var.C();
        } else {
            u = c38Var.u();
            u2 = c38Var.u();
        }
        return new cm7(u, u2, c38Var.C());
    }

    public static Pair h(c38 c38Var, int i, int i2) {
        boolean z;
        boolean z2;
        boolean z3;
        Integer num;
        o7c o7cVar;
        Pair create;
        int i3;
        int i4;
        Integer num2;
        boolean z4;
        int i5 = c38Var.b;
        while (i5 - i < i2) {
            c38Var.N(i5);
            int m = c38Var.m();
            boolean z5 = false;
            if (m > 0) {
                z = true;
            } else {
                z = false;
            }
            pre.a("childAtomSize must be positive", z);
            if (c38Var.m() == 1936289382) {
                int i6 = i5 + 8;
                int i7 = 0;
                int i8 = -1;
                Integer num3 = null;
                String str = null;
                while (i6 - i5 < m) {
                    c38Var.N(i6);
                    int m2 = c38Var.m();
                    int m3 = c38Var.m();
                    if (m3 == 1718775137) {
                        num3 = Integer.valueOf(c38Var.m());
                    } else if (m3 == 1935894637) {
                        c38Var.O(4);
                        str = c38Var.y(4, StandardCharsets.UTF_8);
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
                    pre.a("frma atom is mandatory", z2);
                    if (i8 != -1) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    pre.a("schi atom is mandatory", z3);
                    int i9 = i8 + 8;
                    while (true) {
                        if (i9 - i8 < i7) {
                            c38Var.N(i9);
                            int m4 = c38Var.m();
                            if (c38Var.m() == 1952804451) {
                                int e = e(c38Var.m());
                                c38Var.O(1);
                                if (e == 0) {
                                    c38Var.O(1);
                                    i4 = 0;
                                    i3 = 0;
                                } else {
                                    int A = c38Var.A();
                                    i3 = A & 15;
                                    i4 = (A & 240) >> 4;
                                }
                                if (c38Var.A() == 1) {
                                    num2 = num3;
                                    z4 = true;
                                } else {
                                    num2 = num3;
                                    z4 = false;
                                }
                                int A2 = c38Var.A();
                                byte[] bArr2 = new byte[16];
                                c38Var.k(0, 16, bArr2);
                                if (z4 && A2 == 0) {
                                    int A3 = c38Var.A();
                                    byte[] bArr3 = new byte[A3];
                                    c38Var.k(0, A3, bArr3);
                                    bArr = bArr3;
                                }
                                num = num2;
                                o7cVar = new o7c(z4, str, A2, bArr2, i4, i3, bArr);
                            } else {
                                i9 += m4;
                            }
                        } else {
                            num = num3;
                            o7cVar = null;
                            break;
                        }
                    }
                    if (o7cVar != null) {
                        z5 = true;
                    }
                    pre.a("tenc atom is mandatory", z5);
                    String str2 = gic.a;
                    create = Pair.create(num, o7cVar);
                }
                if (create != null) {
                    return create;
                }
            }
            i5 += m;
        }
        return null;
    }

    public static defpackage.tz0 i(defpackage.c38 r62, defpackage.vz0 r63, java.lang.String r64, defpackage.it3 r65, boolean r66) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xz0.i(c38, vz0, java.lang.String, it3, boolean):tz0");
    }

    public static java.util.ArrayList j(defpackage.wl7 r58, defpackage.lx4 r59, long r60, defpackage.it3 r62, boolean r63, boolean r64, defpackage.vu4 r65, boolean r66) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xz0.j(wl7, lx4, long, it3, boolean, boolean, vu4, boolean):java.util.ArrayList");
    }

    public static defpackage.zj7 k(defpackage.xl7 r24, boolean r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xz0.k(xl7, boolean):zj7");
    }
}
