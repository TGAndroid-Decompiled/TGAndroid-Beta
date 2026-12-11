package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class vwc extends dlb {
    public k7d n;
    public int o;
    public boolean p;
    public wwc q;
    public tf8 r;

    @Override
    public final void a(long j) {
        boolean z;
        this.g = j;
        int i = 0;
        if (j != 0) {
            z = true;
        } else {
            z = false;
        }
        this.p = z;
        wwc wwcVar = this.q;
        if (wwcVar != null) {
            i = wwcVar.e;
        }
        this.o = i;
    }

    @Override
    public final long b(o58 o58Var) {
        int i;
        int i2 = 0;
        if ((o58Var.a[0] & 1) == 1) {
            return -1L;
        }
        k7d k7dVar = this.n;
        k7dVar.getClass();
        byte b = o58Var.a[0];
        wwc wwcVar = (wwc) k7dVar.a;
        vu5[] vu5VarArr = (vu5[]) k7dVar.d;
        if (vu5VarArr[(b >> 1) & (255 >>> (8 - zbf.a(vu5VarArr.length - 1)))].b) {
            i = wwcVar.f;
        } else {
            i = wwcVar.e;
        }
        int i3 = this.o;
        if (this.p) {
            i2 = (i3 + i) / 4;
        }
        long j = i2;
        byte[] bArr = o58Var.a;
        int length = bArr.length;
        int i4 = o58Var.c + 4;
        if (length < i4) {
            byte[] copyOf = Arrays.copyOf(bArr, i4);
            o58Var.L(copyOf.length, copyOf);
        } else {
            o58Var.M(i4);
        }
        byte[] bArr2 = o58Var.a;
        int i5 = o58Var.c;
        bArr2[i5 - 4] = (byte) (j & 255);
        bArr2[i5 - 3] = (byte) ((j >>> 8) & 255);
        bArr2[i5 - 2] = (byte) ((j >>> 16) & 255);
        bArr2[i5 - 1] = (byte) ((j >>> 24) & 255);
        this.p = true;
        this.o = i;
        return j;
    }

    @Override
    public final boolean c(o58 o58Var, long j, bq4 bq4Var) {
        k7d k7dVar;
        int i;
        int i2;
        long j2;
        int i3;
        int i4;
        if (this.n != null) {
            ((sr4) bq4Var.b).getClass();
            return false;
        }
        wwc wwcVar = this.q;
        int i5 = 4;
        if (wwcVar == null) {
            zbf.c(1, o58Var, false);
            o58Var.s();
            int A = o58Var.A();
            int s = o58Var.s();
            int o = o58Var.o();
            if (o <= 0) {
                i3 = -1;
            } else {
                i3 = o;
            }
            int o2 = o58Var.o();
            if (o2 <= 0) {
                i4 = -1;
            } else {
                i4 = o2;
            }
            o58Var.o();
            int A2 = o58Var.A();
            o58Var.A();
            this.q = new wwc(A, s, i3, i4, (int) Math.pow(2.0d, A2 & 15), (int) Math.pow(2.0d, (A2 & 240) >> 4), Arrays.copyOf(o58Var.a, o58Var.c));
        } else {
            tf8 tf8Var = this.r;
            if (tf8Var == null) {
                this.r = zbf.b(o58Var, true, true);
            } else {
                int i6 = o58Var.c;
                byte[] bArr = new byte[i6];
                System.arraycopy(o58Var.a, 0, bArr, 0, i6);
                short s2 = wwcVar.a;
                int i7 = 5;
                zbf.c(5, o58Var, false);
                int A3 = o58Var.A() + 1;
                jf1 jf1Var = new jf1(o58Var.a);
                int i8 = 3;
                jf1Var.n(o58Var.b << 3);
                int i9 = 0;
                while (true) {
                    int i10 = 2;
                    int i11 = 16;
                    int i12 = i8;
                    if (i9 < A3) {
                        if (jf1Var.f(24) == 5653314) {
                            int f = jf1Var.f(16);
                            int f2 = jf1Var.f(24);
                            if (!jf1Var.e()) {
                                boolean e = jf1Var.e();
                                for (int i13 = 0; i13 < f2; i13++) {
                                    if (e) {
                                        if (jf1Var.e()) {
                                            jf1Var.n(5);
                                        }
                                    } else {
                                        jf1Var.n(5);
                                    }
                                }
                            } else {
                                jf1Var.n(5);
                                for (int i14 = 0; i14 < f2; i14 += jf1Var.f(zbf.a(f2 - i14))) {
                                }
                            }
                            int f3 = jf1Var.f(4);
                            if (f3 <= 2) {
                                if (f3 == 1 || f3 == 2) {
                                    jf1Var.n(32);
                                    jf1Var.n(32);
                                    int f4 = jf1Var.f(4) + 1;
                                    jf1Var.n(1);
                                    if (f3 == 1) {
                                        if (f != 0) {
                                            j2 = (long) Math.floor(Math.pow(f2, 1.0d / f));
                                        } else {
                                            j2 = 0;
                                        }
                                    } else {
                                        j2 = f * f2;
                                    }
                                    jf1Var.n((int) (j2 * f4));
                                }
                                i9++;
                                i8 = i12;
                            } else {
                                throw r58.a("lookup type greater than 2 not decodable: " + f3, null);
                            }
                        } else {
                            throw r58.a("expected code book to start with [0x56, 0x43, 0x42] at " + ((jf1Var.d << 3) + jf1Var.e), null);
                        }
                    } else {
                        int i15 = 6;
                        int f5 = jf1Var.f(6) + 1;
                        for (int i16 = 0; i16 < f5; i16++) {
                            if (jf1Var.f(16) != 0) {
                                throw r58.a("placeholder of time domain transforms not zeroed out", null);
                            }
                        }
                        int i17 = 1;
                        int f6 = jf1Var.f(6) + 1;
                        int i18 = 0;
                        while (i18 < f6) {
                            int f7 = jf1Var.f(i11);
                            if (f7 != 0) {
                                if (f7 == i17) {
                                    int f8 = jf1Var.f(i7);
                                    int[] iArr = new int[f8];
                                    int i19 = -1;
                                    for (int i20 = 0; i20 < f8; i20++) {
                                        int f9 = jf1Var.f(i5);
                                        iArr[i20] = f9;
                                        if (f9 > i19) {
                                            i19 = f9;
                                        }
                                    }
                                    int i21 = i19 + 1;
                                    int[] iArr2 = new int[i21];
                                    int i22 = 0;
                                    while (i22 < i21) {
                                        iArr2[i22] = jf1Var.f(i12) + 1;
                                        int f10 = jf1Var.f(i10);
                                        if (f10 > 0) {
                                            jf1Var.n(8);
                                        }
                                        int i23 = 0;
                                        for (int i24 = 1; i23 < (i24 << f10); i24 = 1) {
                                            jf1Var.n(8);
                                            i23++;
                                        }
                                        i22++;
                                        i12 = 3;
                                        i10 = 2;
                                    }
                                    jf1Var.n(i10);
                                    int f11 = jf1Var.f(4);
                                    int i25 = 0;
                                    int i26 = 0;
                                    for (int i27 = 0; i27 < f8; i27++) {
                                        i25 += iArr2[iArr[i27]];
                                        while (i26 < i25) {
                                            jf1Var.n(f11);
                                            i26++;
                                        }
                                    }
                                } else {
                                    throw r58.a("floor type greater than 1 not decodable: " + f7, null);
                                }
                            } else {
                                int i28 = 8;
                                jf1Var.n(8);
                                jf1Var.n(16);
                                jf1Var.n(16);
                                jf1Var.n(6);
                                jf1Var.n(8);
                                int f12 = jf1Var.f(4) + 1;
                                int i29 = 0;
                                while (i29 < f12) {
                                    jf1Var.n(i28);
                                    i29++;
                                    i28 = 8;
                                }
                            }
                            i18++;
                            i12 = 3;
                            i15 = 6;
                            i10 = 2;
                            i5 = 4;
                            i11 = 16;
                            i7 = 5;
                            i17 = 1;
                        }
                        int f13 = jf1Var.f(i15) + 1;
                        int i30 = 0;
                        while (i30 < f13) {
                            if (jf1Var.f(16) <= 2) {
                                jf1Var.n(24);
                                jf1Var.n(24);
                                jf1Var.n(24);
                                int f14 = jf1Var.f(i15) + 1;
                                jf1Var.n(8);
                                int[] iArr3 = new int[f14];
                                for (int i31 = 0; i31 < f14; i31++) {
                                    int f15 = jf1Var.f(3);
                                    if (jf1Var.e()) {
                                        i2 = jf1Var.f(5);
                                    } else {
                                        i2 = 0;
                                    }
                                    iArr3[i31] = (i2 << 3) + f15;
                                }
                                for (int i32 = 0; i32 < f14; i32++) {
                                    for (int i33 = 0; i33 < 8; i33++) {
                                        if ((iArr3[i32] & (1 << i33)) != 0) {
                                            jf1Var.n(8);
                                        }
                                    }
                                }
                                i30++;
                                i15 = 6;
                            } else {
                                throw r58.a("residueType greater than 2 is not decodable", null);
                            }
                        }
                        int f16 = jf1Var.f(i15) + 1;
                        for (int i34 = 0; i34 < f16; i34++) {
                            int f17 = jf1Var.f(16);
                            if (f17 != 0) {
                                hod.c("VorbisUtil", "mapping type other than 0 not supported: " + f17);
                            } else {
                                if (jf1Var.e()) {
                                    i = jf1Var.f(4) + 1;
                                } else {
                                    i = 1;
                                }
                                if (jf1Var.e()) {
                                    int f18 = jf1Var.f(8) + 1;
                                    for (int i35 = 0; i35 < f18; i35++) {
                                        int i36 = s2 - 1;
                                        jf1Var.n(zbf.a(i36));
                                        jf1Var.n(zbf.a(i36));
                                    }
                                }
                                if (jf1Var.f(2) == 0) {
                                    if (i > 1) {
                                        for (int i37 = 0; i37 < s2; i37++) {
                                            jf1Var.n(4);
                                        }
                                    }
                                    for (int i38 = 0; i38 < i; i38++) {
                                        jf1Var.n(8);
                                        jf1Var.n(8);
                                        jf1Var.n(8);
                                    }
                                } else {
                                    throw r58.a("to reserved bits must be zero after mapping coupling steps", null);
                                }
                            }
                        }
                        int f19 = jf1Var.f(6) + 1;
                        vu5[] vu5VarArr = new vu5[f19];
                        for (int i39 = 0; i39 < f19; i39++) {
                            boolean e2 = jf1Var.e();
                            jf1Var.f(16);
                            jf1Var.f(16);
                            jf1Var.f(8);
                            vu5VarArr[i39] = new vu5((byte) 4, e2);
                        }
                        if (jf1Var.e()) {
                            k7dVar = new k7d(wwcVar, tf8Var, bArr, vu5VarArr);
                        } else {
                            throw r58.a("framing bit after modes not set as expected", null);
                        }
                    }
                }
            }
        }
        k7dVar = null;
        this.n = k7dVar;
        if (k7dVar == null) {
            return true;
        }
        wwc wwcVar2 = (wwc) k7dVar.a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(wwcVar2.g);
        arrayList.add((byte[]) k7dVar.c);
        kl7 a = xwc.a(bu5.r((String[]) ((tf8) k7dVar.b).b));
        rr4 rr4Var = new rr4();
        rr4Var.r = tl7.n("audio/ogg");
        rr4Var.s = tl7.n("audio/vorbis");
        rr4Var.i = wwcVar2.d;
        rr4Var.j = wwcVar2.c;
        rr4Var.M = wwcVar2.a;
        rr4Var.O = wwcVar2.b;
        rr4Var.v = arrayList;
        rr4Var.l = a;
        bq4Var.b = new sr4(rr4Var);
        return true;
    }

    @Override
    public final void d(boolean z) {
        super.d(z);
        if (z) {
            this.n = null;
            this.q = null;
            this.r = null;
        }
        this.o = 0;
        this.p = false;
    }
}
