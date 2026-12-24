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
public class xu6 extends nu6 {
    public static final int[] V1 = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};
    public static boolean W1;
    public static boolean X1;
    public int A1;
    public long B1;
    public int C1;
    public int D1;
    public int E1;
    public z5a F1;
    public long G1;
    public boolean H1;
    public long I1;
    public int J1;
    public long K1;
    public buc L1;
    public buc M1;
    public int N1;
    public boolean O1;
    public int P1;
    public wu6 Q1;
    public ksc R1;
    public long S1;
    public boolean T1;
    public int U1;
    public final Context a1;
    public final boolean b1;
    public final zob c1;
    public final byte d1;
    public final boolean e1;
    public final msc f1;
    public final wz0 g1;
    public final un4 h1;
    public final a57 i1;
    public final long j1;
    public final nsc k1;
    public final PriorityQueue l1;
    public ae0 m1;
    public boolean n1;
    public boolean o1;
    public boolean p1;
    public boolean q1;
    public auc r1;
    public boolean s1;
    public int t1;
    public List u1;
    public Surface v1;
    public qp8 w1;
    public kya x1;
    public boolean y1;
    public int z1;

    public xu6(defpackage.vu6 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xu6.<init>(vu6):void");
    }

    public static boolean J0(java.lang.String r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xu6.J0(java.lang.String):boolean");
    }

    public static int K0(defpackage.ku6 r11, defpackage.is4 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xu6.K0(ku6, is4):int");
    }

    public static List L0(Context context, is4 is4Var, boolean z, boolean z2) {
        List e;
        String str = is4Var.t;
        if (str == null) {
            jv5 jv5Var = lv5.b;
            return gk9.e;
        }
        if (Build.VERSION.SDK_INT >= 26 && "video/dolby-vision".equals(str) && !mx5.b(context)) {
            String c = su6.c(is4Var);
            if (c == null) {
                jv5 jv5Var2 = lv5.b;
                e = gk9.e;
            } else {
                e = su6.e(c, z, z2);
            }
            if (!e.isEmpty()) {
                return e;
            }
        }
        return su6.g(is4Var, z, z2);
    }

    public static int M0(ku6 ku6Var, is4 is4Var) {
        int i = is4Var.u;
        List list = is4Var.w;
        if (i != -1) {
            int size = list.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                i2 += ((byte[]) list.get(i3)).length;
            }
            return is4Var.u + i2;
        }
        return K0(ku6Var, is4Var);
    }

    @Override
    public final boolean A0(defpackage.ic3 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xu6.A0(ic3):boolean");
    }

    @Override
    public final void B(long j, long j2) {
        auc aucVar = this.r1;
        if (aucVar != null) {
            try {
                aucVar.q(j, j2);
            } catch (ztc e) {
                throw e(e, e.a, false, 7001);
            }
        }
        super.B(j, j2);
    }

    @Override
    public final boolean B0() {
        boolean z;
        if (this.E0) {
            is4 is4Var = this.d0;
            long j = this.I;
            if (j != -9223372036854775807L) {
                if (this.U0 + 1 + j <= Long.MAX_VALUE - (this.P0.c + j)) {
                    z = false;
                    if (this.F1 != null || this.H1 || this.O1 || ((is4Var != null && is4Var.v > 0) || z || this.P0.h != -9223372036854775807L)) {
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
    public final boolean C0(ku6 ku6Var) {
        return O0(ku6Var);
    }

    @Override
    public final boolean D0() {
        ku6 ku6Var = this.j0;
        if (this.r1 != null && ku6Var != null) {
            String str = ku6Var.a;
            if (str.equals("c2.mtk.avc.decoder") || str.equals("c2.mtk.hevc.decoder") || str.equals("c2.mtk.vp9.decoder")) {
                return true;
            }
        }
        return super.D0();
    }

    @Override
    public final void E(float f, float f2) {
        super.E(f, f2);
        auc aucVar = this.r1;
        if (aucVar != null) {
            aucVar.e(f);
        } else {
            this.f1.g(f);
        }
        nsc nscVar = this.k1;
        if (nscVar != null) {
            nscVar.c(f);
        }
    }

    @Override
    public final int F0(is4 is4Var) {
        boolean z;
        boolean z2;
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = 0;
        if (!yn7.m(is4Var.t)) {
            return j47.a(0, 0, 0, 0);
        }
        if (is4Var.x != null) {
            z = true;
        } else {
            z = false;
        }
        Context context = this.a1;
        List L0 = L0(context, is4Var, z, false);
        if (z && L0.isEmpty()) {
            L0 = L0(context, is4Var, false, false);
        }
        if (L0.isEmpty()) {
            return j47.a(1, 0, 0, 0);
        }
        int i6 = is4Var.X;
        if (i6 != 0 && i6 != 2) {
            return j47.a(2, 0, 0, 0);
        }
        ku6 ku6Var = (ku6) L0.get(0);
        boolean e = ku6Var.e(context, is4Var);
        if (!e) {
            for (int i7 = 1; i7 < L0.size(); i7++) {
                ku6 ku6Var2 = (ku6) L0.get(i7);
                if (ku6Var2.e(context, is4Var)) {
                    z2 = false;
                    e = true;
                    ku6Var = ku6Var2;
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
        if (ku6Var.f(is4Var)) {
            i2 = 16;
        } else {
            i2 = 8;
        }
        if (ku6Var.g) {
            i3 = 64;
        } else {
            i3 = 0;
        }
        if (z2) {
            i4 = 128;
        } else {
            i4 = 0;
        }
        if (Build.VERSION.SDK_INT >= 26 && "video/dolby-vision".equals(is4Var.t) && !mx5.b(context)) {
            i4 = 256;
        }
        if (e) {
            List L02 = L0(context, is4Var, z, true);
            if (!L02.isEmpty()) {
                HashMap hashMap = su6.a;
                ArrayList arrayList = new ArrayList(L02);
                Collections.sort(arrayList, new p01(new yo6(context, is4Var, (byte) 2), (byte) 6));
                ku6 ku6Var3 = (ku6) arrayList.get(0);
                if (ku6Var3.e(context, is4Var) && ku6Var3.f(is4Var)) {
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
    public final mc3 M(ku6 ku6Var, is4 is4Var, is4 is4Var2, boolean z) {
        byte b;
        int i;
        mc3 b2 = ku6Var.b(is4Var, is4Var2);
        float f = is4Var.F;
        float f2 = is4Var2.F;
        int i2 = b2.e;
        ae0 ae0Var = this.m1;
        ae0Var.getClass();
        if (is4Var2.A > ae0Var.a || is4Var2.B > ae0Var.b) {
            i2 |= 256;
        }
        if (M0(ku6Var, is4Var2) > ae0Var.c) {
            i2 |= 64;
        }
        if (this.A1 != Integer.MIN_VALUE && (i = Build.VERSION.SDK_INT) < 31 && ((i != 30 || Build.MODEL.startsWith("MiTV")) && f != -1.0f && f2 != -1.0f && (!ku6Var.f || !z))) {
            float max = Math.max(f2, f) / Math.min(f2, f);
            if (Math.abs(max - Math.round(max)) > 0.01f) {
                i2 |= 65536;
            }
        }
        int i3 = i2;
        String str = ku6Var.a;
        if (i3 != 0) {
            b = 0;
        } else {
            b = b2.d;
        }
        return new mc3(str, is4Var, is4Var2, b, i3);
    }

    @Override
    public final ju6 N(IllegalStateException illegalStateException, ku6 ku6Var) {
        Surface surface = this.v1;
        ju6 ju6Var = new ju6(illegalStateException, ku6Var);
        System.identityHashCode(surface);
        if (surface != null) {
            surface.isValid();
        }
        return ju6Var;
    }

    public final android.view.Surface N0(defpackage.ku6 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xu6.N0(ku6):android.view.Surface");
    }

    public final boolean O0(ku6 ku6Var) {
        if (this.r1 == null) {
            Surface surface = this.v1;
            if ((surface == null || !surface.isValid()) && !V0(ku6Var) && !W0(ku6Var)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final boolean P0(ic3 ic3Var) {
        if (!m() && !ic3Var.isLastSample()) {
            long j = this.I;
            if (j != -9223372036854775807L && j - (ic3Var.e - this.P0.c) > 100000) {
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
            zob zobVar = this.c1;
            Handler handler = (Handler) zobVar.b;
            if (handler != null) {
                handler.post(new ntc(zobVar, i, j));
            }
            this.C1 = 0;
            this.B1 = elapsedRealtime;
        }
    }

    public final void R0() {
        gu6 gu6Var;
        if (this.O1 && (gu6Var = this.c0) != null) {
            this.Q1 = new wu6(this, gu6Var);
            if (Build.VERSION.SDK_INT >= 33) {
                Bundle bundle = new Bundle();
                bundle.putInt("tunnel-peek", 1);
                gu6Var.setParameters(bundle);
            }
        }
    }

    public final void S0(gu6 gu6Var, int i, long j) {
        Surface surface;
        Trace.beginSection("releaseOutputBuffer");
        gu6Var.j(i, j);
        Trace.endSection();
        this.O0.e++;
        boolean z = false;
        this.D1 = 0;
        if (this.r1 == null) {
            buc bucVar = this.L1;
            boolean equals = bucVar.equals(buc.d);
            zob zobVar = this.c1;
            if (!equals && !bucVar.equals(this.M1)) {
                this.M1 = bucVar;
                zobVar.z(bucVar);
            }
            msc mscVar = this.f1;
            if (mscVar.e != 3) {
                z = true;
            }
            mscVar.e = 3;
            mscVar.k.getClass();
            mscVar.g = spc.T(SystemClock.elapsedRealtime());
            if (z && (surface = this.v1) != null) {
                zobVar.x(surface);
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
        zob zobVar = this.c1;
        if (surface2 != surface) {
            this.v1 = surface;
            auc aucVar = this.r1;
            msc mscVar = this.f1;
            if (aucVar == null) {
                mscVar.f(surface);
            }
            boolean z = false;
            this.y1 = false;
            byte b = this.n;
            gu6 gu6Var = this.c0;
            if (gu6Var != null) {
                if (this.r1 == null) {
                    ku6 ku6Var = this.j0;
                    ku6Var.getClass();
                    if (O0(ku6Var) && !this.n1) {
                        Surface N0 = N0(ku6Var);
                        if (N0 != null) {
                            try {
                                gu6Var.o(N0);
                            } catch (Throwable th) {
                                th.printStackTrace();
                                throw new IllegalArgumentException(th);
                            }
                        } else if (Build.VERSION.SDK_INT >= 35) {
                            gu6Var.h();
                        } else {
                            cub.a();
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
                buc bucVar = this.M1;
                if (bucVar != null) {
                    zobVar.z(bucVar);
                }
            } else {
                this.M1 = null;
                auc aucVar2 = this.r1;
                if (aucVar2 != null) {
                    aucVar2.l();
                }
            }
            if (b == 2) {
                auc aucVar3 = this.r1;
                if (aucVar3 != null) {
                    aucVar3.r(z);
                } else {
                    mscVar.c(z);
                }
            }
            R0();
        } else if (surface != null) {
            buc bucVar2 = this.M1;
            if (bucVar2 != null) {
                zobVar.z(bucVar2);
            }
            Surface surface3 = this.v1;
            if (surface3 != null && this.y1) {
                zobVar.x(surface3);
            }
        }
    }

    @Override
    public final int U(ic3 ic3Var) {
        if (Build.VERSION.SDK_INT >= 34) {
            if ((this.F1 != null || this.O1) && ic3Var.e < this.x && !P0(ic3Var)) {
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
        fc3 fc3Var = this.O0;
        if (z2) {
            int i3 = fc3Var.d + F;
            fc3Var.f += this.E1;
            fc3Var.d = i3 + i + i2;
        } else {
            fc3Var.j++;
            Y0(F + i, this.E1);
            this.O0.d += i2;
        }
        if (S()) {
            d0();
        }
        auc aucVar = this.r1;
        if (aucVar != null) {
            aucVar.o(false);
        }
        return true;
    }

    @Override
    public final float V(float f, is4 is4Var, is4[] is4VarArr) {
        float f2;
        ku6 ku6Var;
        float f3 = -1.0f;
        for (is4 is4Var2 : is4VarArr) {
            float f4 = is4Var2.F;
            if (f4 != -1.0f) {
                f3 = Math.max(f3, f4);
            }
        }
        if (f3 == -1.0f && this.c0 != null) {
            un4 un4Var = this.h1;
            if (un4Var.a() != -9223372036854775807L) {
                f3 = 1.0E9f / ((float) un4Var.a());
            }
        }
        if (f3 == -1.0f) {
            f2 = -1.0f;
        } else {
            f2 = f3 * f;
        }
        if (this.F1 != null && (ku6Var = this.j0) != null) {
            int i = is4Var.A;
            int i2 = is4Var.B;
            float f5 = -3.4028235E38f;
            if (ku6Var.i) {
                float f6 = ku6Var.l;
                if (f6 != -3.4028235E38f && ku6Var.j == i && ku6Var.k == i2) {
                    f5 = f6;
                } else {
                    f5 = 1024.0f;
                    if (!ku6Var.g(i, i2, 1024.0d)) {
                        float f7 = 0.0f;
                        while (true) {
                            float f8 = f5 - f7;
                            if (Math.abs(f8) <= 5.0f) {
                                break;
                            }
                            float f9 = (f8 / 2.0f) + f7;
                            if (ku6Var.g(i, i2, f9)) {
                                f7 = f9;
                            } else {
                                f5 = f9;
                            }
                        }
                        f5 = f7;
                    }
                    ku6Var.l = f5;
                    ku6Var.j = i;
                    ku6Var.k = i2;
                }
            }
            if (f2 != -1.0f) {
                return Math.max(f2, f5);
            }
            return f5;
        }
        return f2;
    }

    public boolean V0(ku6 ku6Var) {
        if (Build.VERSION.SDK_INT >= 35 && ku6Var.h) {
            return true;
        }
        return false;
    }

    @Override
    public final ArrayList W(is4 is4Var, boolean z) {
        boolean z2 = this.O1;
        Context context = this.a1;
        List L0 = L0(context, is4Var, z, z2);
        HashMap hashMap = su6.a;
        ArrayList arrayList = new ArrayList(L0);
        Collections.sort(arrayList, new p01(new yo6(context, is4Var, (byte) 2), (byte) 6));
        return arrayList;
    }

    public boolean W0(ku6 ku6Var) {
        if (!this.O1 && !J0(ku6Var.a)) {
            if (!ku6Var.f || qp8.b(this.a1)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void X0(gu6 gu6Var, int i) {
        Trace.beginSection("skipVideoBuffer");
        gu6Var.g(i);
        Trace.endSection();
        this.O0.f++;
    }

    public final void Y0(int i, int i2) {
        fc3 fc3Var = this.O0;
        fc3Var.h += i;
        int i3 = i + i2;
        fc3Var.g += i3;
        this.C1 += i3;
        int i4 = this.D1 + i3;
        this.D1 = i4;
        fc3Var.i = Math.max(i4, fc3Var.i);
        byte b = this.d1;
        if (b > 0 && this.C1 >= b) {
            Q0();
        }
    }

    @Override
    public final defpackage.eq Z(defpackage.ku6 r25, defpackage.is4 r26, android.media.MediaCrypto r27, float r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xu6.Z(ku6, is4, android.media.MediaCrypto, float):eq");
    }

    public final void Z0(long j) {
        fc3 fc3Var = this.O0;
        fc3Var.k += j;
        fc3Var.l++;
        this.I1 += j;
        this.J1++;
    }

    @Override
    public final void a0(ic3 ic3Var) {
        ByteBuffer byteBuffer = ic3Var.f;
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
                    gu6 gu6Var = this.c0;
                    gu6Var.getClass();
                    Bundle bundle = new Bundle();
                    bundle.putByteArray("hdr10-plus-info", bArr);
                    gu6Var.setParameters(bundle);
                }
            } else if (Build.VERSION.SDK_INT >= 37) {
                byte[] bArr2 = bn2.a;
                int remaining = byteBuffer.remaining();
                byte[] bArr3 = bn2.d;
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
                        gu6 gu6Var2 = this.c0;
                        gu6Var2.getClass();
                        gu6Var2.setParameters(bundle2);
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
                                            gu6 gu6Var = this.c0;
                                            if (gu6Var != null && Build.VERSION.SDK_INT >= 35) {
                                                Bundle bundle = new Bundle();
                                                bundle.putInt("importance", Math.max(0, -this.N1));
                                                gu6Var.setParameters(bundle);
                                                return;
                                            }
                                            return;
                                        case 17:
                                            Surface surface = this.v1;
                                            T0(null);
                                            obj.getClass();
                                            ((xu6) obj).d(1, surface);
                                            return;
                                        case 18:
                                            if (this.F1 != null) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            z5a z5aVar = (z5a) obj;
                                            this.F1 = z5aVar;
                                            if (z5aVar == null) {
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
                                kya kyaVar = (kya) obj;
                                if (kyaVar.a != 0 && kyaVar.b != 0) {
                                    this.x1 = kyaVar;
                                    auc aucVar = this.r1;
                                    if (aucVar != null) {
                                        Surface surface2 = this.v1;
                                        surface2.getClass();
                                        aucVar.c(surface2, kyaVar);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            obj.getClass();
                            List list = (List) obj;
                            if (list.equals(lsc.a)) {
                                auc aucVar2 = this.r1;
                                if (aucVar2 != null && aucVar2.v()) {
                                    this.r1.u();
                                    return;
                                }
                                return;
                            }
                            this.u1 = list;
                            auc aucVar3 = this.r1;
                            if (aucVar3 != null) {
                                aucVar3.p(list);
                                return;
                            }
                            return;
                        }
                        obj.getClass();
                        int intValue = ((Integer) obj).intValue();
                        this.A1 = intValue;
                        auc aucVar4 = this.r1;
                        if (aucVar4 != null) {
                            aucVar4.k(intValue);
                            return;
                        }
                        rsc rscVar = this.f1.b;
                        if (rscVar.i != intValue) {
                            rscVar.i = intValue;
                            rscVar.c(true);
                            return;
                        }
                        return;
                    }
                    obj.getClass();
                    int intValue2 = ((Integer) obj).intValue();
                    this.z1 = intValue2;
                    gu6 gu6Var2 = this.c0;
                    if (gu6Var2 != null) {
                        gu6Var2.n(intValue2);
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
            ksc kscVar = (ksc) obj;
            this.R1 = kscVar;
            auc aucVar5 = this.r1;
            if (aucVar5 != null) {
                aucVar5.t(kscVar);
                return;
            }
            return;
        }
        T0(obj);
    }

    @Override
    public final boolean f0(is4 is4Var) {
        auc aucVar = this.r1;
        if (aucVar != null && !aucVar.v()) {
            try {
                return this.r1.n(is4Var);
            } catch (ztc e) {
                throw this.e(e, is4Var, false, 7000);
            }
        }
        return true;
    }

    @Override
    public final void g0(Exception exc) {
        rtd.d("MediaCodecVideoRenderer", "Video codec error", exc);
        zob zobVar = this.c1;
        Handler handler = (Handler) zobVar.b;
        if (handler != null) {
            handler.post(new dtc(zobVar, exc, (byte) 3));
        }
    }

    @Override
    public final void h0(long j, long j2, String str) {
        String str2;
        boolean z;
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        zob zobVar = this.c1;
        Handler handler = (Handler) zobVar.b;
        if (handler != null) {
            str2 = str;
            handler.post(new w40(zobVar, str2, j, j2, (byte) 17));
        } else {
            str2 = str;
        }
        this.n1 = J0(str2);
        ku6 ku6Var = this.j0;
        ku6Var.getClass();
        boolean z2 = false;
        if (Build.VERSION.SDK_INT >= 29 && "video/x-vnd.on2.vp9".equals(ku6Var.b)) {
            MediaCodecInfo.CodecCapabilities codecCapabilities = ku6Var.d;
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
            ku6 ku6Var2 = this.j0;
            ku6Var2.getClass();
            if (ku6Var2.b.equals("video/av01")) {
                z2 = true;
            }
        }
        this.o1 = z2;
        R0();
    }

    @Override
    public final void i() {
        auc aucVar = this.r1;
        if (aucVar != null) {
            int i = this.t1;
            if (i != 0 && i != 1) {
                aucVar.w();
                return;
            } else {
                this.t1 = 0;
                return;
            }
        }
        msc mscVar = this.f1;
        if (mscVar.e == 0) {
            mscVar.e = 1;
        }
    }

    @Override
    public final void i0(zm2 zm2Var) {
        zob zobVar = this.c1;
        Handler handler = (Handler) zobVar.b;
        if (handler != null) {
            handler.post(new dtc(zobVar, zm2Var, (byte) 1));
        }
    }

    @Override
    public final void j0(String str) {
        zob zobVar = this.c1;
        Handler handler = (Handler) zobVar.b;
        if (handler != null) {
            handler.post(new dtc(zobVar, str, (byte) 4));
        }
    }

    @Override
    public final mc3 k0(fn4 fn4Var) {
        mc3 k0 = super.k0(fn4Var);
        this.q1 = false;
        is4 is4Var = (is4) fn4Var.c;
        is4Var.getClass();
        zob zobVar = this.c1;
        Handler handler = (Handler) zobVar.b;
        if (handler != null) {
            handler.post(new ptc(zobVar, is4Var, k0, (byte) 0));
        }
        nsc nscVar = this.k1;
        if (nscVar != null) {
            nscVar.b();
        }
        return k0;
    }

    @Override
    public final String l() {
        return "MediaCodecVideoRenderer";
    }

    @Override
    public final void l0(is4 is4Var, MediaFormat mediaFormat) {
        int integer;
        int i;
        gu6 gu6Var = this.c0;
        if (gu6Var != null) {
            gu6Var.n(this.z1);
        }
        if (this.O1) {
            i = is4Var.A;
            integer = is4Var.B;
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
        float f = is4Var.I;
        int i2 = is4Var.G;
        if (i2 == 90 || i2 == 270) {
            f = 1.0f / f;
            int i3 = integer;
            integer = i;
            i = i3;
        }
        this.L1 = new buc(f, i, integer);
        auc aucVar = this.r1;
        if (aucVar != null && this.T1) {
            if (i > 0 && integer > 0) {
                hs4 a = is4Var.a();
                a.z = i;
                a.A = integer;
                a.H = f;
                is4 is4Var2 = new is4(a);
                int i4 = this.t1;
                List list = this.u1;
                if (list == null) {
                    jv5 jv5Var = lv5.b;
                    list = gk9.e;
                }
                aucVar.h(is4Var2, this.P0.b, i4, list);
                this.t1 = 2;
            } else {
                return;
            }
        } else {
            float f2 = is4Var.F;
            un4 un4Var = this.h1;
            un4Var.f = f2;
            un4Var.a.c();
            un4Var.b.c();
            un4Var.c = false;
            un4Var.d = -9223372036854775807L;
            un4Var.e = 0;
            un4Var.c();
        }
        this.T1 = false;
    }

    @Override
    public final boolean n() {
        if (this.K0) {
            auc aucVar = this.r1;
            if (aucVar == null || aucVar.a()) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xu6.o():boolean");
    }

    @Override
    public final void o0() {
        auc aucVar = this.r1;
        if (aucVar != null) {
            aucVar.j();
            long j = this.S1;
            if (j == -9223372036854775807L) {
                j = this.P0.b;
                this.S1 = j;
            }
            this.r1.i(-j);
        } else {
            this.f1.e(2);
        }
        this.T1 = true;
        R0();
    }

    @Override
    public final void p0(ic3 ic3Var) {
        ByteBuffer byteBuffer;
        int i;
        int i2;
        ByteBuffer byteBuffer2;
        boolean z;
        lo2 lo2Var;
        ku6 ku6Var = this.j0;
        ku6Var.getClass();
        String str = ku6Var.b;
        if (str.equals("video/av01") && (byteBuffer2 = ic3Var.c) != null) {
            is4 is4Var = this.d0;
            if (is4Var != null && (lo2Var = is4Var.L) != null && lo2Var.e > 8) {
                z = true;
            } else {
                z = false;
            }
            if (this.q1 && !byteBuffer2.isReadOnly()) {
                uz0.b(byteBuffer2, false);
            } else if (z && this.o1 && !byteBuffer2.isReadOnly()) {
                uz0.b(byteBuffer2, true);
            }
            a57 a57Var = this.i1;
            if (a57Var != null && ic3Var.isKeyFrame()) {
                int position = byteBuffer2.position();
                int limit = byteBuffer2.limit();
                byteBuffer2.limit(Math.min(limit, position + 500));
                ByteBuffer byteBuffer3 = (ByteBuffer) a57Var.b;
                byteBuffer3.clear();
                byteBuffer3.put(byteBuffer2);
                byteBuffer3.flip();
                byteBuffer2.position(position);
                byteBuffer2.limit(limit);
            }
        } else if (str.equals("video/hevc") && (byteBuffer = ic3Var.c) != null && this.q1 && !byteBuffer.isReadOnly()) {
            ByteBuffer byteBuffer4 = ic3Var.c;
            int position2 = byteBuffer4.position();
            int limit2 = byteBuffer4.limit();
            if (limit2 - position2 >= 4) {
                while (position2 < limit2) {
                    int a = y2f.a(byteBuffer4, position2, limit2);
                    if (a == limit2 || (i = a + 3) >= limit2 || ((i2 = (byteBuffer4.get(i) & 126) >> 1) >= 0 && i2 <= 31)) {
                        break;
                    }
                    if (i2 == 39) {
                        int i3 = a + 5;
                        i = y2f.a(byteBuffer4, i3, limit2);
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
        int U = U(ic3Var);
        if ((Build.VERSION.SDK_INT < 34 || (U & 32) == 0) && !this.O1) {
            this.E1++;
        }
    }

    @Override
    public final void q() {
        zob zobVar = this.c1;
        this.M1 = null;
        R0();
        this.y1 = false;
        this.Q1 = null;
        this.H1 = B0();
        try {
            super.q();
        } finally {
            zobVar.p(this.O0);
            zobVar.z(buc.d);
        }
    }

    @Override
    public final void r(boolean z, boolean z2) {
        boolean z3;
        auc aucVar;
        this.O0 = new Object();
        nl9 nl9Var = this.d;
        nl9Var.getClass();
        boolean z4 = nl9Var.b;
        if (z4 && this.P1 == 0) {
            z3 = false;
        } else {
            z3 = true;
        }
        uaf.p(z3);
        if (this.O1 != z4) {
            this.O1 = z4;
            t0();
        }
        fc3 fc3Var = this.O0;
        zob zobVar = this.c1;
        Handler handler = (Handler) zobVar.b;
        if (handler != null) {
            handler.post(new otc(zobVar, fc3Var, (byte) 0));
        }
        boolean z5 = this.s1;
        msc mscVar = this.f1;
        if (!z5) {
            if (this.u1 != null && this.r1 == null) {
                sp3 sp3Var = new sp3(this.a1, mscVar);
                sp3Var.a = true;
                long j = this.j1;
                long j2 = -9223372036854775807L;
                if (j != -9223372036854775807L) {
                    j2 = -j;
                }
                sp3Var.c = j2;
                itb itbVar = this.h;
                itbVar.getClass();
                sp3Var.g = itbVar;
                uaf.p(!sp3Var.b);
                if (((iq8) sp3Var.f) == null) {
                    sp3Var.f = new iq8();
                }
                kq8 kq8Var = new kq8(sp3Var);
                sp3Var.b = true;
                if (1 >= kq8Var.p) {
                    kq8Var.p = 1;
                }
                SparseArray sparseArray = kq8Var.c;
                if (sparseArray.indexOfKey(0) >= 0) {
                    aucVar = (auc) sparseArray.get(0);
                } else {
                    gq8 gq8Var = new gq8(kq8Var, kq8Var.a);
                    kq8Var.g.add(gq8Var);
                    sparseArray.put(0, gq8Var);
                    aucVar = gq8Var;
                }
                this.r1 = aucVar;
            }
            this.s1 = true;
        }
        auc aucVar2 = this.r1;
        if (aucVar2 != null) {
            aucVar2.f(new en4(this, (byte) 14));
            ksc kscVar = this.R1;
            if (kscVar != null) {
                this.r1.t(kscVar);
            }
            if (this.v1 != null && !this.x1.equals(kya.c)) {
                this.r1.c(this.v1, this.x1);
            }
            this.r1.k(this.A1);
            this.r1.e(this.a0);
            List list = this.u1;
            if (list != null) {
                this.r1.p(list);
            }
            this.t1 = !z2 ? 1 : 0;
            this.S0 = true;
            return;
        }
        itb itbVar2 = this.h;
        itbVar2.getClass();
        mscVar.k = itbVar2;
        mscVar.e(!z2 ? 1 : 0);
    }

    @Override
    public final boolean r0(long j, long j2, gu6 gu6Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, is4 is4Var) {
        boolean z3;
        un4 un4Var;
        gu6Var.getClass();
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
            un4Var = this.h1;
            if (l == null || l.longValue() >= j3) {
                break;
            }
            priorityQueue.poll();
            un4Var.b(1000 * l.longValue());
            if (l.longValue() >= this.x && !z3) {
                i4++;
            } else {
                i5++;
            }
        }
        Y0(i4, 0);
        this.O0.d += i5;
        un4Var.b(j3 * 1000);
        auc aucVar = this.r1;
        if (aucVar != null) {
            if (z && !z2) {
                X0(gu6Var, i);
                return true;
            }
            return aucVar.m(j3, new uu6(this, gu6Var, i, j4));
        }
        int a = this.f1.a(j3, j, j2, this.P0.b, z, z2, un4Var.a(), un4Var.h, this.g1);
        wz0 wz0Var = this.g1;
        nsc nscVar = this.k1;
        if (nscVar != null && a != 5 && a != 4) {
            nscVar.a(j3, wz0Var.a);
        }
        if (a != 0) {
            if (a != 1) {
                if (a != 2) {
                    if (a != 3) {
                        if (a != 4 && a != 5) {
                            cub.b(String.valueOf(a));
                            return false;
                        }
                        return false;
                    }
                    X0(gu6Var, i);
                    Z0(wz0Var.a);
                    return true;
                }
                Trace.beginSection("dropVideoBuffer");
                gu6Var.g(i);
                Trace.endSection();
                Y0(0, 1);
                Z0(wz0Var.a);
                return true;
            }
            long j5 = wz0Var.b;
            long j6 = wz0Var.a;
            if (j5 == this.K1) {
                X0(gu6Var, i);
            } else {
                ksc kscVar = this.R1;
                if (kscVar != null) {
                    kscVar.b(j4, j5, is4Var, this.e0);
                }
                S0(gu6Var, i, j5);
            }
            Z0(j6);
            this.K1 = j5;
            return true;
        }
        this.h.getClass();
        long nanoTime = System.nanoTime();
        ksc kscVar2 = this.R1;
        if (kscVar2 != null) {
            kscVar2.b(j4, nanoTime, is4Var, this.e0);
        }
        S0(gu6Var, i, nanoTime);
        Z0(wz0Var.a);
        return true;
    }

    @Override
    public final void s(long j, boolean z, boolean z2) {
        auc aucVar = this.r1;
        if (aucVar != null && !z) {
            aucVar.o(true);
        }
        if (z2) {
            this.G1 = j;
        }
        super.s(j, z, z2);
        auc aucVar2 = this.r1;
        msc mscVar = this.f1;
        if (aucVar2 == null) {
            mscVar.b.b();
            mscVar.f = -9223372036854775807L;
            mscVar.e = Math.min(mscVar.e, 1);
            mscVar.h = -9223372036854775807L;
            mscVar.m = false;
        }
        nsc nscVar = this.k1;
        if (nscVar != null) {
            nscVar.b();
        }
        if (z) {
            auc aucVar3 = this.r1;
            if (aucVar3 != null) {
                aucVar3.r(false);
            } else {
                mscVar.c(false);
            }
        }
        R0();
        this.D1 = 0;
    }

    @Override
    public final void t() {
        auc aucVar = this.r1;
        if (aucVar != null && this.b1) {
            aucVar.release();
        }
    }

    @Override
    public final void u0() {
        auc aucVar = this.r1;
        if (aucVar != null) {
            aucVar.j();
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
            xu2.C(this.X, null);
            this.X = null;
        } finally {
            this.s1 = false;
            this.S1 = -9223372036854775807L;
            this.q1 = false;
            qp8 qp8Var = this.w1;
            if (qp8Var != null) {
                qp8Var.release();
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
        auc aucVar = this.r1;
        if (aucVar != null) {
            aucVar.g();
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
        a57 a57Var = this.i1;
        if (a57Var != null) {
            a57Var.c = null;
            ByteBuffer byteBuffer = (ByteBuffer) a57Var.b;
            byteBuffer.position(byteBuffer.limit());
        }
    }

    @Override
    public final void x() {
        Q0();
        int i = this.J1;
        if (i != 0) {
            long j = this.I1;
            zob zobVar = this.c1;
            Handler handler = (Handler) zobVar.b;
            if (handler != null) {
                handler.post(new ntc(zobVar, j, i));
            }
            this.I1 = 0L;
            this.J1 = 0;
        }
        auc aucVar = this.r1;
        if (aucVar != null) {
            aucVar.d();
        } else {
            msc mscVar = this.f1;
            mscVar.d = false;
            mscVar.h = -9223372036854775807L;
            rsc rscVar = mscVar.b;
            rscVar.d = false;
            osc oscVar = rscVar.c;
            if (oscVar != null) {
                oscVar.b();
            }
            rscVar.a();
        }
        nsc nscVar = this.k1;
        if (nscVar != null) {
            nscVar.b();
        }
    }

    @Override
    public final void y(is4[] is4VarArr, long j, long j2, f77 f77Var) {
        super.y(is4VarArr, j, j2, f77Var);
        nsc nscVar = this.k1;
        if (nscVar != null) {
            nscVar.b();
        }
    }
}
