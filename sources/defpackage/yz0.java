package defpackage;

import android.util.Pair;
import java.nio.charset.StandardCharsets;
public abstract class yz0 {
    public static final byte[] a;

    static {
        String str = wjc.a;
        a = "OpusHead".getBytes(StandardCharsets.UTF_8);
    }

    public static void a(l48 l48Var) {
        int i = l48Var.b;
        l48Var.O(4);
        if (l48Var.m() != 1751411826) {
            i += 4;
        }
        l48Var.N(i);
    }

    public static void b(defpackage.l48 r48, int r49, int r50, int r51, int r52, java.lang.String r53, boolean r54, defpackage.kt3 r55, defpackage.uz0 r56, int r57) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yz0.b(l48, int, int, int, int, java.lang.String, boolean, kt3, uz0, int):void");
    }

    public static sz0 c(int i, l48 l48Var) {
        long j;
        l48Var.N(i + 12);
        l48Var.O(1);
        d(l48Var);
        l48Var.O(2);
        int A = l48Var.A();
        if ((A & 128) != 0) {
            l48Var.O(2);
        }
        if ((A & 64) != 0) {
            l48Var.O(l48Var.A());
        }
        if ((A & 32) != 0) {
            l48Var.O(2);
        }
        l48Var.O(1);
        d(l48Var);
        String e = uk7.e(l48Var.A());
        if (!"audio/mpeg".equals(e) && !"audio/vnd.dts".equals(e) && !"audio/vnd.dts.hd".equals(e)) {
            l48Var.O(4);
            long C = l48Var.C();
            long C2 = l48Var.C();
            l48Var.O(1);
            int d = d(l48Var);
            long j2 = C2;
            byte[] bArr = new byte[d];
            l48Var.k(0, d, bArr);
            if (j2 <= 0) {
                j2 = -1;
            }
            if (C > 0) {
                j = C;
            } else {
                j = -1;
            }
            return new sz0(e, bArr, j2, j);
        }
        return new sz0(e, null, -1L, -1L);
    }

    public static int d(l48 l48Var) {
        int A = l48Var.A();
        int i = A & 127;
        while ((A & 128) == 128) {
            A = l48Var.A();
            i = (i << 7) | (A & 127);
        }
        return i;
    }

    public static int e(int i) {
        return (i >> 24) & 255;
    }

    public static defpackage.lk7 f(defpackage.im7 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yz0.f(im7):lk7");
    }

    public static om7 g(l48 l48Var) {
        long u;
        long u2;
        l48Var.N(8);
        if (e(l48Var.m()) == 0) {
            u = l48Var.C();
            u2 = l48Var.C();
        } else {
            u = l48Var.u();
            u2 = l48Var.u();
        }
        return new om7(u, u2, l48Var.C());
    }

    public static Pair h(l48 l48Var, int i, int i2) {
        boolean z;
        boolean z2;
        boolean z3;
        Integer num;
        d9c d9cVar;
        Pair create;
        int i3;
        int i4;
        Integer num2;
        boolean z4;
        int i5 = l48Var.b;
        while (i5 - i < i2) {
            l48Var.N(i5);
            int m = l48Var.m();
            boolean z5 = false;
            if (m > 0) {
                z = true;
            } else {
                z = false;
            }
            fte.a("childAtomSize must be positive", z);
            if (l48Var.m() == 1936289382) {
                int i6 = i5 + 8;
                int i7 = 0;
                int i8 = -1;
                Integer num3 = null;
                String str = null;
                while (i6 - i5 < m) {
                    l48Var.N(i6);
                    int m2 = l48Var.m();
                    int m3 = l48Var.m();
                    if (m3 == 1718775137) {
                        num3 = Integer.valueOf(l48Var.m());
                    } else if (m3 == 1935894637) {
                        l48Var.O(4);
                        str = l48Var.y(4, StandardCharsets.UTF_8);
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
                    fte.a("frma atom is mandatory", z2);
                    if (i8 != -1) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    fte.a("schi atom is mandatory", z3);
                    int i9 = i8 + 8;
                    while (true) {
                        if (i9 - i8 < i7) {
                            l48Var.N(i9);
                            int m4 = l48Var.m();
                            if (l48Var.m() == 1952804451) {
                                int e = e(l48Var.m());
                                l48Var.O(1);
                                if (e == 0) {
                                    l48Var.O(1);
                                    i4 = 0;
                                    i3 = 0;
                                } else {
                                    int A = l48Var.A();
                                    i3 = A & 15;
                                    i4 = (A & 240) >> 4;
                                }
                                if (l48Var.A() == 1) {
                                    num2 = num3;
                                    z4 = true;
                                } else {
                                    num2 = num3;
                                    z4 = false;
                                }
                                int A2 = l48Var.A();
                                byte[] bArr2 = new byte[16];
                                l48Var.k(0, 16, bArr2);
                                if (z4 && A2 == 0) {
                                    int A3 = l48Var.A();
                                    byte[] bArr3 = new byte[A3];
                                    l48Var.k(0, A3, bArr3);
                                    bArr = bArr3;
                                }
                                num = num2;
                                d9cVar = new d9c(z4, str, A2, bArr2, i4, i3, bArr);
                            } else {
                                i9 += m4;
                            }
                        } else {
                            num = num3;
                            d9cVar = null;
                            break;
                        }
                    }
                    if (d9cVar != null) {
                        z5 = true;
                    }
                    fte.a("tenc atom is mandatory", z5);
                    String str2 = wjc.a;
                    create = Pair.create(num, d9cVar);
                }
                if (create != null) {
                    return create;
                }
            }
            i5 += m;
        }
        return null;
    }

    public static defpackage.uz0 i(defpackage.l48 r62, defpackage.wz0 r63, java.lang.String r64, defpackage.kt3 r65, boolean r66) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yz0.i(l48, wz0, java.lang.String, kt3, boolean):uz0");
    }

    public static java.util.ArrayList j(defpackage.im7 r58, defpackage.vx4 r59, long r60, defpackage.kt3 r62, boolean r63, boolean r64, defpackage.fv4 r65, boolean r66) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yz0.j(im7, vx4, long, kt3, boolean, boolean, fv4, boolean):java.util.ArrayList");
    }

    public static defpackage.lk7 k(defpackage.jm7 r24, boolean r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yz0.k(jm7, boolean):lk7");
    }
}
