package defpackage;

import android.content.Context;
import android.media.MediaCodecInfo;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.os.Trace;
import android.util.SparseArray;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;
public class ws6 extends ls6 {
    public static final int[] V1 = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};
    public static boolean W1;
    public static boolean X1;
    public int A1;
    public long B1;
    public int C1;
    public int D1;
    public int E1;
    public t2a F1;
    public long G1;
    public boolean H1;
    public long I1;
    public int J1;
    public long K1;
    public poc L1;
    public poc M1;
    public int N1;
    public boolean O1;
    public int P1;
    public vs6 Q1;
    public anc R1;
    public long S1;
    public boolean T1;
    public int U1;
    public final Context a1;
    public final boolean b1;
    public final qec c1;
    public final byte d1;
    public final boolean e1;
    public final cnc f1;
    public final a01 g1;
    public final gn4 h1;
    public final w27 i1;
    public final long j1;
    public final dnc k1;
    public final PriorityQueue l1;
    public zd0 m1;
    public boolean n1;
    public boolean o1;
    public boolean p1;
    public boolean q1;
    public ooc r1;
    public boolean s1;
    public int t1;
    public List u1;
    public Surface v1;
    public um8 w1;
    public xua x1;
    public boolean y1;
    public int z1;

    public ws6(defpackage.us6 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ws6.<init>(us6):void");
    }

    public static boolean J0(java.lang.String r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ws6.J0(java.lang.String):boolean");
    }

    public static int K0(defpackage.is6 r11, defpackage.sr4 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ws6.K0(is6, sr4):int");
    }

    public static List L0(Context context, sr4 sr4Var, boolean z, boolean z2) {
        List e;
        String str = sr4Var.t;
        if (str == null) {
            zt5 zt5Var = bu5.b;
            return dh9.e;
        }
        if (Build.VERSION.SDK_INT >= 26 && "video/dolby-vision".equals(str) && !aw5.b(context)) {
            String c = rs6.c(sr4Var);
            if (c == null) {
                zt5 zt5Var2 = bu5.b;
                e = dh9.e;
            } else {
                e = rs6.e(c, z, z2);
            }
            if (!e.isEmpty()) {
                return e;
            }
        }
        return rs6.g(sr4Var, z, z2);
    }

    public static int M0(is6 is6Var, sr4 sr4Var) {
        int i = sr4Var.u;
        List list = sr4Var.w;
        if (i != -1) {
            int size = list.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                i2 += ((byte[]) list.get(i3)).length;
            }
            return sr4Var.u + i2;
        }
        return K0(is6Var, sr4Var);
    }

    @Override
    public final boolean A0(defpackage.zb3 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ws6.A0(zb3):boolean");
    }

    @Override
    public final void B(long j, long j2) {
        ooc oocVar = this.r1;
        if (oocVar != null) {
            try {
                oocVar.p(j, j2);
            } catch (noc e) {
                throw e(e, e.a, false, 7001);
            }
        }
        super.B(j, j2);
    }

    @Override
    public final boolean B0() {
        boolean z;
        if (this.E0) {
            sr4 sr4Var = this.d0;
            long j = this.I;
            if (j != -9223372036854775807L) {
                if (this.U0 + 1 + j <= Long.MAX_VALUE - (this.P0.c + j)) {
                    z = false;
                    if (this.F1 != null || this.H1 || this.O1 || ((sr4Var != null && sr4Var.v > 0) || z || this.P0.h != -9223372036854775807L)) {
                        return true;
                    }
                }
            }
            z = true;
            if (this.F1 != null) {
            }
            return true;
        }
        return false;
    }

    @Override
    public final boolean C0(is6 is6Var) {
        return O0(is6Var);
    }

    @Override
    public final boolean D0() {
        is6 is6Var = this.j0;
        if (this.r1 != null && is6Var != null) {
            String str = is6Var.a;
            if (str.equals("c2.mtk.avc.decoder") || str.equals("c2.mtk.hevc.decoder") || str.equals("c2.mtk.vp9.decoder")) {
                return true;
            }
        }
        return super.D0();
    }

    @Override
    public final void E(float f, float f2) {
        super.E(f, f2);
        ooc oocVar = this.r1;
        if (oocVar != null) {
            oocVar.d(f);
        } else {
            this.f1.g(f);
        }
        dnc dncVar = this.k1;
        if (dncVar != null) {
            dncVar.c(f);
        }
    }

    @Override
    public final int F0(sr4 sr4Var) {
        boolean z;
        boolean z2;
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = 0;
        if (!tl7.m(sr4Var.t)) {
            return xz6.a(0, 0, 0, 0);
        }
        if (sr4Var.x != null) {
            z = true;
        } else {
            z = false;
        }
        Context context = this.a1;
        List L0 = L0(context, sr4Var, z, false);
        if (z && L0.isEmpty()) {
            L0 = L0(context, sr4Var, false, false);
        }
        if (L0.isEmpty()) {
            return xz6.a(1, 0, 0, 0);
        }
        int i6 = sr4Var.X;
        if (i6 != 0 && i6 != 2) {
            return xz6.a(2, 0, 0, 0);
        }
        is6 is6Var = (is6) L0.get(0);
        boolean e = is6Var.e(context, sr4Var);
        if (!e) {
            for (int i7 = 1; i7 < L0.size(); i7++) {
                is6 is6Var2 = (is6) L0.get(i7);
                if (is6Var2.e(context, sr4Var)) {
                    z2 = false;
                    e = true;
                    is6Var = is6Var2;
                    break;
                }
            }
        }
        z2 = true;
        if (e) {
            i = 4;
        } else {
            i = 3;
        }
        if (is6Var.f(sr4Var)) {
            i2 = 16;
        } else {
            i2 = 8;
        }
        if (is6Var.g) {
            i3 = 64;
        } else {
            i3 = 0;
        }
        if (z2) {
            i4 = 128;
        } else {
            i4 = 0;
        }
        if (Build.VERSION.SDK_INT >= 26 && "video/dolby-vision".equals(sr4Var.t) && !aw5.b(context)) {
            i4 = 256;
        }
        if (e) {
            List L02 = L0(context, sr4Var, z, true);
            if (!L02.isEmpty()) {
                HashMap hashMap = rs6.a;
                ArrayList arrayList = new ArrayList(L02);
                Collections.sort(arrayList, new s01(new ms6(context, sr4Var, (byte) 0), (byte) 6));
                is6 is6Var3 = (is6) arrayList.get(0);
                if (is6Var3.e(context, sr4Var) && is6Var3.f(sr4Var)) {
                    i5 = 32;
                }
            }
        }
        return i | i2 | i5 | i3 | i4;
    }

    @Override
    public final boolean I(long j) {
        if (this.H0 == -9223372036854775807L || j < this.G1) {
            return false;
        }
        long j2 = this.Q0;
        if (j2 != -9223372036854775807L && j <= j2) {
            return false;
        }
        return true;
    }

    @Override
    public final dc3 M(is6 is6Var, sr4 sr4Var, sr4 sr4Var2, boolean z) {
        byte b;
        int i;
        dc3 b2 = is6Var.b(sr4Var, sr4Var2);
        float f = sr4Var.F;
        float f2 = sr4Var2.F;
        int i2 = b2.e;
        zd0 zd0Var = this.m1;
        zd0Var.getClass();
        if (sr4Var2.A > zd0Var.a || sr4Var2.B > zd0Var.b) {
            i2 |= 256;
        }
        if (M0(is6Var, sr4Var2) > zd0Var.c) {
            i2 |= 64;
        }
        if (this.A1 != Integer.MIN_VALUE && (i = Build.VERSION.SDK_INT) < 31 && ((i != 30 || Build.MODEL.startsWith("MiTV")) && f != -1.0f && f2 != -1.0f && (!is6Var.f || !z))) {
            float max = Math.max(f2, f) / Math.min(f2, f);
            if (Math.abs(max - Math.round(max)) > 0.01f) {
                i2 |= 65536;
            }
        }
        int i3 = i2;
        String str = is6Var.a;
        if (i3 != 0) {
            b = 0;
        } else {
            b = b2.d;
        }
        return new dc3(str, sr4Var, sr4Var2, b, i3);
    }

    @Override
    public final hs6 N(IllegalStateException illegalStateException, is6 is6Var) {
        Surface surface = this.v1;
        hs6 hs6Var = new hs6(illegalStateException, is6Var);
        System.identityHashCode(surface);
        if (surface != null) {
            surface.isValid();
        }
        return hs6Var;
    }

    public final android.view.Surface N0(defpackage.is6 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ws6.N0(is6):android.view.Surface");
    }

    public final boolean O0(is6 is6Var) {
        if (this.r1 == null) {
            Surface surface = this.v1;
            if ((surface == null || !surface.isValid()) && !V0(is6Var) && !W0(is6Var)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final boolean P0(zb3 zb3Var) {
        if (!m() && !zb3Var.isLastSample()) {
            long j = this.I;
            if (j != -9223372036854775807L && j - (zb3Var.e - this.P0.c) > 100000) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void Q0() {
        if (this.C1 > 0) {
            this.h.getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j = elapsedRealtime - this.B1;
            int i = this.C1;
            qec qecVar = this.c1;
            Handler handler = (Handler) qecVar.b;
            if (handler != null) {
                handler.post(new coc(qecVar, i, j));
            }
            this.C1 = 0;
            this.B1 = elapsedRealtime;
        }
    }

    public final void R0() {
        es6 es6Var;
        if (this.O1 && (es6Var = this.c0) != null) {
            this.Q1 = new vs6(this, es6Var);
            if (Build.VERSION.SDK_INT >= 33) {
                Bundle bundle = new Bundle();
                bundle.putInt("tunnel-peek", 1);
                es6Var.setParameters(bundle);
            }
        }
    }

    public final void S0(es6 es6Var, int i, long j) {
        Surface surface;
        Trace.beginSection("releaseOutputBuffer");
        es6Var.f(i, j);
        Trace.endSection();
        this.O0.e++;
        boolean z = false;
        this.D1 = 0;
        if (this.r1 == null) {
            poc pocVar = this.L1;
            boolean equals = pocVar.equals(poc.d);
            qec qecVar = this.c1;
            if (!equals && !pocVar.equals(this.M1)) {
                this.M1 = pocVar;
                qecVar.x(pocVar);
            }
            cnc cncVar = this.f1;
            if (cncVar.e != 3) {
                z = true;
            }
            cncVar.e = 3;
            cncVar.k.getClass();
            cncVar.g = nkc.T(SystemClock.elapsedRealtime());
            if (z && (surface = this.v1) != null) {
                qecVar.w(surface);
                this.y1 = true;
            }
        }
    }

    public final void T0(Object obj) {
        Surface surface;
        if (obj instanceof Surface) {
            surface = (Surface) obj;
        } else {
            surface = null;
        }
        Surface surface2 = this.v1;
        qec qecVar = this.c1;
        if (surface2 != surface) {
            this.v1 = surface;
            ooc oocVar = this.r1;
            cnc cncVar = this.f1;
            if (oocVar == null) {
                cncVar.f(surface);
            }
            boolean z = false;
            this.y1 = false;
            byte b = this.n;
            es6 es6Var = this.c0;
            if (es6Var != null) {
                if (this.r1 == null) {
                    is6 is6Var = this.j0;
                    is6Var.getClass();
                    if (O0(is6Var) && !this.n1) {
                        Surface N0 = N0(is6Var);
                        if (N0 != null) {
                            try {
                                es6Var.k(N0);
                            } catch (Throwable th) {
                                th.printStackTrace();
                                throw new IllegalArgumentException(th);
                            }
                        } else if (Build.VERSION.SDK_INT >= 35) {
                            es6Var.e();
                        } else {
                            xpb.b();
                            return;
                        }
                    } else {
                        t0();
                        d0();
                    }
                }
                z = true;
            }
            if (surface != null) {
                poc pocVar = this.M1;
                if (pocVar != null) {
                    qecVar.x(pocVar);
                }
            } else {
                this.M1 = null;
                ooc oocVar2 = this.r1;
                if (oocVar2 != null) {
                    oocVar2.k();
                }
            }
            if (b == 2) {
                ooc oocVar3 = this.r1;
                if (oocVar3 != null) {
                    oocVar3.r(z);
                } else {
                    cncVar.c(z);
                }
            }
            R0();
        } else if (surface != null) {
            poc pocVar2 = this.M1;
            if (pocVar2 != null) {
                qecVar.x(pocVar2);
            }
            Surface surface3 = this.v1;
            if (surface3 != null && this.y1) {
                qecVar.w(surface3);
            }
        }
    }

    @Override
    public final int U(zb3 zb3Var) {
        if (Build.VERSION.SDK_INT >= 34) {
            if ((this.F1 != null || this.O1) && zb3Var.e < this.x && !P0(zb3Var)) {
                return 32;
            }
            return 0;
        }
        return 0;
    }

    public final boolean U0(long j, long j2, boolean z, boolean z2) {
        int F;
        boolean z3;
        if (this.r1 != null && this.b1) {
            j2 -= -this.S1;
        }
        if (j >= -500000 || z || (F = F(j2)) == 0) {
            return false;
        }
        this.G1 = j2;
        if (this.f1.h != -9223372036854775807L) {
            z3 = true;
        } else {
            z3 = false;
        }
        PriorityQueue priorityQueue = this.l1;
        Iterator it = priorityQueue.iterator();
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            if (((Long) it.next()).longValue() >= this.x && !z3) {
                i++;
            } else {
                i2++;
            }
        }
        priorityQueue.clear();
        wb3 wb3Var = this.O0;
        if (z2) {
            int i3 = wb3Var.d + F;
            wb3Var.f += this.E1;
            wb3Var.d = i3 + i + i2;
        } else {
            wb3Var.j++;
            Y0(F + i, this.E1);
            this.O0.d += i2;
        }
        if (S()) {
            d0();
        }
        ooc oocVar = this.r1;
        if (oocVar != null) {
            oocVar.n(false);
        }
        return true;
    }

    @Override
    public final float V(float f, sr4 sr4Var, sr4[] sr4VarArr) {
        float f2;
        is6 is6Var;
        float f3 = -1.0f;
        for (sr4 sr4Var2 : sr4VarArr) {
            float f4 = sr4Var2.F;
            if (f4 != -1.0f) {
                f3 = Math.max(f3, f4);
            }
        }
        if (f3 == -1.0f && this.c0 != null) {
            gn4 gn4Var = this.h1;
            if (gn4Var.a() != -9223372036854775807L) {
                f3 = 1.0E9f / ((float) gn4Var.a());
            }
        }
        if (f3 == -1.0f) {
            f2 = -1.0f;
        } else {
            f2 = f3 * f;
        }
        if (this.F1 != null && (is6Var = this.j0) != null) {
            int i = sr4Var.A;
            int i2 = sr4Var.B;
            float f5 = -3.4028235E38f;
            if (is6Var.i) {
                float f6 = is6Var.l;
                if (f6 != -3.4028235E38f && is6Var.j == i && is6Var.k == i2) {
                    f5 = f6;
                } else {
                    f5 = 1024.0f;
                    if (!is6Var.g(i, i2, 1024.0d)) {
                        float f7 = 0.0f;
                        while (true) {
                            float f8 = f5 - f7;
                            if (Math.abs(f8) <= 5.0f) {
                                break;
                            }
                            float f9 = (f8 / 2.0f) + f7;
                            if (is6Var.g(i, i2, f9)) {
                                f7 = f9;
                            } else {
                                f5 = f9;
                            }
                        }
                        f5 = f7;
                    }
                    is6Var.l = f5;
                    is6Var.j = i;
                    is6Var.k = i2;
                }
            }
            if (f2 != -1.0f) {
                return Math.max(f2, f5);
            }
            return f5;
        }
        return f2;
    }

    public boolean V0(is6 is6Var) {
        if (Build.VERSION.SDK_INT >= 35 && is6Var.h) {
            return true;
        }
        return false;
    }

    @Override
    public final ArrayList W(sr4 sr4Var, boolean z) {
        boolean z2 = this.O1;
        Context context = this.a1;
        List L0 = L0(context, sr4Var, z, z2);
        HashMap hashMap = rs6.a;
        ArrayList arrayList = new ArrayList(L0);
        Collections.sort(arrayList, new s01(new ms6(context, sr4Var, (byte) 0), (byte) 6));
        return arrayList;
    }

    public boolean W0(is6 is6Var) {
        if (!this.O1 && !J0(is6Var.a)) {
            if (!is6Var.f || um8.b(this.a1)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void X0(es6 es6Var, int i) {
        Trace.beginSection("skipVideoBuffer");
        es6Var.d(i);
        Trace.endSection();
        this.O0.f++;
    }

    public final void Y0(int i, int i2) {
        wb3 wb3Var = this.O0;
        wb3Var.h += i;
        int i3 = i + i2;
        wb3Var.g += i3;
        this.C1 += i3;
        int i4 = this.D1 + i3;
        this.D1 = i4;
        wb3Var.i = Math.max(i4, wb3Var.i);
        byte b = this.d1;
        if (b > 0 && this.C1 >= b) {
            Q0();
        }
    }

    @Override
    public final defpackage.dq Z(defpackage.is6 r25, defpackage.sr4 r26, android.media.MediaCrypto r27, float r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ws6.Z(is6, sr4, android.media.MediaCrypto, float):dq");
    }

    public final void Z0(long j) {
        wb3 wb3Var = this.O0;
        wb3Var.k += j;
        wb3Var.l++;
        this.I1 += j;
        this.J1++;
    }

    @Override
    public final void a0(zb3 zb3Var) {
        ByteBuffer byteBuffer = zb3Var.f;
        if (byteBuffer != null && byteBuffer.remaining() >= 7) {
            byte b = byteBuffer.get();
            short s = byteBuffer.getShort();
            short s2 = byteBuffer.getShort();
            byte b2 = byteBuffer.get();
            byte b3 = byteBuffer.get();
            boolean z = false;
            byteBuffer.position(0);
            if (b == -75 && s == 60 && s2 == 1 && b2 == 4 && (b3 == 0 || b3 == 1)) {
                if (this.p1) {
                    byte[] bArr = new byte[byteBuffer.remaining()];
                    byteBuffer.get(bArr);
                    byteBuffer.position(0);
                    es6 es6Var = this.c0;
                    es6Var.getClass();
                    Bundle bundle = new Bundle();
                    bundle.putByteArray("hdr10-plus-info", bArr);
                    es6Var.setParameters(bundle);
                }
            } else if (Build.VERSION.SDK_INT >= 37) {
                byte[] bArr2 = rm2.a;
                int remaining = byteBuffer.remaining();
                byte[] bArr3 = rm2.d;
                if (remaining >= bArr3.length) {
                    int position = byteBuffer.position();
                    for (int i = 0; i < bArr3.length; i++) {
                        if (byteBuffer.get(position + i) != bArr3[i]) {
                            return;
                        }
                    }
                    byteBuffer.position(5);
                    int remaining2 = byteBuffer.remaining();
                    byte[] bArr4 = new byte[remaining2];
                    byteBuffer.get(bArr4);
                    byteBuffer.position(0);
                    if (remaining2 > 0) {
                        z = true;
                    }
                    this.q1 = z;
                    if (z) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putByteArray("hdr-st2094-50-info", bArr4);
                        es6 es6Var2 = this.c0;
                        es6Var2.getClass();
                        es6Var2.setParameters(bundle2);
                    }
                }
            }
        }
    }

    @Override
    public final void d(int i, Object obj) {
        boolean z;
        boolean z2 = true;
        if (i != 1) {
            if (i != 7) {
                if (i != 10) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i != 13) {
                                if (i != 14) {
                                    switch (i) {
                                        case 16:
                                            obj.getClass();
                                            this.N1 = ((Integer) obj).intValue();
                                            es6 es6Var = this.c0;
                                            if (es6Var != null && Build.VERSION.SDK_INT >= 35) {
                                                Bundle bundle = new Bundle();
                                                bundle.putInt("importance", Math.max(0, -this.N1));
                                                es6Var.setParameters(bundle);
                                                return;
                                            }
                                            return;
                                        case 17:
                                            Surface surface = this.v1;
                                            T0(null);
                                            obj.getClass();
                                            ((ws6) obj).d(1, surface);
                                            return;
                                        case 18:
                                            if (this.F1 != null) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            t2a t2aVar = (t2a) obj;
                                            this.F1 = t2aVar;
                                            if (t2aVar == null) {
                                                z2 = false;
                                            }
                                            if (z != z2) {
                                                G0(this.d0);
                                                return;
                                            }
                                            return;
                                        default:
                                            super.d(i, obj);
                                            return;
                                    }
                                }
                                obj.getClass();
                                xua xuaVar = (xua) obj;
                                if (xuaVar.a != 0 && xuaVar.b != 0) {
                                    this.x1 = xuaVar;
                                    ooc oocVar = this.r1;
                                    if (oocVar != null) {
                                        Surface surface2 = this.v1;
                                        surface2.getClass();
                                        oocVar.c(surface2, xuaVar);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            obj.getClass();
                            List list = (List) obj;
                            if (list.equals(bnc.a)) {
                                ooc oocVar2 = this.r1;
                                if (oocVar2 != null && oocVar2.v()) {
                                    this.r1.u();
                                    return;
                                }
                                return;
                            }
                            this.u1 = list;
                            ooc oocVar3 = this.r1;
                            if (oocVar3 != null) {
                                oocVar3.o(list);
                                return;
                            }
                            return;
                        }
                        obj.getClass();
                        int intValue = ((Integer) obj).intValue();
                        this.A1 = intValue;
                        ooc oocVar4 = this.r1;
                        if (oocVar4 != null) {
                            oocVar4.j(intValue);
                            return;
                        }
                        hnc hncVar = this.f1.b;
                        if (hncVar.i != intValue) {
                            hncVar.i = intValue;
                            hncVar.c(true);
                            return;
                        }
                        return;
                    }
                    obj.getClass();
                    int intValue2 = ((Integer) obj).intValue();
                    this.z1 = intValue2;
                    es6 es6Var2 = this.c0;
                    if (es6Var2 != null) {
                        es6Var2.j(intValue2);
                        return;
                    }
                    return;
                }
                obj.getClass();
                int intValue3 = ((Integer) obj).intValue();
                if (this.P1 != intValue3) {
                    this.P1 = intValue3;
                    if (this.O1) {
                        t0();
                        return;
                    }
                    return;
                }
                return;
            }
            obj.getClass();
            anc ancVar = (anc) obj;
            this.R1 = ancVar;
            ooc oocVar5 = this.r1;
            if (oocVar5 != null) {
                oocVar5.t(ancVar);
                return;
            }
            return;
        }
        T0(obj);
    }

    @Override
    public final void f() {
        ooc oocVar = this.r1;
        if (oocVar != null) {
            int i = this.t1;
            if (i != 0 && i != 1) {
                oocVar.w();
                return;
            } else {
                this.t1 = 0;
                return;
            }
        }
        cnc cncVar = this.f1;
        if (cncVar.e == 0) {
            cncVar.e = 1;
        }
    }

    @Override
    public final boolean f0(sr4 sr4Var) {
        ooc oocVar = this.r1;
        if (oocVar != null && !oocVar.v()) {
            try {
                return this.r1.m(sr4Var);
            } catch (noc e) {
                throw this.e(e, sr4Var, false, 7000);
            }
        }
        return true;
    }

    @Override
    public final void g0(Exception exc) {
        hod.d("MediaCodecVideoRenderer", "Video codec error", exc);
        qec qecVar = this.c1;
        Handler handler = (Handler) qecVar.b;
        if (handler != null) {
            handler.post(new hjc(qecVar, exc, (byte) 16));
        }
    }

    @Override
    public final void h0(long j, long j2, String str) {
        String str2;
        boolean z;
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        qec qecVar = this.c1;
        Handler handler = (Handler) qecVar.b;
        if (handler != null) {
            str2 = str;
            handler.post(new v40(qecVar, str2, j, j2, (byte) 17));
        } else {
            str2 = str;
        }
        this.n1 = J0(str2);
        is6 is6Var = this.j0;
        is6Var.getClass();
        boolean z2 = false;
        if (Build.VERSION.SDK_INT >= 29 && "video/x-vnd.on2.vp9".equals(is6Var.b)) {
            MediaCodecInfo.CodecCapabilities codecCapabilities = is6Var.d;
            if (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) {
                codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
            }
            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : codecProfileLevelArr) {
                if (codecProfileLevel.profile == 16384) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        this.p1 = z;
        if (Build.VERSION.SDK_INT < 37) {
            is6 is6Var2 = this.j0;
            is6Var2.getClass();
            if (is6Var2.b.equals("video/av01")) {
                z2 = true;
            }
        }
        this.o1 = z2;
        R0();
    }

    @Override
    public final String i() {
        return "MediaCodecVideoRenderer";
    }

    @Override
    public final void i0(pm2 pm2Var) {
        qec qecVar = this.c1;
        Handler handler = (Handler) qecVar.b;
        if (handler != null) {
            handler.post(new hjc(qecVar, pm2Var, (byte) 14));
        }
    }

    @Override
    public final void j0(String str) {
        qec qecVar = this.c1;
        Handler handler = (Handler) qecVar.b;
        if (handler != null) {
            handler.post(new hjc(qecVar, str, (byte) 17));
        }
    }

    @Override
    public final dc3 k0(bq4 bq4Var) {
        dc3 k0 = super.k0(bq4Var);
        this.q1 = false;
        sr4 sr4Var = (sr4) bq4Var.c;
        sr4Var.getClass();
        qec qecVar = this.c1;
        Handler handler = (Handler) qecVar.b;
        if (handler != null) {
            handler.post(new ezb(qecVar, sr4Var, k0, (byte) 18));
        }
        dnc dncVar = this.k1;
        if (dncVar != null) {
            dncVar.b();
        }
        return k0;
    }

    @Override
    public final void l0(sr4 sr4Var, MediaFormat mediaFormat) {
        int integer;
        int i;
        es6 es6Var = this.c0;
        if (es6Var != null) {
            es6Var.j(this.z1);
        }
        if (this.O1) {
            i = sr4Var.A;
            integer = sr4Var.B;
        } else {
            mediaFormat.getClass();
            if (mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top")) {
                i = (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1;
                integer = (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1;
            } else {
                int integer2 = mediaFormat.getInteger("width");
                integer = mediaFormat.getInteger("height");
                i = integer2;
            }
        }
        float f = sr4Var.I;
        int i2 = sr4Var.G;
        if (i2 == 90 || i2 == 270) {
            f = 1.0f / f;
            int i3 = integer;
            integer = i;
            i = i3;
        }
        this.L1 = new poc(f, i, integer);
        ooc oocVar = this.r1;
        if (oocVar != null && this.T1) {
            if (i > 0 && integer > 0) {
                rr4 a = sr4Var.a();
                a.z = i;
                a.A = integer;
                a.H = f;
                sr4 sr4Var2 = new sr4(a);
                int i4 = this.t1;
                List list = this.u1;
                if (list == null) {
                    zt5 zt5Var = bu5.b;
                    list = dh9.e;
                }
                oocVar.g(sr4Var2, this.P0.b, i4, list);
                this.t1 = 2;
            } else {
                return;
            }
        } else {
            float f2 = sr4Var.F;
            gn4 gn4Var = this.h1;
            gn4Var.f = f2;
            gn4Var.a.c();
            gn4Var.b.c();
            gn4Var.c = false;
            gn4Var.d = -9223372036854775807L;
            gn4Var.e = 0;
            gn4Var.c();
        }
        this.T1 = false;
    }

    @Override
    public final boolean n() {
        if (this.K0) {
            ooc oocVar = this.r1;
            if (oocVar == null || oocVar.a()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void n0(long j) {
        super.n0(j);
        if (!this.O1) {
            this.E1--;
        }
    }

    @Override
    public final boolean o() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ws6.o():boolean");
    }

    @Override
    public final void o0() {
        ooc oocVar = this.r1;
        if (oocVar != null) {
            oocVar.i();
            long j = this.S1;
            if (j == -9223372036854775807L) {
                j = this.P0.b;
                this.S1 = j;
            }
            this.r1.h(-j);
        } else {
            this.f1.e(2);
        }
        this.T1 = true;
        R0();
    }

    @Override
    public final void p0(zb3 zb3Var) {
        ByteBuffer byteBuffer;
        int i;
        int i2;
        ByteBuffer byteBuffer2;
        boolean z;
        bo2 bo2Var;
        is6 is6Var = this.j0;
        is6Var.getClass();
        String str = is6Var.b;
        if (str.equals("video/av01") && (byteBuffer2 = zb3Var.c) != null) {
            sr4 sr4Var = this.d0;
            if (sr4Var != null && (bo2Var = sr4Var.L) != null && bo2Var.e > 8) {
                z = true;
            } else {
                z = false;
            }
            if (this.q1 && !byteBuffer2.isReadOnly()) {
                yz0.b(byteBuffer2, false);
            } else if (z && this.o1 && !byteBuffer2.isReadOnly()) {
                yz0.b(byteBuffer2, true);
            }
            w27 w27Var = this.i1;
            if (w27Var != null && zb3Var.isKeyFrame()) {
                int position = byteBuffer2.position();
                int limit = byteBuffer2.limit();
                byteBuffer2.limit(Math.min(limit, position + 500));
                ByteBuffer byteBuffer3 = (ByteBuffer) w27Var.b;
                byteBuffer3.clear();
                byteBuffer3.put(byteBuffer2);
                byteBuffer3.flip();
                byteBuffer2.position(position);
                byteBuffer2.limit(limit);
            }
        } else if (str.equals("video/hevc") && (byteBuffer = zb3Var.c) != null && this.q1 && !byteBuffer.isReadOnly()) {
            ByteBuffer byteBuffer4 = zb3Var.c;
            int position2 = byteBuffer4.position();
            int limit2 = byteBuffer4.limit();
            if (limit2 - position2 >= 4) {
                while (position2 < limit2) {
                    int a = mxe.a(byteBuffer4, position2, limit2);
                    if (a == limit2 || (i = a + 3) >= limit2 || ((i2 = (byteBuffer4.get(i) & 126) >> 1) >= 0 && i2 <= 31)) {
                        break;
                    }
                    if (i2 == 39) {
                        int i3 = a + 5;
                        i = mxe.a(byteBuffer4, i3, limit2);
                        int i4 = 0;
                        while (i3 < i) {
                            int i5 = 0;
                            while (true) {
                                if (i3 >= i) {
                                    break;
                                }
                                int i6 = byteBuffer4.get(i3) & 255;
                                if (i6 == 3 && i4 >= 2) {
                                    i3++;
                                    i4 = 0;
                                } else {
                                    if (i6 == 0) {
                                        i4++;
                                    } else {
                                        i4 = 0;
                                    }
                                    int i7 = i3 + 1;
                                    i5 += i6;
                                    if (i6 != 255) {
                                        if (i5 == 4) {
                                            byteBuffer4.put(i3, (byte) -2);
                                        }
                                        i3 = i7;
                                    } else {
                                        i3 = i7;
                                    }
                                }
                            }
                            if (i3 < i) {
                                int i8 = 0;
                                while (i3 < i) {
                                    int i9 = byteBuffer4.get(i3) & 255;
                                    if (i9 == 3 && i4 >= 2) {
                                        i3++;
                                        i4 = 0;
                                    } else {
                                        if (i9 == 0) {
                                            i4++;
                                        } else {
                                            i4 = 0;
                                        }
                                        i3++;
                                        i8 += i9;
                                        if (i9 != 255) {
                                            break;
                                        }
                                    }
                                }
                                int i10 = 0;
                                while (i10 < i8 && i3 < i) {
                                    int i11 = i3 + 1;
                                    int i12 = byteBuffer4.get(i3) & 255;
                                    if (i12 == 3 && i4 >= 2) {
                                        i10--;
                                    } else if (i12 == 0) {
                                        i4++;
                                        i10++;
                                        i3 = i11;
                                    }
                                    i4 = 0;
                                    i10++;
                                    i3 = i11;
                                }
                            }
                        }
                    }
                    position2 = i;
                }
            }
        }
        this.U1 = 0;
        int U = U(zb3Var);
        if ((Build.VERSION.SDK_INT < 34 || (U & 32) == 0) && !this.O1) {
            this.E1++;
        }
    }

    @Override
    public final void q() {
        qec qecVar = this.c1;
        this.M1 = null;
        R0();
        this.y1 = false;
        this.Q1 = null;
        this.H1 = B0();
        try {
            super.q();
        } finally {
            qecVar.o(this.O0);
            qecVar.x(poc.d);
        }
    }

    @Override
    public final void r(boolean z, boolean z2) {
        boolean z3;
        ooc oocVar;
        this.O0 = new Object();
        ki9 ki9Var = this.d;
        ki9Var.getClass();
        boolean z4 = ki9Var.b;
        if (z4 && this.P1 == 0) {
            z3 = false;
        } else {
            z3 = true;
        }
        g5f.p(z3);
        if (this.O1 != z4) {
            this.O1 = z4;
            t0();
        }
        wb3 wb3Var = this.O0;
        qec qecVar = this.c1;
        Handler handler = (Handler) qecVar.b;
        if (handler != null) {
            handler.post(new doc(qecVar, wb3Var, (byte) 0));
        }
        boolean z5 = this.s1;
        cnc cncVar = this.f1;
        if (!z5) {
            if (this.u1 != null && this.r1 == null) {
                ap3 ap3Var = new ap3(this.a1, cncVar);
                ap3Var.a = true;
                long j = this.j1;
                long j2 = -9223372036854775807L;
                if (j != -9223372036854775807L) {
                    j2 = -j;
                }
                ap3Var.c = j2;
                epb epbVar = this.h;
                epbVar.getClass();
                ap3Var.g = epbVar;
                g5f.p(!ap3Var.b);
                if (((mn8) ap3Var.f) == null) {
                    ap3Var.f = new mn8();
                }
                on8 on8Var = new on8(ap3Var);
                ap3Var.b = true;
                if (1 >= on8Var.p) {
                    on8Var.p = 1;
                }
                SparseArray sparseArray = on8Var.c;
                if (sparseArray.indexOfKey(0) >= 0) {
                    oocVar = (ooc) sparseArray.get(0);
                } else {
                    kn8 kn8Var = new kn8(on8Var, on8Var.a);
                    on8Var.g.add(kn8Var);
                    sparseArray.put(0, kn8Var);
                    oocVar = kn8Var;
                }
                this.r1 = oocVar;
            }
            this.s1 = true;
        }
        ooc oocVar2 = this.r1;
        if (oocVar2 != null) {
            oocVar2.q(new w64(this, (byte) 19));
            anc ancVar = this.R1;
            if (ancVar != null) {
                this.r1.t(ancVar);
            }
            if (this.v1 != null && !this.x1.equals(xua.c)) {
                this.r1.c(this.v1, this.x1);
            }
            this.r1.j(this.A1);
            this.r1.d(this.a0);
            List list = this.u1;
            if (list != null) {
                this.r1.o(list);
            }
            this.t1 = !z2 ? 1 : 0;
            this.S0 = true;
            return;
        }
        epb epbVar2 = this.h;
        epbVar2.getClass();
        cncVar.k = epbVar2;
        cncVar.e(!z2 ? 1 : 0);
    }

    @Override
    public final boolean r0(long j, long j2, es6 es6Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, sr4 sr4Var) {
        boolean z3;
        gn4 gn4Var;
        es6Var.getClass();
        long j4 = j3 - this.P0.c;
        if (this.f1.h != -9223372036854775807L) {
            z3 = true;
        } else {
            z3 = false;
        }
        int i4 = 0;
        int i5 = 0;
        while (true) {
            PriorityQueue priorityQueue = this.l1;
            Long l = (Long) priorityQueue.peek();
            gn4Var = this.h1;
            if (l == null || l.longValue() >= j3) {
                break;
            }
            priorityQueue.poll();
            gn4Var.b(1000 * l.longValue());
            if (l.longValue() >= this.x && !z3) {
                i4++;
            } else {
                i5++;
            }
        }
        Y0(i4, 0);
        this.O0.d += i5;
        gn4Var.b(j3 * 1000);
        ooc oocVar = this.r1;
        if (oocVar != null) {
            if (z && !z2) {
                X0(es6Var, i);
                return true;
            }
            return oocVar.l(j3, new ts6(this, es6Var, i, j4));
        }
        int a = this.f1.a(j3, j, j2, this.P0.b, z, z2, gn4Var.a(), gn4Var.h, this.g1);
        a01 a01Var = this.g1;
        dnc dncVar = this.k1;
        if (dncVar != null && a != 5 && a != 4) {
            dncVar.a(j3, a01Var.a);
        }
        if (a != 0) {
            if (a != 1) {
                if (a != 2) {
                    if (a != 3) {
                        if (a != 4 && a != 5) {
                            xpb.d(String.valueOf(a));
                            return false;
                        }
                        return false;
                    }
                    X0(es6Var, i);
                    Z0(a01Var.a);
                    return true;
                }
                Trace.beginSection("dropVideoBuffer");
                es6Var.d(i);
                Trace.endSection();
                Y0(0, 1);
                Z0(a01Var.a);
                return true;
            }
            long j5 = a01Var.b;
            long j6 = a01Var.a;
            if (j5 == this.K1) {
                X0(es6Var, i);
            } else {
                anc ancVar = this.R1;
                if (ancVar != null) {
                    ancVar.b(j4, j5, sr4Var, this.e0);
                }
                S0(es6Var, i, j5);
            }
            Z0(j6);
            this.K1 = j5;
            return true;
        }
        this.h.getClass();
        long nanoTime = System.nanoTime();
        anc ancVar2 = this.R1;
        if (ancVar2 != null) {
            ancVar2.b(j4, nanoTime, sr4Var, this.e0);
        }
        S0(es6Var, i, nanoTime);
        Z0(a01Var.a);
        return true;
    }

    @Override
    public final void s(long j, boolean z, boolean z2) {
        ooc oocVar = this.r1;
        if (oocVar != null && !z) {
            oocVar.n(true);
        }
        if (z2) {
            this.G1 = j;
        }
        super.s(j, z, z2);
        ooc oocVar2 = this.r1;
        cnc cncVar = this.f1;
        if (oocVar2 == null) {
            cncVar.b.b();
            cncVar.f = -9223372036854775807L;
            cncVar.e = Math.min(cncVar.e, 1);
            cncVar.h = -9223372036854775807L;
            cncVar.m = false;
        }
        dnc dncVar = this.k1;
        if (dncVar != null) {
            dncVar.b();
        }
        if (z) {
            ooc oocVar3 = this.r1;
            if (oocVar3 != null) {
                oocVar3.r(false);
            } else {
                cncVar.c(false);
            }
        }
        R0();
        this.D1 = 0;
    }

    @Override
    public final void t() {
        ooc oocVar = this.r1;
        if (oocVar != null && this.b1) {
            oocVar.release();
        }
    }

    @Override
    public final void u0() {
        ooc oocVar = this.r1;
        if (oocVar != null) {
            oocVar.i();
        } else {
            long j = this.P0.h;
        }
    }

    @Override
    public final void v() {
        try {
            this.x0 = false;
            v0();
            t0();
            ku2.C(this.X, null);
            this.X = null;
        } finally {
            this.s1 = false;
            this.S1 = -9223372036854775807L;
            this.q1 = false;
            um8 um8Var = this.w1;
            if (um8Var != null) {
                um8Var.release();
                this.w1 = null;
            }
        }
    }

    @Override
    public final void w() {
        this.C1 = 0;
        this.h.getClass();
        this.B1 = SystemClock.elapsedRealtime();
        this.I1 = 0L;
        this.J1 = 0;
        ooc oocVar = this.r1;
        if (oocVar != null) {
            oocVar.f();
        } else {
            this.f1.d();
        }
    }

    @Override
    public final void w0() {
        super.w0();
        this.l1.clear();
        this.E1 = 0;
        this.U1 = 0;
        this.H1 = false;
        w27 w27Var = this.i1;
        if (w27Var != null) {
            w27Var.c = null;
            ByteBuffer byteBuffer = (ByteBuffer) w27Var.b;
            byteBuffer.position(byteBuffer.limit());
        }
    }

    @Override
    public final void x() {
        Q0();
        int i = this.J1;
        if (i != 0) {
            long j = this.I1;
            qec qecVar = this.c1;
            Handler handler = (Handler) qecVar.b;
            if (handler != null) {
                handler.post(new coc(qecVar, j, i));
            }
            this.I1 = 0L;
            this.J1 = 0;
        }
        ooc oocVar = this.r1;
        if (oocVar != null) {
            oocVar.e();
        } else {
            cnc cncVar = this.f1;
            cncVar.d = false;
            cncVar.h = -9223372036854775807L;
            hnc hncVar = cncVar.b;
            hncVar.d = false;
            enc encVar = hncVar.c;
            if (encVar != null) {
                encVar.b();
            }
            hncVar.a();
        }
        dnc dncVar = this.k1;
        if (dncVar != null) {
            dncVar.b();
        }
    }

    @Override
    public final void y(sr4[] sr4VarArr, long j, long j2, b57 b57Var) {
        super.y(sr4VarArr, j, j2, b57Var);
        dnc dncVar = this.k1;
        if (dncVar != null) {
            dncVar.b();
        }
    }
}
