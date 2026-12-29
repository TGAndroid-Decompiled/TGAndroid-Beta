package defpackage;

import android.util.LongSparseArray;
import android.util.SparseArray;
import j$.util.DesugarCollections;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
public final class xt6 implements xb4 {
    public static final byte[] r0 = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    public static final byte[] s0;
    public static final byte[] t0;
    public static final byte[] u0;
    public static final UUID v0;
    public static final Map w0;
    public tt6 A;
    public wt6 B;
    public boolean C;
    public int D;
    public long E;
    public final SparseArray F;
    public boolean G;
    public long H;
    public int I;
    public long J;
    public long K;
    public int L;
    public boolean M;
    public long N;
    public long O;
    public long P;
    public boolean Q;
    public long R;
    public boolean S;
    public long T;
    public boolean U;
    public byte V;
    public long W;
    public long X;
    public int Y;
    public int Z;
    public final jd3 a;
    public int[] a0;
    public final hcf b;
    public int b0;
    public final SparseArray c;
    public int c0;
    public final LongSparseArray d;
    public int d0;
    public final boolean e;
    public int e0;
    public final boolean f;
    public boolean f0;
    public final boolean g;
    public long g0;
    public final dpb h;
    public int h0;
    public final r88 i;
    public int i0;
    public final r88 j;
    public int j0;
    public final r88 k;
    public boolean k0;
    public final r88 l;
    public boolean l0;
    public final r88 m;
    public boolean m0;
    public final r88 n;
    public short n0;
    public final r88 o;
    public byte o0;
    public final r88 p;
    public boolean p0;
    public final r88 q;
    public zb4 q0;
    public final r88 r;
    public ByteBuffer s;
    public long t;
    public long u;
    public long v;
    public long w;
    public long x;
    public boolean y;
    public boolean z;

    static {
        String str = lbf.a;
        s0 = "Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text".getBytes(StandardCharsets.UTF_8);
        t0 = new byte[]{68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
        u0 = new byte[]{87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};
        v0 = new UUID(72057594037932032L, -9223371306706625679L);
        HashMap hashMap = new HashMap();
        oq1.p(0, hashMap, "htc_video_rotA-000", 90, "htc_video_rotA-090");
        oq1.p(180, hashMap, "htc_video_rotA-180", 270, "htc_video_rotA-270");
        w0 = DesugarCollections.unmodifiableMap(hashMap);
    }

    public xt6(dpb dpbVar, int i) {
        boolean z;
        jd3 jd3Var = new jd3();
        this.u = -1L;
        this.v = -9223372036854775807L;
        this.w = -9223372036854775807L;
        this.x = -9223372036854775807L;
        this.H = -9223372036854775807L;
        this.I = -1;
        this.J = -1L;
        this.K = -1L;
        this.L = -1;
        this.N = -1L;
        this.O = -1L;
        this.P = -1L;
        this.R = -1L;
        this.T = -9223372036854775807L;
        this.a = jd3Var;
        jd3Var.d = new nk4(this);
        this.h = dpbVar;
        this.F = new SparseArray();
        if ((i & 1) == 0) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        this.g = (i & 2) == 0;
        this.f = true;
        this.b = new hcf();
        this.d = new LongSparseArray();
        this.c = new SparseArray();
        this.k = new r88(4);
        this.l = new r88(ByteBuffer.allocate(4).putInt(-1).array());
        this.m = new r88(4);
        this.i = new r88(thg.a);
        this.j = new r88(4);
        this.n = new r88();
        this.o = new r88();
        this.p = new r88(8);
        this.q = new r88();
        this.r = new r88();
        this.a0 = new int[1];
        this.z = true;
    }

    public static byte[] j(long j, long j2, String str) {
        boolean z;
        if (j != -9223372036854775807L) {
            z = true;
        } else {
            z = false;
        }
        wyh.f(z);
        int i = (int) (j / 3600000000L);
        long j3 = j - (i * 3600000000L);
        int i2 = (int) (j3 / 60000000);
        long j4 = j3 - (i2 * 60000000);
        int i3 = (int) (j4 / 1000000);
        String format = String.format(Locale.US, str, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf((int) ((j4 - (i3 * 1000000)) / j2)));
        String str2 = lbf.a;
        return format.getBytes(StandardCharsets.UTF_8);
    }

    @Override
    public final int b(yb4 yb4Var, p31 p31Var) {
        int i = 0;
        this.U = false;
        boolean z = true;
        while (z) {
            if (this.U) {
                return 0;
            }
            td3 td3Var = (td3) yb4Var;
            boolean a = this.a.a(td3Var);
            if (a) {
                long j = td3Var.d;
                if (this.Q) {
                    this.R = j;
                    p31Var.a = this.P;
                    this.Q = false;
                    return 1;
                }
                if (this.S) {
                    long j2 = this.R;
                    if (j2 != -1) {
                        p31Var.a = j2;
                        this.R = -1L;
                        return 1;
                    }
                }
                long j3 = ((td3) yb4Var).d;
                if (this.M) {
                    this.O = j3;
                    p31Var.a = this.N;
                    this.M = false;
                    return 1;
                } else if (this.C) {
                    long j4 = this.O;
                    if (j4 != -1) {
                        p31Var.a = j4;
                        this.O = -1L;
                        return 1;
                    }
                } else {
                    continue;
                }
            }
            z = a;
        }
        while (true) {
            SparseArray sparseArray = this.c;
            if (i < sparseArray.size()) {
                wt6 wt6Var = (wt6) sparseArray.valueAt(i);
                wt6Var.d0.getClass();
                b5f b5fVar = wt6Var.W;
                if (b5fVar != null) {
                    b5fVar.a(wt6Var.d0, wt6Var.l);
                }
                i++;
            } else {
                return -1;
            }
        }
    }

    @Override
    public final boolean c(yb4 yb4Var) {
        long R;
        int i;
        ne neVar = new ne((byte) 15);
        r88 r88Var = (r88) neVar.c;
        td3 td3Var = (td3) yb4Var;
        long j = td3Var.c;
        int i2 = (j > (-1L) ? 1 : (j == (-1L) ? 0 : -1));
        long j2 = 1024;
        if (i2 != 0 && j <= 1024) {
            j2 = j;
        }
        int i3 = (int) j2;
        td3Var.i(r88Var.a, 0, 4, false);
        long C = r88Var.C();
        neVar.b = 4;
        while (true) {
            if (C != 440786851) {
                int i4 = neVar.b + 1;
                neVar.b = i4;
                if (i4 == i3) {
                    break;
                }
                td3Var.i(r88Var.a, 0, 1, false);
                C = ((C << 8) & (-256)) | (r88Var.a[0] & 255);
            } else {
                long R2 = neVar.R(td3Var);
                long j3 = neVar.b;
                if (R2 != Long.MIN_VALUE && (i2 == 0 || j3 + R2 < j)) {
                    while (true) {
                        int i5 = (neVar.b > (j3 + R2) ? 1 : (neVar.b == (j3 + R2) ? 0 : -1));
                        if (i5 < 0) {
                            if (neVar.R(td3Var) == Long.MIN_VALUE || (R = neVar.R(td3Var)) < 0 || R > 2147483647L) {
                                break;
                            } else if (i != 0) {
                                int i6 = (int) R;
                                td3Var.a(i6, false);
                                neVar.b += i6;
                            }
                        } else if (i5 == 0) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override
    public final void d(long j, long j2) {
        this.T = -9223372036854775807L;
        this.V = (byte) 0;
        jd3 jd3Var = this.a;
        jd3Var.e = (byte) 0;
        jd3Var.b.clear();
        hcf hcfVar = jd3Var.c;
        hcfVar.a = false;
        hcfVar.b = 0;
        hcf hcfVar2 = this.b;
        hcfVar2.a = false;
        hcfVar2.b = 0;
        o();
        this.G = false;
        this.H = -9223372036854775807L;
        this.I = -1;
        this.J = -1L;
        this.K = -1L;
        if (!this.C) {
            this.F.clear();
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.c;
            if (i < sparseArray.size()) {
                b5f b5fVar = ((wt6) sparseArray.valueAt(i)).W;
                if (b5fVar != null) {
                    b5fVar.b = false;
                    b5fVar.c = 0;
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final List e() {
        yr4 yr4Var = fv5.b;
        return gj9.e;
    }

    @Override
    public final void f(zb4 zb4Var) {
        if (this.g) {
            zb4Var = new tm4(zb4Var, this.h);
        }
        this.q0 = zb4Var;
    }

    public final void g(int i) {
        if (this.G) {
            return;
        }
        throw u88.a("Element " + i + " must be in a Cues", null);
    }

    public final void h(int i) {
        if (this.B != null) {
            return;
        }
        throw u88.a("Element " + i + " must be in a TrackEntry", null);
    }

    public final void i(defpackage.wt6 r18, long r19, int r21, int r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xt6.i(wt6, long, int, int, int):void");
    }

    public final tt6 k(int i) {
        tt6 tt6Var = this.A;
        if (tt6Var != null) {
            return tt6Var;
        }
        throw u88.a("Element " + i + " must be in an EditionEntry", null);
    }

    public final void l() {
        if (this.z) {
            if (this.P == -1 || this.S) {
                int i = 0;
                while (true) {
                    SparseArray sparseArray = this.c;
                    if (i < sparseArray.size()) {
                        if (((wt6) sparseArray.valueAt(i)).X) {
                            return;
                        }
                        i++;
                    } else {
                        zb4 zb4Var = this.q0;
                        zb4Var.getClass();
                        zb4Var.z0();
                        this.z = false;
                        return;
                    }
                }
            }
        }
    }

    public final void m() {
        if (this.C) {
            return;
        }
        if (this.e && this.N != -1) {
            this.M = true;
            return;
        }
        zb4 zb4Var = this.q0;
        zb4Var.getClass();
        zb4Var.h1(new pe0(this.x));
        this.C = true;
    }

    public final void n(td3 td3Var, int i) {
        r88 r88Var = this.k;
        if (r88Var.c >= i) {
            return;
        }
        byte[] bArr = r88Var.a;
        if (bArr.length < i) {
            r88Var.c(Math.max(bArr.length << 1, i));
        }
        byte[] bArr2 = r88Var.a;
        int i2 = r88Var.c;
        td3Var.g(bArr2, i2, i - i2, false);
        r88Var.M(i);
    }

    public final void o() {
        this.h0 = 0;
        this.i0 = 0;
        this.j0 = 0;
        this.k0 = false;
        this.l0 = false;
        this.m0 = false;
        this.n0 = (short) 0;
        this.o0 = (byte) 0;
        this.p0 = false;
        this.n.K(0);
    }

    public final long p(long j) {
        long j2 = this.v;
        if (j2 != -9223372036854775807L) {
            String str = lbf.a;
            return lbf.g0(j, j2, 1000L, RoundingMode.DOWN);
        }
        throw u88.a("Can't scale timecode prior to timecodeScale being set.", null);
    }

    public final void q(defpackage.wt6 r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xt6.q(wt6):void");
    }

    public final int r(td3 td3Var, wt6 wt6Var, int i, boolean z) {
        int f;
        int f2;
        int i2;
        boolean z2;
        boolean z3;
        short s;
        if ("S_TEXT/UTF8".equals(wt6Var.c)) {
            s(td3Var, r0, i);
            int i3 = this.i0;
            o();
            return i3;
        } else if (!"S_TEXT/ASS".equals(wt6Var.c) && !"S_TEXT/SSA".equals(wt6Var.c)) {
            if ("S_TEXT/WEBVTT".equals(wt6Var.c)) {
                s(td3Var, u0, i);
                int i4 = this.i0;
                o();
                return i4;
            }
            if (wt6Var.X) {
                wt6Var.e0.getClass();
                et4 h = f5g.h(td3Var, i, wt6Var.e0);
                wt6Var.e0 = h;
                wt6Var.d0.g(h);
                wt6Var.X = false;
                l();
            }
            e0f e0fVar = wt6Var.d0;
            boolean z4 = this.k0;
            r88 r88Var = this.n;
            int i5 = 2;
            boolean z5 = true;
            if (!z4) {
                boolean z6 = wt6Var.j;
                r88 r88Var2 = this.k;
                if (z6) {
                    this.d0 &= -1073741825;
                    int i6 = 128;
                    if (!this.l0) {
                        td3Var.g(r88Var2.a, 0, 1, false);
                        this.h0++;
                        byte b = r88Var2.a[0];
                        if ((b & 128) != 128) {
                            this.o0 = b;
                            this.l0 = true;
                        } else {
                            throw u88.a("Extension bit is set in signal byte", null);
                        }
                    }
                    byte b2 = this.o0;
                    if ((b2 & 1) == 1) {
                        if ((b2 & 2) == 2) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        this.d0 |= 1073741824;
                        if (!this.p0) {
                            r88 r88Var3 = this.p;
                            td3Var.g(r88Var3.a, 0, 8, false);
                            this.h0 += 8;
                            this.p0 = true;
                            byte[] bArr = r88Var2.a;
                            if (!z3) {
                                i6 = 0;
                            }
                            bArr[0] = (byte) (i6 | 8);
                            r88Var2.N(0);
                            e0fVar.b(r88Var2, 1, 1);
                            this.i0++;
                            r88Var3.N(0);
                            e0fVar.b(r88Var3, 8, 1);
                            this.i0 += 8;
                        }
                        if (z3) {
                            if (!this.m0) {
                                td3Var.g(r88Var2.a, 0, 1, false);
                                this.h0++;
                                r88Var2.N(0);
                                this.n0 = r88Var2.A();
                                this.m0 = true;
                            }
                            int i7 = this.n0 << 2;
                            r88Var2.K(i7);
                            td3Var.g(r88Var2.a, 0, i7, false);
                            this.h0 += i7;
                            short s2 = (short) ((this.n0 / 2) + 1);
                            int i8 = (s2 * 6) + 2;
                            ByteBuffer byteBuffer = this.s;
                            if (byteBuffer == null || byteBuffer.capacity() < i8) {
                                this.s = ByteBuffer.allocate(i8);
                            }
                            this.s.position(0);
                            this.s.putShort(s2);
                            int i9 = 0;
                            int i10 = 0;
                            while (true) {
                                s = this.n0;
                                if (i9 >= s) {
                                    break;
                                }
                                int E = r88Var2.E();
                                int i11 = i9 % 2;
                                int i12 = i5;
                                ByteBuffer byteBuffer2 = this.s;
                                int i13 = E - i10;
                                if (i11 == 0) {
                                    byteBuffer2.putShort((short) i13);
                                } else {
                                    byteBuffer2.putInt(i13);
                                }
                                i9++;
                                i10 = E;
                                i5 = i12;
                            }
                            i2 = i5;
                            int i14 = (i - this.h0) - i10;
                            int i15 = s % 2;
                            ByteBuffer byteBuffer3 = this.s;
                            if (i15 == 1) {
                                byteBuffer3.putInt(i14);
                            } else {
                                byteBuffer3.putShort((short) i14);
                                this.s.putInt(0);
                            }
                            byte[] array = this.s.array();
                            r88 r88Var4 = this.q;
                            r88Var4.L(i8, array);
                            e0fVar.b(r88Var4, i8, 1);
                            this.i0 += i8;
                        }
                    }
                    i2 = 2;
                } else {
                    i2 = 2;
                    byte[] bArr2 = wt6Var.k;
                    if (bArr2 != null) {
                        r88Var.L(bArr2.length, bArr2);
                    }
                }
                if ("A_OPUS".equals(wt6Var.c)) {
                    z2 = z;
                } else if (wt6Var.h > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    this.d0 |= 268435456;
                    this.r.K(0);
                    int i16 = (r88Var.c + i) - this.h0;
                    r88Var2.K(4);
                    byte[] bArr3 = r88Var2.a;
                    bArr3[0] = (byte) ((i16 >> 24) & 255);
                    bArr3[1] = (byte) ((i16 >> 16) & 255);
                    bArr3[i2] = (byte) ((i16 >> 8) & 255);
                    bArr3[3] = (byte) (i16 & 255);
                    e0fVar.b(r88Var2, 4, i2);
                    this.i0 += 4;
                }
                this.k0 = true;
            }
            int i17 = i + r88Var.c;
            if (!"V_MPEG4/ISO/AVC".equals(wt6Var.c) && !"V_MPEGH/ISO/HEVC".equals(wt6Var.c)) {
                if (wt6Var.W != null) {
                    if (r88Var.c != 0) {
                        z5 = false;
                    }
                    wyh.q(z5);
                    wt6Var.W.c(td3Var);
                }
                while (true) {
                    int i18 = this.h0;
                    if (i18 >= i17) {
                        break;
                    }
                    int i19 = i17 - i18;
                    int a = r88Var.a();
                    if (a > 0) {
                        f2 = Math.min(i19, a);
                        e0fVar.e(f2, r88Var);
                    } else {
                        f2 = e0fVar.f(td3Var, i19, false);
                    }
                    this.h0 += f2;
                    this.i0 += f2;
                }
            } else {
                r88 r88Var5 = this.j;
                byte[] bArr4 = r88Var5.a;
                bArr4[0] = 0;
                bArr4[1] = 0;
                bArr4[2] = 0;
                int i20 = wt6Var.f0;
                int i21 = 4 - i20;
                while (this.h0 < i17) {
                    int i22 = this.j0;
                    if (i22 == 0) {
                        int min = Math.min(i20, r88Var.a());
                        td3Var.g(bArr4, i21 + min, i20 - min, false);
                        if (min > 0) {
                            r88Var.k(i21, min, bArr4);
                        }
                        this.h0 += i20;
                        r88Var5.N(0);
                        this.j0 = r88Var5.E();
                        r88 r88Var6 = this.i;
                        r88Var6.N(0);
                        e0fVar.e(4, r88Var6);
                        this.i0 += 4;
                    } else {
                        int a2 = r88Var.a();
                        if (a2 > 0) {
                            f = Math.min(i22, a2);
                            e0fVar.e(f, r88Var);
                        } else {
                            f = e0fVar.f(td3Var, i22, false);
                        }
                        this.h0 += f;
                        this.i0 += f;
                        this.j0 -= f;
                    }
                }
            }
            if ("A_VORBIS".equals(wt6Var.c)) {
                r88 r88Var7 = this.l;
                r88Var7.N(0);
                e0fVar.e(4, r88Var7);
                this.i0 += 4;
            }
            int i23 = this.i0;
            o();
            return i23;
        } else {
            s(td3Var, t0, i);
            int i24 = this.i0;
            o();
            return i24;
        }
    }

    public final void s(td3 td3Var, byte[] bArr, int i) {
        int length = bArr.length + i;
        r88 r88Var = this.o;
        byte[] bArr2 = r88Var.a;
        if (bArr2.length < length) {
            byte[] copyOf = Arrays.copyOf(bArr, length + i);
            r88Var.L(copyOf.length, copyOf);
        } else {
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        }
        td3Var.g(r88Var.a, bArr.length, i, false);
        r88Var.N(0);
        r88Var.M(length);
    }

    @Override
    public final xb4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
