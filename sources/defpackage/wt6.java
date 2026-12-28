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
public class wt6 extends lt6 {
    public static final int[] Y1 = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};
    public static boolean Z1;
    public static boolean a2;
    public vua A1;
    public boolean B1;
    public int C1;
    public int D1;
    public long E1;
    public int F1;
    public int G1;
    public int H1;
    public j3a I1;
    public long J1;
    public boolean K1;
    public long L1;
    public int M1;
    public long N1;
    public edf O1;
    public edf P1;
    public int Q1;
    public boolean R1;
    public int S1;
    public vt6 T1;
    public kaf U1;
    public long V1;
    public boolean W1;
    public int X1;
    public final Context d1;
    public final boolean e1;
    public final cj9 f1;
    public final byte g1;
    public final boolean h1;
    public final vaf i1;
    public final h01 j1;
    public final ro4 k1;
    public final fj2 l1;
    public final long m1;
    public final waf n1;
    public final PriorityQueue o1;
    public qe0 p1;
    public boolean q1;
    public boolean r1;
    public boolean s1;
    public boolean t1;
    public ddf u1;
    public boolean v1;
    public int w1;
    public List x1;
    public Surface y1;
    public on8 z1;

    public wt6(defpackage.ut6 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wt6.<init>(ut6):void");
    }

    public static boolean J0(java.lang.String r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wt6.J0(java.lang.String):boolean");
    }

    public static int K0(defpackage.it6 r11, defpackage.dt4 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wt6.K0(it6, dt4):int");
    }

    public static List L0(Context context, dt4 dt4Var, boolean z, boolean z2) {
        List e;
        String str = dt4Var.t;
        if (str == null) {
            xr4 xr4Var = dv5.b;
            return oh9.e;
        }
        if (Build.VERSION.SDK_INT >= 26 && "video/dolby-vision".equals(str) && !hx5.b(context)) {
            String c = rt6.c(dt4Var);
            if (c == null) {
                xr4 xr4Var2 = dv5.b;
                e = oh9.e;
            } else {
                e = rt6.e(c, z, z2);
            }
            if (!e.isEmpty()) {
                return e;
            }
        }
        return rt6.g(dt4Var, z, z2);
    }

    public static int M0(it6 it6Var, dt4 dt4Var) {
        int i = dt4Var.u;
        List list = dt4Var.w;
        if (i != -1) {
            int size = list.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                i2 += ((byte[]) list.get(i3)).length;
            }
            return dt4Var.u + i2;
        }
        return K0(it6Var, dt4Var);
    }

    @Override
    public final boolean A0(defpackage.wb3 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wt6.A0(wb3):boolean");
    }

    @Override
    public final void B(long j, long j2) {
        ddf ddfVar = this.u1;
        if (ddfVar != null) {
            try {
                ddfVar.q(j, j2);
            } catch (cdf e) {
                throw e(e, e.a, false, 7001);
            }
        }
        super.B(j, j2);
    }

    @Override
    public final boolean B0() {
        boolean z;
        if (this.H0) {
            dt4 dt4Var = this.g0;
            long j = this.L;
            if (j != -9223372036854775807L) {
                if (this.X0 + 1 + j <= Long.MAX_VALUE - (this.S0.c + j)) {
                    z = false;
                    if (this.I1 != null || this.K1 || this.R1 || ((dt4Var != null && dt4Var.v > 0) || z || this.S0.h != -9223372036854775807L)) {
                        return true;
                    }
                }
            }
            z = true;
            if (this.I1 != null) {
            }
            return true;
        }
        return false;
    }

    @Override
    public final boolean C0(it6 it6Var) {
        return O0(it6Var);
    }

    @Override
    public final boolean D0() {
        it6 it6Var = this.m0;
        if (this.u1 != null && it6Var != null) {
            String str = it6Var.a;
            if (str.equals("c2.mtk.avc.decoder") || str.equals("c2.mtk.hevc.decoder") || str.equals("c2.mtk.vp9.decoder")) {
                return true;
            }
        }
        return super.D0();
    }

    @Override
    public final void E(float f, float f2) {
        super.E(f, f2);
        ddf ddfVar = this.u1;
        if (ddfVar != null) {
            ddfVar.e(f);
        } else {
            this.i1.g(f);
        }
        waf wafVar = this.n1;
        if (wafVar != null) {
            wafVar.c(f);
        }
    }

    @Override
    public final int F0(dt4 dt4Var) {
        boolean z;
        boolean z2;
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = 0;
        if (!sm7.m(dt4Var.t)) {
            return g59.b(0, 0, 0, 0);
        }
        if (dt4Var.x != null) {
            z = true;
        } else {
            z = false;
        }
        Context context = this.d1;
        List L0 = L0(context, dt4Var, z, false);
        if (z && L0.isEmpty()) {
            L0 = L0(context, dt4Var, false, false);
        }
        if (L0.isEmpty()) {
            return g59.b(1, 0, 0, 0);
        }
        int i6 = dt4Var.X;
        if (i6 != 0 && i6 != 2) {
            return g59.b(2, 0, 0, 0);
        }
        it6 it6Var = (it6) L0.get(0);
        boolean e = it6Var.e(context, dt4Var);
        if (!e) {
            for (int i7 = 1; i7 < L0.size(); i7++) {
                it6 it6Var2 = (it6) L0.get(i7);
                if (it6Var2.e(context, dt4Var)) {
                    z2 = false;
                    e = true;
                    it6Var = it6Var2;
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
        if (it6Var.f(dt4Var)) {
            i2 = 16;
        } else {
            i2 = 8;
        }
        if (it6Var.g) {
            i3 = 64;
        } else {
            i3 = 0;
        }
        if (z2) {
            i4 = 128;
        } else {
            i4 = 0;
        }
        if (Build.VERSION.SDK_INT >= 26 && "video/dolby-vision".equals(dt4Var.t) && !hx5.b(context)) {
            i4 = 256;
        }
        if (e) {
            List L02 = L0(context, dt4Var, z, true);
            if (!L02.isEmpty()) {
                HashMap hashMap = rt6.a;
                ArrayList arrayList = new ArrayList(L02);
                Collections.sort(arrayList, new a11(new mt6(context, dt4Var, (byte) 0), (byte) 7));
                it6 it6Var3 = (it6) arrayList.get(0);
                if (it6Var3.e(context, dt4Var) && it6Var3.f(dt4Var)) {
                    i5 = 32;
                }
            }
        }
        return i | i2 | i5 | i3 | i4;
    }

    @Override
    public final boolean I(long j) {
        if (this.K0 == -9223372036854775807L || j < this.J1) {
            return false;
        }
        long j2 = this.T0;
        if (j2 != -9223372036854775807L && j <= j2) {
            return false;
        }
        return true;
    }

    @Override
    public final ac3 M(it6 it6Var, dt4 dt4Var, dt4 dt4Var2, boolean z) {
        byte b;
        int i;
        ac3 b2 = it6Var.b(dt4Var, dt4Var2);
        float f = dt4Var.F;
        float f2 = dt4Var2.F;
        int i2 = b2.e;
        qe0 qe0Var = this.p1;
        qe0Var.getClass();
        if (dt4Var2.A > qe0Var.a || dt4Var2.B > qe0Var.b) {
            i2 |= 256;
        }
        if (M0(it6Var, dt4Var2) > qe0Var.c) {
            i2 |= 64;
        }
        if (this.D1 != Integer.MIN_VALUE && (i = Build.VERSION.SDK_INT) < 31 && ((i != 30 || Build.MODEL.startsWith("MiTV")) && f != -1.0f && f2 != -1.0f && (!it6Var.f || !z))) {
            float max = Math.max(f2, f) / Math.min(f2, f);
            if (Math.abs(max - Math.round(max)) > 0.01f) {
                i2 |= 65536;
            }
        }
        int i3 = i2;
        String str = it6Var.a;
        if (i3 != 0) {
            b = 0;
        } else {
            b = b2.d;
        }
        return new ac3(str, dt4Var, dt4Var2, b, i3);
    }

    @Override
    public final ht6 N(IllegalStateException illegalStateException, it6 it6Var) {
        Surface surface = this.y1;
        ht6 ht6Var = new ht6(illegalStateException, it6Var);
        System.identityHashCode(surface);
        if (surface != null) {
            surface.isValid();
        }
        return ht6Var;
    }

    public final android.view.Surface N0(defpackage.it6 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wt6.N0(it6):android.view.Surface");
    }

    public final boolean O0(it6 it6Var) {
        if (this.u1 == null) {
            Surface surface = this.y1;
            if ((surface == null || !surface.isValid()) && !V0(it6Var) && !W0(it6Var)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final boolean P0(wb3 wb3Var) {
        if (!k() && !wb3Var.isLastSample()) {
            long j = this.L;
            if (j != -9223372036854775807L && j - (wb3Var.e - this.S0.c) > 100000) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void Q0() {
        if (this.F1 > 0) {
            this.h.getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j = elapsedRealtime - this.E1;
            int i = this.F1;
            cj9 cj9Var = this.f1;
            Handler handler = (Handler) cj9Var.b;
            if (handler != null) {
                handler.post(new mcf(cj9Var, i, j));
            }
            this.F1 = 0;
            this.E1 = elapsedRealtime;
        }
    }

    public final void R0() {
        et6 et6Var;
        if (this.R1 && (et6Var = this.f0) != null) {
            this.T1 = new vt6(this, et6Var);
            if (Build.VERSION.SDK_INT >= 33) {
                Bundle bundle = new Bundle();
                bundle.putInt("tunnel-peek", 1);
                et6Var.setParameters(bundle);
            }
        }
    }

    public final void S0(et6 et6Var, int i, long j) {
        Surface surface;
        Trace.beginSection("releaseOutputBuffer");
        et6Var.i(i, j);
        Trace.endSection();
        this.R0.e++;
        boolean z = false;
        this.G1 = 0;
        if (this.u1 == null) {
            edf edfVar = this.O1;
            boolean equals = edfVar.equals(edf.d);
            cj9 cj9Var = this.f1;
            if (!equals && !edfVar.equals(this.P1)) {
                this.P1 = edfVar;
                cj9Var.N0(edfVar);
            }
            vaf vafVar = this.i1;
            if (vafVar.e != 3) {
                z = true;
            }
            vafVar.e = 3;
            vafVar.k.getClass();
            vafVar.g = t7f.X(SystemClock.elapsedRealtime());
            if (z && (surface = this.y1) != null) {
                cj9Var.M0(surface);
                this.B1 = true;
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
        Surface surface2 = this.y1;
        cj9 cj9Var = this.f1;
        if (surface2 != surface) {
            this.y1 = surface;
            ddf ddfVar = this.u1;
            vaf vafVar = this.i1;
            if (ddfVar == null) {
                vafVar.f(surface);
            }
            boolean z = false;
            this.B1 = false;
            byte b = this.n;
            et6 et6Var = this.f0;
            if (et6Var != null) {
                if (this.u1 == null) {
                    it6 it6Var = this.m0;
                    it6Var.getClass();
                    if (O0(it6Var) && !this.q1) {
                        Surface N0 = N0(it6Var);
                        if (N0 != null) {
                            try {
                                et6Var.n(N0);
                            } catch (Throwable th) {
                                th.printStackTrace();
                                throw new IllegalArgumentException(th);
                            }
                        } else if (Build.VERSION.SDK_INT >= 35) {
                            et6Var.g();
                        } else {
                            vce.a();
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
                edf edfVar = this.P1;
                if (edfVar != null) {
                    cj9Var.N0(edfVar);
                }
            } else {
                this.P1 = null;
                ddf ddfVar2 = this.u1;
                if (ddfVar2 != null) {
                    ddfVar2.m();
                }
            }
            if (b == 2) {
                ddf ddfVar3 = this.u1;
                if (ddfVar3 != null) {
                    ddfVar3.r(z);
                } else {
                    vafVar.c(z);
                }
            }
            R0();
        } else if (surface != null) {
            edf edfVar2 = this.P1;
            if (edfVar2 != null) {
                cj9Var.N0(edfVar2);
            }
            Surface surface3 = this.y1;
            if (surface3 != null && this.B1) {
                cj9Var.M0(surface3);
            }
        }
    }

    @Override
    public final int U(wb3 wb3Var) {
        if (Build.VERSION.SDK_INT >= 34) {
            if ((this.I1 != null || this.R1) && wb3Var.e < this.x && !P0(wb3Var)) {
                return 32;
            }
            return 0;
        }
        return 0;
    }

    public final boolean U0(long j, long j2, boolean z, boolean z2) {
        int F;
        boolean z3;
        if (this.u1 != null && this.e1) {
            j2 -= -this.V1;
        }
        if (j >= -500000 || z || (F = F(j2)) == 0) {
            return false;
        }
        this.J1 = j2;
        if (this.i1.h != -9223372036854775807L) {
            z3 = true;
        } else {
            z3 = false;
        }
        PriorityQueue priorityQueue = this.o1;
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
        tb3 tb3Var = this.R0;
        if (z2) {
            int i3 = tb3Var.d + F;
            tb3Var.f += this.H1;
            tb3Var.d = i3 + i + i2;
        } else {
            tb3Var.j++;
            Y0(F + i, this.H1);
            this.R0.d += i2;
        }
        if (S()) {
            d0();
        }
        ddf ddfVar = this.u1;
        if (ddfVar != null) {
            ddfVar.o(false);
        }
        return true;
    }

    @Override
    public final float V(float f, dt4 dt4Var, dt4[] dt4VarArr) {
        float f2;
        it6 it6Var;
        float f3 = -1.0f;
        for (dt4 dt4Var2 : dt4VarArr) {
            float f4 = dt4Var2.F;
            if (f4 != -1.0f) {
                f3 = Math.max(f3, f4);
            }
        }
        if (f3 == -1.0f && this.f0 != null) {
            ro4 ro4Var = this.k1;
            if (ro4Var.a() != -9223372036854775807L) {
                f3 = 1.0E9f / ((float) ro4Var.a());
            }
        }
        if (f3 == -1.0f) {
            f2 = -1.0f;
        } else {
            f2 = f3 * f;
        }
        if (this.I1 != null && (it6Var = this.m0) != null) {
            int i = dt4Var.A;
            int i2 = dt4Var.B;
            float f5 = -3.4028235E38f;
            if (it6Var.i) {
                float f6 = it6Var.l;
                if (f6 != -3.4028235E38f && it6Var.j == i && it6Var.k == i2) {
                    f5 = f6;
                } else {
                    f5 = 1024.0f;
                    if (!it6Var.g(i, i2, 1024.0d)) {
                        float f7 = 0.0f;
                        while (true) {
                            float f8 = f5 - f7;
                            if (Math.abs(f8) <= 5.0f) {
                                break;
                            }
                            float f9 = (f8 / 2.0f) + f7;
                            if (it6Var.g(i, i2, f9)) {
                                f7 = f9;
                            } else {
                                f5 = f9;
                            }
                        }
                        f5 = f7;
                    }
                    it6Var.l = f5;
                    it6Var.j = i;
                    it6Var.k = i2;
                }
            }
            if (f2 != -1.0f) {
                return Math.max(f2, f5);
            }
            return f5;
        }
        return f2;
    }

    public boolean V0(it6 it6Var) {
        if (Build.VERSION.SDK_INT >= 35 && it6Var.h) {
            return true;
        }
        return false;
    }

    @Override
    public final ArrayList W(dt4 dt4Var, boolean z) {
        boolean z2 = this.R1;
        Context context = this.d1;
        List L0 = L0(context, dt4Var, z, z2);
        HashMap hashMap = rt6.a;
        ArrayList arrayList = new ArrayList(L0);
        Collections.sort(arrayList, new a11(new mt6(context, dt4Var, (byte) 0), (byte) 7));
        return arrayList;
    }

    public boolean W0(it6 it6Var) {
        if (!this.R1 && !J0(it6Var.a)) {
            if (!it6Var.f || on8.b(this.d1)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void X0(et6 et6Var, int i) {
        Trace.beginSection("skipVideoBuffer");
        et6Var.f(i);
        Trace.endSection();
        this.R0.f++;
    }

    public final void Y0(int i, int i2) {
        tb3 tb3Var = this.R0;
        tb3Var.h += i;
        int i3 = i + i2;
        tb3Var.g += i3;
        this.F1 += i3;
        int i4 = this.G1 + i3;
        this.G1 = i4;
        tb3Var.i = Math.max(i4, tb3Var.i);
        byte b = this.g1;
        if (b > 0 && this.F1 >= b) {
            Q0();
        }
    }

    @Override
    public final defpackage.qq Z(defpackage.it6 r25, defpackage.dt4 r26, android.media.MediaCrypto r27, float r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wt6.Z(it6, dt4, android.media.MediaCrypto, float):qq");
    }

    public final void Z0(long j) {
        tb3 tb3Var = this.R0;
        tb3Var.k += j;
        tb3Var.l++;
        this.L1 += j;
        this.M1++;
    }

    @Override
    public final void a0(wb3 wb3Var) {
        ByteBuffer byteBuffer = wb3Var.f;
        if (byteBuffer != null && byteBuffer.remaining() >= 7) {
            byte b = byteBuffer.get();
            short s = byteBuffer.getShort();
            short s2 = byteBuffer.getShort();
            byte b2 = byteBuffer.get();
            byte b3 = byteBuffer.get();
            boolean z = false;
            byteBuffer.position(0);
            if (b == -75 && s == 60 && s2 == 1 && b2 == 4 && (b3 == 0 || b3 == 1)) {
                if (this.s1) {
                    byte[] bArr = new byte[byteBuffer.remaining()];
                    byteBuffer.get(bArr);
                    byteBuffer.position(0);
                    et6 et6Var = this.f0;
                    et6Var.getClass();
                    Bundle bundle = new Bundle();
                    bundle.putByteArray("hdr10-plus-info", bArr);
                    et6Var.setParameters(bundle);
                }
            } else if (Build.VERSION.SDK_INT >= 37) {
                byte[] bArr2 = lm2.a;
                int remaining = byteBuffer.remaining();
                byte[] bArr3 = lm2.d;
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
                    this.t1 = z;
                    if (z) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putByteArray("hdr-st2094-50-info", bArr4);
                        et6 et6Var2 = this.f0;
                        et6Var2.getClass();
                        et6Var2.setParameters(bundle2);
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
                                            this.Q1 = ((Integer) obj).intValue();
                                            et6 et6Var = this.f0;
                                            if (et6Var != null && Build.VERSION.SDK_INT >= 35) {
                                                Bundle bundle = new Bundle();
                                                bundle.putInt("importance", Math.max(0, -this.Q1));
                                                et6Var.setParameters(bundle);
                                                return;
                                            }
                                            return;
                                        case 17:
                                            Surface surface = this.y1;
                                            T0(null);
                                            obj.getClass();
                                            ((wt6) obj).d(1, surface);
                                            return;
                                        case 18:
                                            if (this.I1 != null) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            j3a j3aVar = (j3a) obj;
                                            this.I1 = j3aVar;
                                            if (j3aVar == null) {
                                                z2 = false;
                                            }
                                            if (z != z2) {
                                                G0(this.g0);
                                                return;
                                            }
                                            return;
                                        default:
                                            super.d(i, obj);
                                            return;
                                    }
                                }
                                obj.getClass();
                                vua vuaVar = (vua) obj;
                                if (vuaVar.a != 0 && vuaVar.b != 0) {
                                    this.A1 = vuaVar;
                                    ddf ddfVar = this.u1;
                                    if (ddfVar != null) {
                                        Surface surface2 = this.y1;
                                        surface2.getClass();
                                        ddfVar.f(surface2, vuaVar);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            obj.getClass();
                            List list = (List) obj;
                            if (list.equals(uaf.a)) {
                                ddf ddfVar2 = this.u1;
                                if (ddfVar2 != null && ddfVar2.u()) {
                                    this.u1.d();
                                    return;
                                }
                                return;
                            }
                            this.x1 = list;
                            ddf ddfVar3 = this.u1;
                            if (ddfVar3 != null) {
                                ddfVar3.p(list);
                                return;
                            }
                            return;
                        }
                        obj.getClass();
                        int intValue = ((Integer) obj).intValue();
                        this.D1 = intValue;
                        ddf ddfVar4 = this.u1;
                        if (ddfVar4 != null) {
                            ddfVar4.l(intValue);
                            return;
                        }
                        abf abfVar = this.i1.b;
                        if (abfVar.i != intValue) {
                            abfVar.i = intValue;
                            abfVar.c(true);
                            return;
                        }
                        return;
                    }
                    obj.getClass();
                    int intValue2 = ((Integer) obj).intValue();
                    this.C1 = intValue2;
                    et6 et6Var2 = this.f0;
                    if (et6Var2 != null) {
                        et6Var2.m(intValue2);
                        return;
                    }
                    return;
                }
                obj.getClass();
                int intValue3 = ((Integer) obj).intValue();
                if (this.S1 != intValue3) {
                    this.S1 = intValue3;
                    if (this.R1) {
                        t0();
                        return;
                    }
                    return;
                }
                return;
            }
            obj.getClass();
            kaf kafVar = (kaf) obj;
            this.U1 = kafVar;
            ddf ddfVar5 = this.u1;
            if (ddfVar5 != null) {
                ddfVar5.t(kafVar);
                return;
            }
            return;
        }
        T0(obj);
    }

    @Override
    public final void f() {
        ddf ddfVar = this.u1;
        if (ddfVar != null) {
            int i = this.w1;
            if (i != 0 && i != 1) {
                ddfVar.w();
                return;
            } else {
                this.w1 = 0;
                return;
            }
        }
        vaf vafVar = this.i1;
        if (vafVar.e == 0) {
            vafVar.e = 1;
        }
    }

    @Override
    public final boolean f0(dt4 dt4Var) {
        ddf ddfVar = this.u1;
        if (ddfVar != null && !ddfVar.u()) {
            try {
                return this.u1.n(dt4Var);
            } catch (cdf e) {
                throw this.e(e, dt4Var, false, 7000);
            }
        }
        return true;
    }

    @Override
    public final void g0(Exception exc) {
        cdg.e("MediaCodecVideoRenderer", "Video codec error", exc);
        cj9 cj9Var = this.f1;
        Handler handler = (Handler) cj9Var.b;
        if (handler != null) {
            handler.post(new g7f(cj9Var, exc, (byte) 15));
        }
    }

    @Override
    public final void h0(long j, long j2, String str) {
        String str2;
        boolean z;
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        cj9 cj9Var = this.f1;
        Handler handler = (Handler) cj9Var.b;
        if (handler != null) {
            str2 = str;
            handler.post(new p50(cj9Var, str2, j, j2, (byte) 17));
        } else {
            str2 = str;
        }
        this.q1 = J0(str2);
        it6 it6Var = this.m0;
        it6Var.getClass();
        boolean z2 = false;
        if (Build.VERSION.SDK_INT >= 29 && "video/x-vnd.on2.vp9".equals(it6Var.b)) {
            MediaCodecInfo.CodecCapabilities codecCapabilities = it6Var.d;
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
        this.s1 = z;
        if (Build.VERSION.SDK_INT < 37) {
            it6 it6Var2 = this.m0;
            it6Var2.getClass();
            if (it6Var2.b.equals("video/av01")) {
                z2 = true;
            }
        }
        this.r1 = z2;
        R0();
    }

    @Override
    public final String i() {
        return "MediaCodecVideoRenderer";
    }

    @Override
    public final void i0(jm2 jm2Var) {
        cj9 cj9Var = this.f1;
        Handler handler = (Handler) cj9Var.b;
        if (handler != null) {
            handler.post(new g7f(cj9Var, jm2Var, (byte) 13));
        }
    }

    @Override
    public final void j0(String str) {
        cj9 cj9Var = this.f1;
        Handler handler = (Handler) cj9Var.b;
        if (handler != null) {
            handler.post(new g7f((Object) cj9Var, str, (byte) 16));
        }
    }

    @Override
    public final ac3 k0(dy3 dy3Var) {
        ac3 k0 = super.k0(dy3Var);
        this.t1 = false;
        dt4 dt4Var = (dt4) dy3Var.c;
        dt4Var.getClass();
        cj9 cj9Var = this.f1;
        Handler handler = (Handler) cj9Var.b;
        if (handler != null) {
            handler.post(new ocf(cj9Var, dt4Var, k0, (byte) 0));
        }
        waf wafVar = this.n1;
        if (wafVar != null) {
            wafVar.b();
        }
        return k0;
    }

    @Override
    public final boolean l() {
        if (this.N0) {
            ddf ddfVar = this.u1;
            if (ddfVar == null || ddfVar.c()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void l0(dt4 dt4Var, MediaFormat mediaFormat) {
        int integer;
        int i;
        et6 et6Var = this.f0;
        if (et6Var != null) {
            et6Var.m(this.C1);
        }
        if (this.R1) {
            i = dt4Var.A;
            integer = dt4Var.B;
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
        float f = dt4Var.I;
        int i2 = dt4Var.G;
        if (i2 == 90 || i2 == 270) {
            f = 1.0f / f;
            int i3 = integer;
            integer = i;
            i = i3;
        }
        this.O1 = new edf(f, i, integer);
        ddf ddfVar = this.u1;
        if (ddfVar != null && this.W1) {
            if (i > 0 && integer > 0) {
                ct4 a = dt4Var.a();
                a.z = i;
                a.A = integer;
                a.H = f;
                dt4 dt4Var2 = new dt4(a);
                int i4 = this.w1;
                List list = this.x1;
                if (list == null) {
                    xr4 xr4Var = dv5.b;
                    list = oh9.e;
                }
                ddfVar.v(i4, this.S0.b, dt4Var2, list);
                this.w1 = 2;
            } else {
                return;
            }
        } else {
            float f2 = dt4Var.F;
            ro4 ro4Var = this.k1;
            ro4Var.f = f2;
            ro4Var.a.c();
            ro4Var.b.c();
            ro4Var.c = false;
            ro4Var.d = -9223372036854775807L;
            ro4Var.e = 0;
            ro4Var.c();
        }
        this.W1 = false;
    }

    @Override
    public final boolean m() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wt6.m():boolean");
    }

    @Override
    public final void n0(long j) {
        super.n0(j);
        if (!this.R1) {
            this.H1--;
        }
    }

    @Override
    public final void o0() {
        ddf ddfVar = this.u1;
        if (ddfVar != null) {
            ddfVar.b();
            long j = this.V1;
            if (j == -9223372036854775807L) {
                j = this.S0.b;
                this.V1 = j;
            }
            this.u1.k(-j);
        } else {
            this.i1.e(2);
        }
        this.W1 = true;
        R0();
    }

    @Override
    public final void p() {
        cj9 cj9Var = this.f1;
        this.P1 = null;
        R0();
        this.B1 = false;
        this.T1 = null;
        this.K1 = B0();
        try {
            super.p();
        } finally {
            cj9Var.u0(this.R0);
            cj9Var.N0(edf.d);
        }
    }

    @Override
    public final void p0(wb3 wb3Var) {
        ByteBuffer byteBuffer;
        int i;
        int i2;
        ByteBuffer byteBuffer2;
        boolean z;
        wn2 wn2Var;
        it6 it6Var = this.m0;
        it6Var.getClass();
        String str = it6Var.b;
        if (str.equals("video/av01") && (byteBuffer2 = wb3Var.c) != null) {
            dt4 dt4Var = this.g0;
            if (dt4Var != null && (wn2Var = dt4Var.L) != null && wn2Var.e > 8) {
                z = true;
            } else {
                z = false;
            }
            if (this.t1 && !byteBuffer2.isReadOnly()) {
                f01.b(byteBuffer2, false);
            } else if (z && this.r1 && !byteBuffer2.isReadOnly()) {
                f01.b(byteBuffer2, true);
            }
            fj2 fj2Var = this.l1;
            if (fj2Var != null && wb3Var.isKeyFrame()) {
                int position = byteBuffer2.position();
                int limit = byteBuffer2.limit();
                byteBuffer2.limit(Math.min(limit, position + 500));
                ByteBuffer byteBuffer3 = (ByteBuffer) fj2Var.b;
                byteBuffer3.clear();
                byteBuffer3.put(byteBuffer2);
                byteBuffer3.flip();
                byteBuffer2.position(position);
                byteBuffer2.limit(limit);
            }
        } else if (str.equals("video/hevc") && (byteBuffer = wb3Var.c) != null && this.t1 && !byteBuffer.isReadOnly()) {
            ByteBuffer byteBuffer4 = wb3Var.c;
            int position2 = byteBuffer4.position();
            int limit2 = byteBuffer4.limit();
            if (limit2 - position2 >= 4) {
                while (position2 < limit2) {
                    int a = enh.a(byteBuffer4, position2, limit2);
                    if (a == limit2 || (i = a + 3) >= limit2 || ((i2 = (byteBuffer4.get(i) & 126) >> 1) >= 0 && i2 <= 31)) {
                        break;
                    }
                    if (i2 == 39) {
                        int i3 = a + 5;
                        i = enh.a(byteBuffer4, i3, limit2);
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
        this.X1 = 0;
        int U = U(wb3Var);
        if ((Build.VERSION.SDK_INT < 34 || (U & 32) == 0) && !this.R1) {
            this.H1++;
        }
    }

    @Override
    public final void q(boolean z, boolean z2) {
        boolean z3;
        ddf ddfVar;
        this.R0 = new Object();
        vi9 vi9Var = this.d;
        vi9Var.getClass();
        boolean z4 = vi9Var.b;
        if (z4 && this.S1 == 0) {
            z3 = false;
        } else {
            z3 = true;
        }
        evh.q(z3);
        if (this.R1 != z4) {
            this.R1 = z4;
            t0();
        }
        tb3 tb3Var = this.R0;
        cj9 cj9Var = this.f1;
        Handler handler = (Handler) cj9Var.b;
        if (handler != null) {
            handler.post(new ncf(cj9Var, tb3Var, (byte) 0));
        }
        boolean z5 = this.v1;
        vaf vafVar = this.i1;
        if (!z5) {
            if (this.x1 != null && this.u1 == null) {
                cq3 cq3Var = new cq3(this.d1, vafVar);
                cq3Var.a = true;
                long j = this.m1;
                long j2 = -9223372036854775807L;
                if (j != -9223372036854775807L) {
                    j2 = -j;
                }
                cq3Var.c = j2;
                apb apbVar = this.h;
                apbVar.getClass();
                cq3Var.g = apbVar;
                evh.q(!cq3Var.b);
                if (((wp7) cq3Var.f) == null) {
                    cq3Var.f = new wp7();
                }
                jo8 jo8Var = new jo8(cq3Var);
                cq3Var.b = true;
                if (1 >= jo8Var.z) {
                    jo8Var.z = 1;
                }
                SparseArray sparseArray = jo8Var.c;
                if (t7f.l(sparseArray, 0)) {
                    ddfVar = (ddf) sparseArray.get(0);
                } else {
                    go8 go8Var = new go8(jo8Var, jo8Var.a);
                    jo8Var.h.add(go8Var);
                    sparseArray.put(0, go8Var);
                    ddfVar = go8Var;
                }
                this.u1 = ddfVar;
            }
            this.v1 = true;
        }
        ddf ddfVar2 = this.u1;
        if (ddfVar2 != null) {
            ddfVar2.i(new mk4(this));
            kaf kafVar = this.U1;
            if (kafVar != null) {
                this.u1.t(kafVar);
            }
            if (this.y1 != null && !this.A1.equals(vua.c)) {
                this.u1.f(this.y1, this.A1);
            }
            this.u1.l(this.D1);
            this.u1.e(this.d0);
            List list = this.x1;
            if (list != null) {
                this.u1.p(list);
            }
            this.w1 = !z2 ? 1 : 0;
            this.V0 = true;
            return;
        }
        apb apbVar2 = this.h;
        apbVar2.getClass();
        vafVar.k = apbVar2;
        vafVar.e(!z2 ? 1 : 0);
    }

    @Override
    public final void r(long j, boolean z, boolean z2) {
        ddf ddfVar = this.u1;
        if (ddfVar != null && !z) {
            ddfVar.o(true);
        }
        if (z2) {
            this.J1 = j;
        }
        super.r(j, z, z2);
        ddf ddfVar2 = this.u1;
        vaf vafVar = this.i1;
        if (ddfVar2 == null) {
            vafVar.b.b();
            vafVar.f = -9223372036854775807L;
            vafVar.e = Math.min(vafVar.e, 1);
            vafVar.h = -9223372036854775807L;
            vafVar.m = false;
        }
        waf wafVar = this.n1;
        if (wafVar != null) {
            wafVar.b();
        }
        if (z) {
            ddf ddfVar3 = this.u1;
            if (ddfVar3 != null) {
                ddfVar3.r(false);
            } else {
                vafVar.c(false);
            }
        }
        R0();
        this.G1 = 0;
    }

    @Override
    public final boolean r0(long j, long j2, et6 et6Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, dt4 dt4Var) {
        boolean z3;
        ro4 ro4Var;
        et6Var.getClass();
        long j4 = j3 - this.S0.c;
        if (this.i1.h != -9223372036854775807L) {
            z3 = true;
        } else {
            z3 = false;
        }
        int i4 = 0;
        int i5 = 0;
        while (true) {
            PriorityQueue priorityQueue = this.o1;
            Long l = (Long) priorityQueue.peek();
            ro4Var = this.k1;
            if (l == null || l.longValue() >= j3) {
                break;
            }
            priorityQueue.poll();
            ro4Var.b(1000 * l.longValue());
            if (l.longValue() >= this.x && !z3) {
                i4++;
            } else {
                i5++;
            }
        }
        Y0(i4, 0);
        this.R0.d += i5;
        ro4Var.b(j3 * 1000);
        ddf ddfVar = this.u1;
        if (ddfVar != null) {
            if (z && !z2) {
                X0(et6Var, i);
                return true;
            }
            return ddfVar.g(j3, new tt6(this, et6Var, i, j4));
        }
        int a = this.i1.a(j3, j, j2, this.S0.b, z, z2, ro4Var.a(), ro4Var.h, this.j1);
        h01 h01Var = this.j1;
        waf wafVar = this.n1;
        if (wafVar != null && a != 5 && a != 4) {
            wafVar.a(j3, h01Var.a);
        }
        if (a != 0) {
            if (a != 1) {
                if (a != 2) {
                    if (a != 3) {
                        if (a != 4 && a != 5) {
                            vce.b(String.valueOf(a));
                            return false;
                        }
                        return false;
                    }
                    X0(et6Var, i);
                    Z0(h01Var.a);
                    return true;
                }
                Trace.beginSection("dropVideoBuffer");
                et6Var.f(i);
                Trace.endSection();
                Y0(0, 1);
                Z0(h01Var.a);
                return true;
            }
            long j5 = h01Var.b;
            long j6 = h01Var.a;
            if (j5 == this.N1) {
                X0(et6Var, i);
            } else {
                kaf kafVar = this.U1;
                if (kafVar != null) {
                    kafVar.a(j4, j5, dt4Var, this.h0);
                }
                S0(et6Var, i, j5);
            }
            Z0(j6);
            this.N1 = j5;
            return true;
        }
        this.h.getClass();
        long nanoTime = System.nanoTime();
        kaf kafVar2 = this.U1;
        if (kafVar2 != null) {
            kafVar2.a(j4, nanoTime, dt4Var, this.h0);
        }
        S0(et6Var, i, nanoTime);
        Z0(h01Var.a);
        return true;
    }

    @Override
    public final void t() {
        ddf ddfVar = this.u1;
        if (ddfVar != null && this.e1) {
            ddfVar.release();
        }
    }

    @Override
    public final void u0() {
        ddf ddfVar = this.u1;
        if (ddfVar != null) {
            ddfVar.b();
        } else {
            long j = this.S0.h;
        }
    }

    @Override
    public final void v() {
        try {
            this.A0 = false;
            v0();
            t0();
            du2.D(this.a0, null);
            this.a0 = null;
        } finally {
            this.v1 = false;
            this.V1 = -9223372036854775807L;
            this.t1 = false;
            on8 on8Var = this.z1;
            if (on8Var != null) {
                on8Var.release();
                this.z1 = null;
            }
        }
    }

    @Override
    public final void w() {
        this.F1 = 0;
        this.h.getClass();
        this.E1 = SystemClock.elapsedRealtime();
        this.L1 = 0L;
        this.M1 = 0;
        ddf ddfVar = this.u1;
        if (ddfVar != null) {
            ddfVar.j();
        } else {
            this.i1.d();
        }
    }

    @Override
    public final void w0() {
        super.w0();
        this.o1.clear();
        this.H1 = 0;
        this.X1 = 0;
        this.K1 = false;
        fj2 fj2Var = this.l1;
        if (fj2Var != null) {
            fj2Var.c = null;
            ByteBuffer byteBuffer = (ByteBuffer) fj2Var.b;
            byteBuffer.position(byteBuffer.limit());
        }
    }

    @Override
    public final void x() {
        Q0();
        int i = this.M1;
        if (i != 0) {
            long j = this.L1;
            cj9 cj9Var = this.f1;
            Handler handler = (Handler) cj9Var.b;
            if (handler != null) {
                handler.post(new mcf(cj9Var, j, i));
            }
            this.L1 = 0L;
            this.M1 = 0;
        }
        ddf ddfVar = this.u1;
        if (ddfVar != null) {
            ddfVar.h();
        } else {
            vaf vafVar = this.i1;
            vafVar.d = false;
            vafVar.h = -9223372036854775807L;
            abf abfVar = vafVar.b;
            abfVar.d = false;
            xaf xafVar = abfVar.c;
            if (xafVar != null) {
                xafVar.b();
            }
            abfVar.a();
        }
        waf wafVar = this.n1;
        if (wafVar != null) {
            wafVar.b();
        }
    }

    @Override
    public final void y(dt4[] dt4VarArr, long j, long j2, a67 a67Var) {
        super.y(dt4VarArr, j, j2, a67Var);
        waf wafVar = this.n1;
        if (wafVar != null) {
            wafVar.b();
        }
    }
}
