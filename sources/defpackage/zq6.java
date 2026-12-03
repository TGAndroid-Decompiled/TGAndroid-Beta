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
public class zq6 extends oq6 {
    public static final int[] V1 = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};
    public static boolean W1;
    public static boolean X1;
    public int A1;
    public long B1;
    public int C1;
    public int D1;
    public int E1;
    public o0a F1;
    public long G1;
    public boolean H1;
    public long I1;
    public int J1;
    public long K1;
    public hmc L1;
    public hmc M1;
    public int N1;
    public boolean O1;
    public int P1;
    public yq6 Q1;
    public tkc R1;
    public long S1;
    public boolean T1;
    public int U1;
    public final Context a1;
    public final boolean b1;
    public final pib c1;
    public final byte d1;
    public final boolean e1;
    public final vkc f1;
    public final pz0 g1;
    public final rm4 h1;
    public final m17 i1;
    public final long j1;
    public final wkc k1;
    public final PriorityQueue l1;
    public od0 m1;
    public boolean n1;
    public boolean o1;
    public boolean p1;
    public boolean q1;
    public gmc r1;
    public boolean s1;
    public int t1;
    public List u1;
    public Surface v1;
    public ik8 w1;
    public gsa x1;
    public boolean y1;
    public int z1;

    public zq6(defpackage.xq6 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zq6.<init>(xq6):void");
    }

    public static boolean J0(java.lang.String r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zq6.J0(java.lang.String):boolean");
    }

    public static int K0(defpackage.lq6 r11, defpackage.cr4 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zq6.K0(lq6, cr4):int");
    }

    public static List L0(Context context, cr4 cr4Var, boolean z, boolean z2) {
        List e;
        String str = cr4Var.t;
        if (str == null) {
            gs5 gs5Var = is5.b;
            return se9.e;
        }
        if (Build.VERSION.SDK_INT >= 26 && "video/dolby-vision".equals(str) && !ju5.b(context)) {
            String c = uq6.c(cr4Var);
            if (c == null) {
                gs5 gs5Var2 = is5.b;
                e = se9.e;
            } else {
                e = uq6.e(c, z, z2);
            }
            if (!e.isEmpty()) {
                return e;
            }
        }
        return uq6.g(cr4Var, z, z2);
    }

    public static int M0(lq6 lq6Var, cr4 cr4Var) {
        int i = cr4Var.u;
        List list = cr4Var.w;
        if (i != -1) {
            int size = list.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                i2 += ((byte[]) list.get(i3)).length;
            }
            return cr4Var.u + i2;
        }
        return K0(lq6Var, cr4Var);
    }

    @Override
    public final boolean A0(defpackage.rb3 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zq6.A0(rb3):boolean");
    }

    @Override
    public final void B(long j, long j2) {
        gmc gmcVar = this.r1;
        if (gmcVar != null) {
            try {
                gmcVar.p(j, j2);
            } catch (fmc e) {
                throw e(e, e.a, false, 7001);
            }
        }
        super.B(j, j2);
    }

    @Override
    public final boolean B0() {
        boolean z;
        if (this.E0) {
            cr4 cr4Var = this.d0;
            long j = this.I;
            if (j != -9223372036854775807L) {
                if (this.U0 + 1 + j <= Long.MAX_VALUE - (this.P0.c + j)) {
                    z = false;
                    if (this.F1 != null || this.H1 || this.O1 || ((cr4Var != null && cr4Var.v > 0) || z || this.P0.h != -9223372036854775807L)) {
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
    public final boolean C0(lq6 lq6Var) {
        return O0(lq6Var);
    }

    @Override
    public final boolean D0() {
        lq6 lq6Var = this.j0;
        if (this.r1 != null && lq6Var != null) {
            String str = lq6Var.a;
            if (str.equals("c2.mtk.avc.decoder") || str.equals("c2.mtk.hevc.decoder") || str.equals("c2.mtk.vp9.decoder")) {
                return true;
            }
        }
        return super.D0();
    }

    @Override
    public final void E(float f, float f2) {
        super.E(f, f2);
        gmc gmcVar = this.r1;
        if (gmcVar != null) {
            gmcVar.e(f);
        } else {
            this.f1.g(f);
        }
        wkc wkcVar = this.k1;
        if (wkcVar != null) {
            wkcVar.c(f);
        }
    }

    @Override
    public final int F0(cr4 cr4Var) {
        boolean z;
        boolean z2;
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = 0;
        if (!ik7.m(cr4Var.t)) {
            return my6.a(0, 0, 0, 0);
        }
        if (cr4Var.x != null) {
            z = true;
        } else {
            z = false;
        }
        Context context = this.a1;
        List L0 = L0(context, cr4Var, z, false);
        if (z && L0.isEmpty()) {
            L0 = L0(context, cr4Var, false, false);
        }
        if (L0.isEmpty()) {
            return my6.a(1, 0, 0, 0);
        }
        int i6 = cr4Var.X;
        if (i6 != 0 && i6 != 2) {
            return my6.a(2, 0, 0, 0);
        }
        lq6 lq6Var = (lq6) L0.get(0);
        boolean e = lq6Var.e(context, cr4Var);
        if (!e) {
            for (int i7 = 1; i7 < L0.size(); i7++) {
                lq6 lq6Var2 = (lq6) L0.get(i7);
                if (lq6Var2.e(context, cr4Var)) {
                    z2 = false;
                    e = true;
                    lq6Var = lq6Var2;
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
        if (lq6Var.f(cr4Var)) {
            i2 = 16;
        } else {
            i2 = 8;
        }
        if (lq6Var.g) {
            i3 = 64;
        } else {
            i3 = 0;
        }
        if (z2) {
            i4 = 128;
        } else {
            i4 = 0;
        }
        if (Build.VERSION.SDK_INT >= 26 && "video/dolby-vision".equals(cr4Var.t) && !ju5.b(context)) {
            i4 = 256;
        }
        if (e) {
            List L02 = L0(context, cr4Var, z, true);
            if (!L02.isEmpty()) {
                HashMap hashMap = uq6.a;
                ArrayList arrayList = new ArrayList(L02);
                Collections.sort(arrayList, new h01(new pq6(context, cr4Var, (byte) 0), (byte) 6));
                lq6 lq6Var3 = (lq6) arrayList.get(0);
                if (lq6Var3.e(context, cr4Var) && lq6Var3.f(cr4Var)) {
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
    public final vb3 M(lq6 lq6Var, cr4 cr4Var, cr4 cr4Var2, boolean z) {
        byte b;
        int i;
        vb3 b2 = lq6Var.b(cr4Var, cr4Var2);
        float f = cr4Var.F;
        float f2 = cr4Var2.F;
        int i2 = b2.e;
        od0 od0Var = this.m1;
        od0Var.getClass();
        if (cr4Var2.A > od0Var.a || cr4Var2.B > od0Var.b) {
            i2 |= 256;
        }
        if (M0(lq6Var, cr4Var2) > od0Var.c) {
            i2 |= 64;
        }
        if (this.A1 != Integer.MIN_VALUE && (i = Build.VERSION.SDK_INT) < 31 && ((i != 30 || Build.MODEL.startsWith("MiTV")) && f != -1.0f && f2 != -1.0f && (!lq6Var.f || !z))) {
            float max = Math.max(f2, f) / Math.min(f2, f);
            if (Math.abs(max - Math.round(max)) > 0.01f) {
                i2 |= 65536;
            }
        }
        int i3 = i2;
        String str = lq6Var.a;
        if (i3 != 0) {
            b = 0;
        } else {
            b = b2.d;
        }
        return new vb3(str, cr4Var, cr4Var2, b, i3);
    }

    @Override
    public final kq6 N(IllegalStateException illegalStateException, lq6 lq6Var) {
        Surface surface = this.v1;
        kq6 kq6Var = new kq6(illegalStateException, lq6Var);
        System.identityHashCode(surface);
        if (surface != null) {
            surface.isValid();
        }
        return kq6Var;
    }

    public final android.view.Surface N0(defpackage.lq6 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zq6.N0(lq6):android.view.Surface");
    }

    public final boolean O0(lq6 lq6Var) {
        if (this.r1 == null) {
            Surface surface = this.v1;
            if ((surface == null || !surface.isValid()) && !V0(lq6Var) && !W0(lq6Var)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final boolean P0(rb3 rb3Var) {
        if (!m() && !rb3Var.isLastSample()) {
            long j = this.I;
            if (j != -9223372036854775807L && j - (rb3Var.e - this.P0.c) > 100000) {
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
            pib pibVar = this.c1;
            Handler handler = (Handler) pibVar.b;
            if (handler != null) {
                handler.post(new ulc(pibVar, i, j));
            }
            this.C1 = 0;
            this.B1 = elapsedRealtime;
        }
    }

    public final void R0() {
        hq6 hq6Var;
        if (this.O1 && (hq6Var = this.c0) != null) {
            this.Q1 = new yq6(this, hq6Var);
            if (Build.VERSION.SDK_INT >= 33) {
                Bundle bundle = new Bundle();
                bundle.putInt("tunnel-peek", 1);
                hq6Var.setParameters(bundle);
            }
        }
    }

    public final void S0(hq6 hq6Var, int i, long j) {
        Surface surface;
        Trace.beginSection("releaseOutputBuffer");
        hq6Var.e(i, j);
        Trace.endSection();
        this.O0.e++;
        boolean z = false;
        this.D1 = 0;
        if (this.r1 == null) {
            hmc hmcVar = this.L1;
            boolean equals = hmcVar.equals(hmc.d);
            pib pibVar = this.c1;
            if (!equals && !hmcVar.equals(this.M1)) {
                this.M1 = hmcVar;
                pibVar.u(hmcVar);
            }
            vkc vkcVar = this.f1;
            if (vkcVar.e != 3) {
                z = true;
            }
            vkcVar.e = 3;
            vkcVar.k.getClass();
            vkcVar.g = gic.T(SystemClock.elapsedRealtime());
            if (z && (surface = this.v1) != null) {
                pibVar.t(surface);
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
        pib pibVar = this.c1;
        if (surface2 != surface) {
            this.v1 = surface;
            gmc gmcVar = this.r1;
            vkc vkcVar = this.f1;
            if (gmcVar == null) {
                vkcVar.f(surface);
            }
            boolean z = false;
            this.y1 = false;
            byte b = this.n;
            hq6 hq6Var = this.c0;
            if (hq6Var != null) {
                if (this.r1 == null) {
                    lq6 lq6Var = this.j0;
                    lq6Var.getClass();
                    if (O0(lq6Var) && !this.n1) {
                        Surface N0 = N0(lq6Var);
                        if (N0 != null) {
                            try {
                                hq6Var.k(N0);
                            } catch (Throwable th) {
                                th.printStackTrace();
                                throw new IllegalArgumentException(th);
                            }
                        } else if (Build.VERSION.SDK_INT >= 35) {
                            hq6Var.d();
                        } else {
                            jnb.c();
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
                hmc hmcVar = this.M1;
                if (hmcVar != null) {
                    pibVar.u(hmcVar);
                }
            } else {
                this.M1 = null;
                gmc gmcVar2 = this.r1;
                if (gmcVar2 != null) {
                    gmcVar2.k();
                }
            }
            if (b == 2) {
                gmc gmcVar3 = this.r1;
                if (gmcVar3 != null) {
                    gmcVar3.q(z);
                } else {
                    vkcVar.c(z);
                }
            }
            R0();
        } else if (surface != null) {
            hmc hmcVar2 = this.M1;
            if (hmcVar2 != null) {
                pibVar.u(hmcVar2);
            }
            Surface surface3 = this.v1;
            if (surface3 != null && this.y1) {
                pibVar.t(surface3);
            }
        }
    }

    @Override
    public final int U(rb3 rb3Var) {
        if (Build.VERSION.SDK_INT >= 34) {
            if ((this.F1 != null || this.O1) && rb3Var.e < this.x && !P0(rb3Var)) {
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
        ob3 ob3Var = this.O0;
        if (z2) {
            int i3 = ob3Var.d + F;
            ob3Var.f += this.E1;
            ob3Var.d = i3 + i + i2;
        } else {
            ob3Var.j++;
            Y0(F + i, this.E1);
            this.O0.d += i2;
        }
        if (S()) {
            d0();
        }
        gmc gmcVar = this.r1;
        if (gmcVar != null) {
            gmcVar.n(false);
        }
        return true;
    }

    @Override
    public final float V(float f, cr4 cr4Var, cr4[] cr4VarArr) {
        float f2;
        lq6 lq6Var;
        float f3 = -1.0f;
        for (cr4 cr4Var2 : cr4VarArr) {
            float f4 = cr4Var2.F;
            if (f4 != -1.0f) {
                f3 = Math.max(f3, f4);
            }
        }
        if (f3 == -1.0f && this.c0 != null) {
            rm4 rm4Var = this.h1;
            if (rm4Var.a() != -9223372036854775807L) {
                f3 = 1.0E9f / ((float) rm4Var.a());
            }
        }
        if (f3 == -1.0f) {
            f2 = -1.0f;
        } else {
            f2 = f3 * f;
        }
        if (this.F1 != null && (lq6Var = this.j0) != null) {
            int i = cr4Var.A;
            int i2 = cr4Var.B;
            float f5 = -3.4028235E38f;
            if (lq6Var.i) {
                float f6 = lq6Var.l;
                if (f6 != -3.4028235E38f && lq6Var.j == i && lq6Var.k == i2) {
                    f5 = f6;
                } else {
                    f5 = 1024.0f;
                    if (!lq6Var.g(i, i2, 1024.0d)) {
                        float f7 = 0.0f;
                        while (true) {
                            float f8 = f5 - f7;
                            if (Math.abs(f8) <= 5.0f) {
                                break;
                            }
                            float f9 = (f8 / 2.0f) + f7;
                            if (lq6Var.g(i, i2, f9)) {
                                f7 = f9;
                            } else {
                                f5 = f9;
                            }
                        }
                        f5 = f7;
                    }
                    lq6Var.l = f5;
                    lq6Var.j = i;
                    lq6Var.k = i2;
                }
            }
            if (f2 != -1.0f) {
                return Math.max(f2, f5);
            }
            return f5;
        }
        return f2;
    }

    public boolean V0(lq6 lq6Var) {
        if (Build.VERSION.SDK_INT >= 35 && lq6Var.h) {
            return true;
        }
        return false;
    }

    @Override
    public final ArrayList W(cr4 cr4Var, boolean z) {
        boolean z2 = this.O1;
        Context context = this.a1;
        List L0 = L0(context, cr4Var, z, z2);
        HashMap hashMap = uq6.a;
        ArrayList arrayList = new ArrayList(L0);
        Collections.sort(arrayList, new h01(new pq6(context, cr4Var, (byte) 0), (byte) 6));
        return arrayList;
    }

    public boolean W0(lq6 lq6Var) {
        if (!this.O1 && !J0(lq6Var.a)) {
            if (!lq6Var.f || ik8.b(this.a1)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void X0(hq6 hq6Var, int i) {
        Trace.beginSection("skipVideoBuffer");
        hq6Var.c(i);
        Trace.endSection();
        this.O0.f++;
    }

    public final void Y0(int i, int i2) {
        ob3 ob3Var = this.O0;
        ob3Var.h += i;
        int i3 = i + i2;
        ob3Var.g += i3;
        this.C1 += i3;
        int i4 = this.D1 + i3;
        this.D1 = i4;
        ob3Var.i = Math.max(i4, ob3Var.i);
        byte b = this.d1;
        if (b > 0 && this.C1 >= b) {
            Q0();
        }
    }

    @Override
    public final defpackage.qp Z(defpackage.lq6 r25, defpackage.cr4 r26, android.media.MediaCrypto r27, float r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zq6.Z(lq6, cr4, android.media.MediaCrypto, float):qp");
    }

    public final void Z0(long j) {
        ob3 ob3Var = this.O0;
        ob3Var.k += j;
        ob3Var.l++;
        this.I1 += j;
        this.J1++;
    }

    @Override
    public final void a0(rb3 rb3Var) {
        ByteBuffer byteBuffer = rb3Var.f;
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
                    hq6 hq6Var = this.c0;
                    hq6Var.getClass();
                    Bundle bundle = new Bundle();
                    bundle.putByteArray("hdr10-plus-info", bArr);
                    hq6Var.setParameters(bundle);
                }
            } else if (Build.VERSION.SDK_INT >= 37) {
                byte[] bArr2 = im2.a;
                int remaining = byteBuffer.remaining();
                byte[] bArr3 = im2.d;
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
                        hq6 hq6Var2 = this.c0;
                        hq6Var2.getClass();
                        hq6Var2.setParameters(bundle2);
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
                                            hq6 hq6Var = this.c0;
                                            if (hq6Var != null && Build.VERSION.SDK_INT >= 35) {
                                                Bundle bundle = new Bundle();
                                                bundle.putInt("importance", Math.max(0, -this.N1));
                                                hq6Var.setParameters(bundle);
                                                return;
                                            }
                                            return;
                                        case 17:
                                            Surface surface = this.v1;
                                            T0(null);
                                            obj.getClass();
                                            ((zq6) obj).d(1, surface);
                                            return;
                                        case 18:
                                            if (this.F1 != null) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            o0a o0aVar = (o0a) obj;
                                            this.F1 = o0aVar;
                                            if (o0aVar == null) {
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
                                gsa gsaVar = (gsa) obj;
                                if (gsaVar.a != 0 && gsaVar.b != 0) {
                                    this.x1 = gsaVar;
                                    gmc gmcVar = this.r1;
                                    if (gmcVar != null) {
                                        Surface surface2 = this.v1;
                                        surface2.getClass();
                                        gmcVar.c(surface2, gsaVar);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            obj.getClass();
                            List list = (List) obj;
                            if (list.equals(ukc.a)) {
                                gmc gmcVar2 = this.r1;
                                if (gmcVar2 != null && gmcVar2.v()) {
                                    this.r1.t();
                                    return;
                                }
                                return;
                            }
                            this.u1 = list;
                            gmc gmcVar3 = this.r1;
                            if (gmcVar3 != null) {
                                gmcVar3.o(list);
                                return;
                            }
                            return;
                        }
                        obj.getClass();
                        int intValue = ((Integer) obj).intValue();
                        this.A1 = intValue;
                        gmc gmcVar4 = this.r1;
                        if (gmcVar4 != null) {
                            gmcVar4.j(intValue);
                            return;
                        }
                        alc alcVar = this.f1.b;
                        if (alcVar.i != intValue) {
                            alcVar.i = intValue;
                            alcVar.c(true);
                            return;
                        }
                        return;
                    }
                    obj.getClass();
                    int intValue2 = ((Integer) obj).intValue();
                    this.z1 = intValue2;
                    hq6 hq6Var2 = this.c0;
                    if (hq6Var2 != null) {
                        hq6Var2.i(intValue2);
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
            tkc tkcVar = (tkc) obj;
            this.R1 = tkcVar;
            gmc gmcVar5 = this.r1;
            if (gmcVar5 != null) {
                gmcVar5.s(tkcVar);
                return;
            }
            return;
        }
        T0(obj);
    }

    @Override
    public final void f() {
        gmc gmcVar = this.r1;
        if (gmcVar != null) {
            int i = this.t1;
            if (i != 0 && i != 1) {
                gmcVar.w();
                return;
            } else {
                this.t1 = 0;
                return;
            }
        }
        vkc vkcVar = this.f1;
        if (vkcVar.e == 0) {
            vkcVar.e = 1;
        }
    }

    @Override
    public final boolean f0(cr4 cr4Var) {
        gmc gmcVar = this.r1;
        if (gmcVar != null && !gmcVar.v()) {
            try {
                return this.r1.m(cr4Var);
            } catch (fmc e) {
                throw this.e(e, cr4Var, false, 7000);
            }
        }
        return true;
    }

    @Override
    public final void g0(Exception exc) {
        amd.d("MediaCodecVideoRenderer", "Video codec error", exc);
        pib pibVar = this.c1;
        Handler handler = (Handler) pibVar.b;
        if (handler != null) {
            handler.post(new bac(pibVar, exc, (byte) 25));
        }
    }

    @Override
    public final void h0(long j, long j2, String str) {
        String str2;
        boolean z;
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        pib pibVar = this.c1;
        Handler handler = (Handler) pibVar.b;
        if (handler != null) {
            str2 = str;
            handler.post(new k40(pibVar, str2, j, j2, (byte) 17));
        } else {
            str2 = str;
        }
        this.n1 = J0(str2);
        lq6 lq6Var = this.j0;
        lq6Var.getClass();
        boolean z2 = false;
        if (Build.VERSION.SDK_INT >= 29 && "video/x-vnd.on2.vp9".equals(lq6Var.b)) {
            MediaCodecInfo.CodecCapabilities codecCapabilities = lq6Var.d;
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
            lq6 lq6Var2 = this.j0;
            lq6Var2.getClass();
            if (lq6Var2.b.equals("video/av01")) {
                z2 = true;
            }
        }
        this.o1 = z2;
        R0();
    }

    @Override
    public final void i0(gm2 gm2Var) {
        pib pibVar = this.c1;
        Handler handler = (Handler) pibVar.b;
        if (handler != null) {
            handler.post(new bac(pibVar, gm2Var, (byte) 23));
        }
    }

    @Override
    public final void j0(String str) {
        pib pibVar = this.c1;
        Handler handler = (Handler) pibVar.b;
        if (handler != null) {
            handler.post(new bac(pibVar, str, (byte) 26));
        }
    }

    @Override
    public final vb3 k0(dm4 dm4Var) {
        vb3 k0 = super.k0(dm4Var);
        this.q1 = false;
        cr4 cr4Var = (cr4) dm4Var.c;
        cr4Var.getClass();
        pib pibVar = this.c1;
        Handler handler = (Handler) pibVar.b;
        if (handler != null) {
            handler.post(new tyb(pibVar, cr4Var, k0, (byte) 15));
        }
        wkc wkcVar = this.k1;
        if (wkcVar != null) {
            wkcVar.b();
        }
        return k0;
    }

    @Override
    public final String l() {
        return "MediaCodecVideoRenderer";
    }

    @Override
    public final void l0(cr4 cr4Var, MediaFormat mediaFormat) {
        int integer;
        int i;
        hq6 hq6Var = this.c0;
        if (hq6Var != null) {
            hq6Var.i(this.z1);
        }
        if (this.O1) {
            i = cr4Var.A;
            integer = cr4Var.B;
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
        float f = cr4Var.I;
        int i2 = cr4Var.G;
        if (i2 == 90 || i2 == 270) {
            f = 1.0f / f;
            int i3 = integer;
            integer = i;
            i = i3;
        }
        this.L1 = new hmc(f, i, integer);
        gmc gmcVar = this.r1;
        if (gmcVar != null && this.T1) {
            if (i > 0 && integer > 0) {
                br4 a = cr4Var.a();
                a.z = i;
                a.A = integer;
                a.H = f;
                cr4 cr4Var2 = new cr4(a);
                int i4 = this.t1;
                List list = this.u1;
                if (list == null) {
                    gs5 gs5Var = is5.b;
                    list = se9.e;
                }
                gmcVar.g(cr4Var2, this.P0.b, i4, list);
                this.t1 = 2;
            } else {
                return;
            }
        } else {
            float f2 = cr4Var.F;
            rm4 rm4Var = this.h1;
            rm4Var.f = f2;
            rm4Var.a.c();
            rm4Var.b.c();
            rm4Var.c = false;
            rm4Var.d = -9223372036854775807L;
            rm4Var.e = 0;
            rm4Var.c();
        }
        this.T1 = false;
    }

    @Override
    public final boolean n() {
        if (this.K0) {
            gmc gmcVar = this.r1;
            if (gmcVar == null || gmcVar.a()) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zq6.o():boolean");
    }

    @Override
    public final void o0() {
        gmc gmcVar = this.r1;
        if (gmcVar != null) {
            gmcVar.i();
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
    public final void p0(rb3 rb3Var) {
        ByteBuffer byteBuffer;
        int i;
        int i2;
        ByteBuffer byteBuffer2;
        boolean z;
        sn2 sn2Var;
        lq6 lq6Var = this.j0;
        lq6Var.getClass();
        String str = lq6Var.b;
        if (str.equals("video/av01") && (byteBuffer2 = rb3Var.c) != null) {
            cr4 cr4Var = this.d0;
            if (cr4Var != null && (sn2Var = cr4Var.L) != null && sn2Var.e > 8) {
                z = true;
            } else {
                z = false;
            }
            if (this.q1 && !byteBuffer2.isReadOnly()) {
                nz0.b(byteBuffer2, false);
            } else if (z && this.o1 && !byteBuffer2.isReadOnly()) {
                nz0.b(byteBuffer2, true);
            }
            m17 m17Var = this.i1;
            if (m17Var != null && rb3Var.isKeyFrame()) {
                int position = byteBuffer2.position();
                int limit = byteBuffer2.limit();
                byteBuffer2.limit(Math.min(limit, position + 500));
                ByteBuffer byteBuffer3 = (ByteBuffer) m17Var.b;
                byteBuffer3.clear();
                byteBuffer3.put(byteBuffer2);
                byteBuffer3.flip();
                byteBuffer2.position(position);
                byteBuffer2.limit(limit);
            }
        } else if (str.equals("video/hevc") && (byteBuffer = rb3Var.c) != null && this.q1 && !byteBuffer.isReadOnly()) {
            ByteBuffer byteBuffer4 = rb3Var.c;
            int position2 = byteBuffer4.position();
            int limit2 = byteBuffer4.limit();
            if (limit2 - position2 >= 4) {
                while (position2 < limit2) {
                    int a = dve.a(byteBuffer4, position2, limit2);
                    if (a == limit2 || (i = a + 3) >= limit2 || ((i2 = (byteBuffer4.get(i) & 126) >> 1) >= 0 && i2 <= 31)) {
                        break;
                    }
                    if (i2 == 39) {
                        int i3 = a + 5;
                        i = dve.a(byteBuffer4, i3, limit2);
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
        int U = U(rb3Var);
        if ((Build.VERSION.SDK_INT < 34 || (U & 32) == 0) && !this.O1) {
            this.E1++;
        }
    }

    @Override
    public final void q() {
        pib pibVar = this.c1;
        this.M1 = null;
        R0();
        this.y1 = false;
        this.Q1 = null;
        this.H1 = B0();
        try {
            super.q();
        } finally {
            pibVar.l(this.O0);
            pibVar.u(hmc.d);
        }
    }

    @Override
    public final void r(boolean z, boolean z2) {
        boolean z3;
        gmc gmcVar;
        this.O0 = new Object();
        zf9 zf9Var = this.d;
        zf9Var.getClass();
        boolean z4 = zf9Var.b;
        if (z4 && this.P1 == 0) {
            z3 = false;
        } else {
            z3 = true;
        }
        v2f.p(z3);
        if (this.O1 != z4) {
            this.O1 = z4;
            t0();
        }
        ob3 ob3Var = this.O0;
        pib pibVar = this.c1;
        Handler handler = (Handler) pibVar.b;
        if (handler != null) {
            handler.post(new vlc(pibVar, ob3Var, (byte) 0));
        }
        boolean z5 = this.s1;
        vkc vkcVar = this.f1;
        if (!z5) {
            if (this.u1 != null && this.r1 == null) {
                ro3 ro3Var = new ro3(this.a1, vkcVar);
                ro3Var.a = true;
                long j = this.j1;
                long j2 = -9223372036854775807L;
                if (j != -9223372036854775807L) {
                    j2 = -j;
                }
                ro3Var.c = j2;
                qmb qmbVar = this.h;
                qmbVar.getClass();
                ro3Var.g = qmbVar;
                v2f.p(!ro3Var.b);
                if (((al8) ro3Var.f) == null) {
                    ro3Var.f = new al8();
                }
                cl8 cl8Var = new cl8(ro3Var);
                ro3Var.b = true;
                if (1 >= cl8Var.p) {
                    cl8Var.p = 1;
                }
                SparseArray sparseArray = cl8Var.c;
                if (sparseArray.indexOfKey(0) >= 0) {
                    gmcVar = (gmc) sparseArray.get(0);
                } else {
                    yk8 yk8Var = new yk8(cl8Var, cl8Var.a);
                    cl8Var.g.add(yk8Var);
                    sparseArray.put(0, yk8Var);
                    gmcVar = yk8Var;
                }
                this.r1 = gmcVar;
            }
            this.s1 = true;
        }
        gmc gmcVar2 = this.r1;
        if (gmcVar2 != null) {
            gmcVar2.u(new nz3(this, (byte) 19));
            tkc tkcVar = this.R1;
            if (tkcVar != null) {
                this.r1.s(tkcVar);
            }
            if (this.v1 != null && !this.x1.equals(gsa.c)) {
                this.r1.c(this.v1, this.x1);
            }
            this.r1.j(this.A1);
            this.r1.e(this.a0);
            List list = this.u1;
            if (list != null) {
                this.r1.o(list);
            }
            this.t1 = !z2 ? 1 : 0;
            this.S0 = true;
            return;
        }
        qmb qmbVar2 = this.h;
        qmbVar2.getClass();
        vkcVar.k = qmbVar2;
        vkcVar.e(!z2 ? 1 : 0);
    }

    @Override
    public final boolean r0(long j, long j2, hq6 hq6Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, cr4 cr4Var) {
        boolean z3;
        rm4 rm4Var;
        hq6Var.getClass();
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
            rm4Var = this.h1;
            if (l == null || l.longValue() >= j3) {
                break;
            }
            priorityQueue.poll();
            rm4Var.b(1000 * l.longValue());
            if (l.longValue() >= this.x && !z3) {
                i4++;
            } else {
                i5++;
            }
        }
        Y0(i4, 0);
        this.O0.d += i5;
        rm4Var.b(j3 * 1000);
        gmc gmcVar = this.r1;
        if (gmcVar != null) {
            if (z && !z2) {
                X0(hq6Var, i);
                return true;
            }
            return gmcVar.l(j3, new wq6(this, hq6Var, i, j4));
        }
        int a = this.f1.a(j3, j, j2, this.P0.b, z, z2, rm4Var.a(), rm4Var.h, this.g1);
        pz0 pz0Var = this.g1;
        wkc wkcVar = this.k1;
        if (wkcVar != null && a != 5 && a != 4) {
            wkcVar.a(j3, pz0Var.a);
        }
        if (a != 0) {
            if (a != 1) {
                if (a != 2) {
                    if (a != 3) {
                        if (a != 4 && a != 5) {
                            jnb.g(String.valueOf(a));
                            return false;
                        }
                        return false;
                    }
                    X0(hq6Var, i);
                    Z0(pz0Var.a);
                    return true;
                }
                Trace.beginSection("dropVideoBuffer");
                hq6Var.c(i);
                Trace.endSection();
                Y0(0, 1);
                Z0(pz0Var.a);
                return true;
            }
            long j5 = pz0Var.b;
            long j6 = pz0Var.a;
            if (j5 == this.K1) {
                X0(hq6Var, i);
            } else {
                tkc tkcVar = this.R1;
                if (tkcVar != null) {
                    tkcVar.b(j4, j5, cr4Var, this.e0);
                }
                S0(hq6Var, i, j5);
            }
            Z0(j6);
            this.K1 = j5;
            return true;
        }
        this.h.getClass();
        long nanoTime = System.nanoTime();
        tkc tkcVar2 = this.R1;
        if (tkcVar2 != null) {
            tkcVar2.b(j4, nanoTime, cr4Var, this.e0);
        }
        S0(hq6Var, i, nanoTime);
        Z0(pz0Var.a);
        return true;
    }

    @Override
    public final void s(long j, boolean z, boolean z2) {
        gmc gmcVar = this.r1;
        if (gmcVar != null && !z) {
            gmcVar.n(true);
        }
        if (z2) {
            this.G1 = j;
        }
        super.s(j, z, z2);
        gmc gmcVar2 = this.r1;
        vkc vkcVar = this.f1;
        if (gmcVar2 == null) {
            vkcVar.b.b();
            vkcVar.f = -9223372036854775807L;
            vkcVar.e = Math.min(vkcVar.e, 1);
            vkcVar.h = -9223372036854775807L;
            vkcVar.m = false;
        }
        wkc wkcVar = this.k1;
        if (wkcVar != null) {
            wkcVar.b();
        }
        if (z) {
            gmc gmcVar3 = this.r1;
            if (gmcVar3 != null) {
                gmcVar3.q(false);
            } else {
                vkcVar.c(false);
            }
        }
        R0();
        this.D1 = 0;
    }

    @Override
    public final void t() {
        gmc gmcVar = this.r1;
        if (gmcVar != null && this.b1) {
            gmcVar.release();
        }
    }

    @Override
    public final void u0() {
        gmc gmcVar = this.r1;
        if (gmcVar != null) {
            gmcVar.i();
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
            wt2.C(this.X, null);
            this.X = null;
        } finally {
            this.s1 = false;
            this.S1 = -9223372036854775807L;
            this.q1 = false;
            ik8 ik8Var = this.w1;
            if (ik8Var != null) {
                ik8Var.release();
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
        gmc gmcVar = this.r1;
        if (gmcVar != null) {
            gmcVar.f();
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
        m17 m17Var = this.i1;
        if (m17Var != null) {
            m17Var.c = null;
            ByteBuffer byteBuffer = (ByteBuffer) m17Var.b;
            byteBuffer.position(byteBuffer.limit());
        }
    }

    @Override
    public final void x() {
        Q0();
        int i = this.J1;
        if (i != 0) {
            long j = this.I1;
            pib pibVar = this.c1;
            Handler handler = (Handler) pibVar.b;
            if (handler != null) {
                handler.post(new ulc(pibVar, j, i));
            }
            this.I1 = 0L;
            this.J1 = 0;
        }
        gmc gmcVar = this.r1;
        if (gmcVar != null) {
            gmcVar.d();
        } else {
            vkc vkcVar = this.f1;
            vkcVar.d = false;
            vkcVar.h = -9223372036854775807L;
            alc alcVar = vkcVar.b;
            alcVar.d = false;
            xkc xkcVar = alcVar.c;
            if (xkcVar != null) {
                xkcVar.b();
            }
            alcVar.a();
        }
        wkc wkcVar = this.k1;
        if (wkcVar != null) {
            wkcVar.b();
        }
    }

    @Override
    public final void y(cr4[] cr4VarArr, long j, long j2, r37 r37Var) {
        super.y(cr4VarArr, j, j2, r37Var);
        wkc wkcVar = this.k1;
        if (wkcVar != null) {
            wkcVar.b();
        }
    }
}
