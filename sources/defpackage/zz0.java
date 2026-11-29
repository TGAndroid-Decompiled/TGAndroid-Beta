package defpackage;

import android.util.Pair;
import java.nio.charset.StandardCharsets;
public abstract class zz0 {
    public static final byte[] a;

    static {
        String str = ifc.a;
        a = "OpusHead".getBytes(StandardCharsets.UTF_8);
    }

    public static void a(n08 n08Var) {
        int i = n08Var.b;
        n08Var.O(4);
        if (n08Var.m() != 1751411826) {
            i += 4;
        }
        n08Var.N(i);
    }

    public static void b(defpackage.n08 r48, int r49, int r50, int r51, int r52, java.lang.String r53, boolean r54, defpackage.ps3 r55, defpackage.vz0 r56, int r57) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zz0.b(n08, int, int, int, int, java.lang.String, boolean, ps3, vz0, int):void");
    }

    public static tz0 c(int i, n08 n08Var) {
        long j;
        n08Var.N(i + 12);
        n08Var.O(1);
        d(n08Var);
        n08Var.O(2);
        int A = n08Var.A();
        if ((A & 128) != 0) {
            n08Var.O(2);
        }
        if ((A & 64) != 0) {
            n08Var.O(n08Var.A());
        }
        if ((A & 32) != 0) {
            n08Var.O(2);
        }
        n08Var.O(1);
        d(n08Var);
        String e = hi7.e(n08Var.A());
        if (!"audio/mpeg".equals(e) && !"audio/vnd.dts".equals(e) && !"audio/vnd.dts.hd".equals(e)) {
            n08Var.O(4);
            long C = n08Var.C();
            long C2 = n08Var.C();
            n08Var.O(1);
            int d = d(n08Var);
            long j2 = C2;
            byte[] bArr = new byte[d];
            n08Var.k(0, d, bArr);
            if (j2 <= 0) {
                j2 = -1;
            }
            if (C > 0) {
                j = C;
            } else {
                j = -1;
            }
            return new tz0(e, bArr, j2, j);
        }
        return new tz0(e, null, -1L, -1L);
    }

    public static int d(n08 n08Var) {
        int A = n08Var.A();
        int i = A & 127;
        while ((A & 128) == 128) {
            A = n08Var.A();
            i = (i << 7) | (A & 127);
        }
        return i;
    }

    public static int e(int i) {
        return (i >> 24) & 255;
    }

    public static defpackage.yh7 f(defpackage.zj7 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zz0.f(zj7):yh7");
    }

    public static fk7 g(n08 n08Var) {
        long u;
        long u2;
        n08Var.N(8);
        if (e(n08Var.m()) == 0) {
            u = n08Var.C();
            u2 = n08Var.C();
        } else {
            u = n08Var.u();
            u2 = n08Var.u();
        }
        return new fk7(u, u2, n08Var.C());
    }

    public static Pair h(n08 n08Var, int i, int i2) {
        boolean z;
        boolean z2;
        boolean z3;
        Integer num;
        s4c s4cVar;
        Pair create;
        int i3;
        int i4;
        Integer num2;
        boolean z4;
        int i5 = n08Var.b;
        while (i5 - i < i2) {
            n08Var.N(i5);
            int m = n08Var.m();
            boolean z5 = false;
            if (m > 0) {
                z = true;
            } else {
                z = false;
            }
            zne.a("childAtomSize must be positive", z);
            if (n08Var.m() == 1936289382) {
                int i6 = i5 + 8;
                int i7 = 0;
                int i8 = -1;
                Integer num3 = null;
                String str = null;
                while (i6 - i5 < m) {
                    n08Var.N(i6);
                    int m2 = n08Var.m();
                    int m3 = n08Var.m();
                    if (m3 == 1718775137) {
                        num3 = Integer.valueOf(n08Var.m());
                    } else if (m3 == 1935894637) {
                        n08Var.O(4);
                        str = n08Var.y(4, StandardCharsets.UTF_8);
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
                    zne.a("frma atom is mandatory", z2);
                    if (i8 != -1) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    zne.a("schi atom is mandatory", z3);
                    int i9 = i8 + 8;
                    while (true) {
                        if (i9 - i8 < i7) {
                            n08Var.N(i9);
                            int m4 = n08Var.m();
                            if (n08Var.m() == 1952804451) {
                                int e = e(n08Var.m());
                                n08Var.O(1);
                                if (e == 0) {
                                    n08Var.O(1);
                                    i4 = 0;
                                    i3 = 0;
                                } else {
                                    int A = n08Var.A();
                                    i3 = A & 15;
                                    i4 = (A & 240) >> 4;
                                }
                                if (n08Var.A() == 1) {
                                    num2 = num3;
                                    z4 = true;
                                } else {
                                    num2 = num3;
                                    z4 = false;
                                }
                                int A2 = n08Var.A();
                                byte[] bArr2 = new byte[16];
                                n08Var.k(0, 16, bArr2);
                                if (z4 && A2 == 0) {
                                    int A3 = n08Var.A();
                                    byte[] bArr3 = new byte[A3];
                                    n08Var.k(0, A3, bArr3);
                                    bArr = bArr3;
                                }
                                num = num2;
                                s4cVar = new s4c(z4, str, A2, bArr2, i4, i3, bArr);
                            } else {
                                i9 += m4;
                            }
                        } else {
                            num = num3;
                            s4cVar = null;
                            break;
                        }
                    }
                    if (s4cVar != null) {
                        z5 = true;
                    }
                    zne.a("tenc atom is mandatory", z5);
                    String str2 = ifc.a;
                    create = Pair.create(num, s4cVar);
                }
                if (create != null) {
                    return create;
                }
            }
            i5 += m;
        }
        return null;
    }

    public static defpackage.vz0 i(defpackage.n08 r65, defpackage.xz0 r66, java.lang.String r67, defpackage.ps3 r68, boolean r69) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zz0.i(n08, xz0, java.lang.String, ps3, boolean):vz0");
    }

    public static java.util.ArrayList j(defpackage.zj7 r58, defpackage.vv4 r59, long r60, defpackage.ps3 r62, boolean r63, boolean r64, defpackage.gt4 r65, boolean r66) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zz0.j(zj7, vv4, long, ps3, boolean, boolean, gt4, boolean):java.util.ArrayList");
    }

    public static defpackage.yh7 k(defpackage.ak7 r24, boolean r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zz0.k(ak7, boolean):yh7");
    }
}
