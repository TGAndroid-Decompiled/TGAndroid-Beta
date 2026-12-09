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
public class xs6 extends ms6 {
    public static final int[] V1 = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};
    public static boolean W1;
    public static boolean X1;
    public int A1;
    public long B1;
    public int C1;
    public int D1;
    public int E1;
    public c3a F1;
    public long G1;
    public boolean H1;
    public long I1;
    public int J1;
    public long K1;
    public zoc L1;
    public zoc M1;
    public int N1;
    public boolean O1;
    public int P1;
    public ws6 Q1;
    public lnc R1;
    public long S1;
    public boolean T1;
    public int U1;
    public final Context a1;
    public final boolean b1;
    public final vec c1;
    public final byte d1;
    public final boolean e1;
    public final nnc f1;
    public final a01 g1;
    public final hn4 h1;
    public final i37 i1;
    public final long j1;
    public final onc k1;
    public final PriorityQueue l1;
    public zd0 m1;
    public boolean n1;
    public boolean o1;
    public boolean p1;
    public boolean q1;
    public yoc r1;
    public boolean s1;
    public int t1;
    public List u1;
    public Surface v1;
    public en8 w1;
    public dva x1;
    public boolean y1;
    public int z1;

    public xs6(defpackage.vs6 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xs6.<init>(vs6):void");
    }

    public static boolean J0(java.lang.String r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xs6.J0(java.lang.String):boolean");
    }

    public static int K0(defpackage.js6 r11, defpackage.ur4 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xs6.K0(js6, ur4):int");
    }

    public static List L0(Context context, ur4 ur4Var, boolean z, boolean z2) {
        List e;
        String str = ur4Var.t;
        if (str == null) {
            au5 au5Var = cu5.b;
            return mh9.e;
        }
        if (Build.VERSION.SDK_INT >= 26 && "video/dolby-vision".equals(str) && !cw5.b(context)) {
            String c = ss6.c(ur4Var);
            if (c == null) {
                au5 au5Var2 = cu5.b;
                e = mh9.e;
            } else {
                e = ss6.e(c, z, z2);
            }
            if (!e.isEmpty()) {
                return e;
            }
        }
        return ss6.g(ur4Var, z, z2);
    }

    public static int M0(js6 js6Var, ur4 ur4Var) {
        int i = ur4Var.u;
        List list = ur4Var.w;
        if (i != -1) {
            int size = list.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                i2 += ((byte[]) list.get(i3)).length;
            }
            return ur4Var.u + i2;
        }
        return K0(js6Var, ur4Var);
    }

    @Override
    public final boolean A0(defpackage.bc3 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xs6.A0(bc3):boolean");
    }

    @Override
    public final void B(long j, long j2) {
        yoc yocVar = this.r1;
        if (yocVar != null) {
            try {
                yocVar.q(j, j2);
            } catch (xoc e) {
                throw e(e, e.a, false, 7001);
            }
        }
        super.B(j, j2);
    }

    @Override
    public final boolean B0() {
        boolean z;
        if (this.E0) {
            ur4 ur4Var = this.d0;
            long j = this.I;
            if (j != -9223372036854775807L) {
                if (this.U0 + 1 + j <= Long.MAX_VALUE - (this.P0.c + j)) {
                    z = false;
                    if (this.F1 != null || this.H1 || this.O1 || ((ur4Var != null && ur4Var.v > 0) || z || this.P0.h != -9223372036854775807L)) {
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
    public final boolean C0(js6 js6Var) {
        return O0(js6Var);
    }

    @Override
    public final boolean D0() {
        js6 js6Var = this.j0;
        if (this.r1 != null && js6Var != null) {
            String str = js6Var.a;
            if (str.equals("c2.mtk.avc.decoder") || str.equals("c2.mtk.hevc.decoder") || str.equals("c2.mtk.vp9.decoder")) {
                return true;
            }
        }
        return super.D0();
    }

    @Override
    public final void E(float f, float f2) {
        super.E(f, f2);
        yoc yocVar = this.r1;
        if (yocVar != null) {
            yocVar.d(f);
        } else {
            this.f1.g(f);
        }
        onc oncVar = this.k1;
        if (oncVar != null) {
            oncVar.c(f);
        }
    }

    @Override
    public final int F0(ur4 ur4Var) {
        boolean z;
        boolean z2;
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = 0;
        if (!gm7.m(ur4Var.t)) {
            return j07.a(0, 0, 0, 0);
        }
        if (ur4Var.x != null) {
            z = true;
        } else {
            z = false;
        }
        Context context = this.a1;
        List L0 = L0(context, ur4Var, z, false);
        if (z && L0.isEmpty()) {
            L0 = L0(context, ur4Var, false, false);
        }
        if (L0.isEmpty()) {
            return j07.a(1, 0, 0, 0);
        }
        int i6 = ur4Var.X;
        if (i6 != 0 && i6 != 2) {
            return j07.a(2, 0, 0, 0);
        }
        js6 js6Var = (js6) L0.get(0);
        boolean e = js6Var.e(context, ur4Var);
        if (!e) {
            for (int i7 = 1; i7 < L0.size(); i7++) {
                js6 js6Var2 = (js6) L0.get(i7);
                if (js6Var2.e(context, ur4Var)) {
                    z2 = false;
                    e = true;
                    js6Var = js6Var2;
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
        if (js6Var.f(ur4Var)) {
            i2 = 16;
        } else {
            i2 = 8;
        }
        if (js6Var.g) {
            i3 = 64;
        } else {
            i3 = 0;
        }
        if (z2) {
            i4 = 128;
        } else {
            i4 = 0;
        }
        if (Build.VERSION.SDK_INT >= 26 && "video/dolby-vision".equals(ur4Var.t) && !cw5.b(context)) {
            i4 = 256;
        }
        if (e) {
            List L02 = L0(context, ur4Var, z, true);
            if (!L02.isEmpty()) {
                HashMap hashMap = ss6.a;
                ArrayList arrayList = new ArrayList(L02);
                Collections.sort(arrayList, new s01(new ns6(context, ur4Var, (byte) 0), (byte) 7));
                js6 js6Var3 = (js6) arrayList.get(0);
                if (js6Var3.e(context, ur4Var) && js6Var3.f(ur4Var)) {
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
    public final fc3 M(js6 js6Var, ur4 ur4Var, ur4 ur4Var2, boolean z) {
        byte b;
        int i;
        fc3 b2 = js6Var.b(ur4Var, ur4Var2);
        float f = ur4Var.F;
        float f2 = ur4Var2.F;
        int i2 = b2.e;
        zd0 zd0Var = this.m1;
        zd0Var.getClass();
        if (ur4Var2.A > zd0Var.a || ur4Var2.B > zd0Var.b) {
            i2 |= 256;
        }
        if (M0(js6Var, ur4Var2) > zd0Var.c) {
            i2 |= 64;
        }
        if (this.A1 != Integer.MIN_VALUE && (i = Build.VERSION.SDK_INT) < 31 && ((i != 30 || Build.MODEL.startsWith("MiTV")) && f != -1.0f && f2 != -1.0f && (!js6Var.f || !z))) {
            float max = Math.max(f2, f) / Math.min(f2, f);
            if (Math.abs(max - Math.round(max)) > 0.01f) {
                i2 |= 65536;
            }
        }
        int i3 = i2;
        String str = js6Var.a;
        if (i3 != 0) {
            b = 0;
        } else {
            b = b2.d;
        }
        return new fc3(str, ur4Var, ur4Var2, b, i3);
    }

    @Override
    public final is6 N(IllegalStateException illegalStateException, js6 js6Var) {
        Surface surface = this.v1;
        is6 is6Var = new is6(illegalStateException, js6Var);
        System.identityHashCode(surface);
        if (surface != null) {
            surface.isValid();
        }
        return is6Var;
    }

    public final android.view.Surface N0(defpackage.js6 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xs6.N0(js6):android.view.Surface");
    }

    public final boolean O0(js6 js6Var) {
        if (this.r1 == null) {
            Surface surface = this.v1;
            if ((surface == null || !surface.isValid()) && !V0(js6Var) && !W0(js6Var)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final boolean P0(bc3 bc3Var) {
        if (!m() && !bc3Var.isLastSample()) {
            long j = this.I;
            if (j != -9223372036854775807L && j - (bc3Var.e - this.P0.c) > 100000) {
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
            vec vecVar = this.c1;
            Handler handler = (Handler) vecVar.b;
            if (handler != null) {
                handler.post(new moc(vecVar, i, j));
            }
            this.C1 = 0;
            this.B1 = elapsedRealtime;
        }
    }

    public final void R0() {
        fs6 fs6Var;
        if (this.O1 && (fs6Var = this.c0) != null) {
            this.Q1 = new ws6(this, fs6Var);
            if (Build.VERSION.SDK_INT >= 33) {
                Bundle bundle = new Bundle();
                bundle.putInt("tunnel-peek", 1);
                fs6Var.setParameters(bundle);
            }
        }
    }

    public final void S0(fs6 fs6Var, int i, long j) {
        Surface surface;
        Trace.beginSection("releaseOutputBuffer");
        fs6Var.f(i, j);
        Trace.endSection();
        this.O0.e++;
        boolean z = false;
        this.D1 = 0;
        if (this.r1 == null) {
            zoc zocVar = this.L1;
            boolean equals = zocVar.equals(zoc.d);
            vec vecVar = this.c1;
            if (!equals && !zocVar.equals(this.M1)) {
                this.M1 = zocVar;
                vecVar.v(zocVar);
            }
            nnc nncVar = this.f1;
            if (nncVar.e != 3) {
                z = true;
            }
            nncVar.e = 3;
            nncVar.k.getClass();
            nncVar.g = wkc.T(SystemClock.elapsedRealtime());
            if (z && (surface = this.v1) != null) {
                vecVar.u(surface);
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
        vec vecVar = this.c1;
        if (surface2 != surface) {
            this.v1 = surface;
            yoc yocVar = this.r1;
            nnc nncVar = this.f1;
            if (yocVar == null) {
                nncVar.f(surface);
            }
            boolean z = false;
            this.y1 = false;
            byte b = this.n;
            fs6 fs6Var = this.c0;
            if (fs6Var != null) {
                if (this.r1 == null) {
                    js6 js6Var = this.j0;
                    js6Var.getClass();
                    if (O0(js6Var) && !this.n1) {
                        Surface N0 = N0(js6Var);
                        if (N0 != null) {
                            try {
                                fs6Var.k(N0);
                            } catch (Throwable th) {
                                th.printStackTrace();
                                throw new IllegalArgumentException(th);
                            }
                        } else if (Build.VERSION.SDK_INT >= 35) {
                            fs6Var.e();
                        } else {
                            bqb.b();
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
                zoc zocVar = this.M1;
                if (zocVar != null) {
                    vecVar.v(zocVar);
                }
            } else {
                this.M1 = null;
                yoc yocVar2 = this.r1;
                if (yocVar2 != null) {
                    yocVar2.l();
                }
            }
            if (b == 2) {
                yoc yocVar3 = this.r1;
                if (yocVar3 != null) {
                    yocVar3.r(z);
                } else {
                    nncVar.c(z);
                }
            }
            R0();
        } else if (surface != null) {
            zoc zocVar2 = this.M1;
            if (zocVar2 != null) {
                vecVar.v(zocVar2);
            }
            Surface surface3 = this.v1;
            if (surface3 != null && this.y1) {
                vecVar.u(surface3);
            }
        }
    }

    @Override
    public final int U(bc3 bc3Var) {
        if (Build.VERSION.SDK_INT >= 34) {
            if ((this.F1 != null || this.O1) && bc3Var.e < this.x && !P0(bc3Var)) {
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
        yb3 yb3Var = this.O0;
        if (z2) {
            int i3 = yb3Var.d + F;
            yb3Var.f += this.E1;
            yb3Var.d = i3 + i + i2;
        } else {
            yb3Var.j++;
            Y0(F + i, this.E1);
            this.O0.d += i2;
        }
        if (S()) {
            d0();
        }
        yoc yocVar = this.r1;
        if (yocVar != null) {
            yocVar.o(false);
        }
        return true;
    }

    @Override
    public final float V(float f, ur4 ur4Var, ur4[] ur4VarArr) {
        float f2;
        js6 js6Var;
        float f3 = -1.0f;
        for (ur4 ur4Var2 : ur4VarArr) {
            float f4 = ur4Var2.F;
            if (f4 != -1.0f) {
                f3 = Math.max(f3, f4);
            }
        }
        if (f3 == -1.0f && this.c0 != null) {
            hn4 hn4Var = this.h1;
            if (hn4Var.a() != -9223372036854775807L) {
                f3 = 1.0E9f / ((float) hn4Var.a());
            }
        }
        if (f3 == -1.0f) {
            f2 = -1.0f;
        } else {
            f2 = f3 * f;
        }
        if (this.F1 != null && (js6Var = this.j0) != null) {
            int i = ur4Var.A;
            int i2 = ur4Var.B;
            float f5 = -3.4028235E38f;
            if (js6Var.i) {
                float f6 = js6Var.l;
                if (f6 != -3.4028235E38f && js6Var.j == i && js6Var.k == i2) {
                    f5 = f6;
                } else {
                    f5 = 1024.0f;
                    if (!js6Var.g(i, i2, 1024.0d)) {
                        float f7 = 0.0f;
                        while (true) {
                            float f8 = f5 - f7;
                            if (Math.abs(f8) <= 5.0f) {
                                break;
                            }
                            float f9 = (f8 / 2.0f) + f7;
                            if (js6Var.g(i, i2, f9)) {
                                f7 = f9;
                            } else {
                                f5 = f9;
                            }
                        }
                        f5 = f7;
                    }
                    js6Var.l = f5;
                    js6Var.j = i;
                    js6Var.k = i2;
                }
            }
            if (f2 != -1.0f) {
                return Math.max(f2, f5);
            }
            return f5;
        }
        return f2;
    }

    public boolean V0(js6 js6Var) {
        if (Build.VERSION.SDK_INT >= 35 && js6Var.h) {
            return true;
        }
        return false;
    }

    @Override
    public final ArrayList W(ur4 ur4Var, boolean z) {
        boolean z2 = this.O1;
        Context context = this.a1;
        List L0 = L0(context, ur4Var, z, z2);
        HashMap hashMap = ss6.a;
        ArrayList arrayList = new ArrayList(L0);
        Collections.sort(arrayList, new s01(new ns6(context, ur4Var, (byte) 0), (byte) 7));
        return arrayList;
    }

    public boolean W0(js6 js6Var) {
        if (!this.O1 && !J0(js6Var.a)) {
            if (!js6Var.f || en8.b(this.a1)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void X0(fs6 fs6Var, int i) {
        Trace.beginSection("skipVideoBuffer");
        fs6Var.d(i);
        Trace.endSection();
        this.O0.f++;
    }

    public final void Y0(int i, int i2) {
        yb3 yb3Var = this.O0;
        yb3Var.h += i;
        int i3 = i + i2;
        yb3Var.g += i3;
        this.C1 += i3;
        int i4 = this.D1 + i3;
        this.D1 = i4;
        yb3Var.i = Math.max(i4, yb3Var.i);
        byte b = this.d1;
        if (b > 0 && this.C1 >= b) {
            Q0();
        }
    }

    @Override
    public final defpackage.dq Z(defpackage.js6 r25, defpackage.ur4 r26, android.media.MediaCrypto r27, float r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xs6.Z(js6, ur4, android.media.MediaCrypto, float):dq");
    }

    public final void Z0(long j) {
        yb3 yb3Var = this.O0;
        yb3Var.k += j;
        yb3Var.l++;
        this.I1 += j;
        this.J1++;
    }

    @Override
    public final void a0(bc3 bc3Var) {
        ByteBuffer byteBuffer = bc3Var.f;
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
                    fs6 fs6Var = this.c0;
                    fs6Var.getClass();
                    Bundle bundle = new Bundle();
                    bundle.putByteArray("hdr10-plus-info", bArr);
                    fs6Var.setParameters(bundle);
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
                        fs6 fs6Var2 = this.c0;
                        fs6Var2.getClass();
                        fs6Var2.setParameters(bundle2);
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
                                            fs6 fs6Var = this.c0;
                                            if (fs6Var != null && Build.VERSION.SDK_INT >= 35) {
                                                Bundle bundle = new Bundle();
                                                bundle.putInt("importance", Math.max(0, -this.N1));
                                                fs6Var.setParameters(bundle);
                                                return;
                                            }
                                            return;
                                        case 17:
                                            Surface surface = this.v1;
                                            T0(null);
                                            obj.getClass();
                                            ((xs6) obj).d(1, surface);
                                            return;
                                        case 18:
                                            if (this.F1 != null) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            c3a c3aVar = (c3a) obj;
                                            this.F1 = c3aVar;
                                            if (c3aVar == null) {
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
                                dva dvaVar = (dva) obj;
                                if (dvaVar.a != 0 && dvaVar.b != 0) {
                                    this.x1 = dvaVar;
                                    yoc yocVar = this.r1;
                                    if (yocVar != null) {
                                        Surface surface2 = this.v1;
                                        surface2.getClass();
                                        yocVar.c(surface2, dvaVar);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            obj.getClass();
                            List list = (List) obj;
                            if (list.equals(mnc.a)) {
                                yoc yocVar2 = this.r1;
                                if (yocVar2 != null && yocVar2.v()) {
                                    this.r1.u();
                                    return;
                                }
                                return;
                            }
                            this.u1 = list;
                            yoc yocVar3 = this.r1;
                            if (yocVar3 != null) {
                                yocVar3.p(list);
                                return;
                            }
                            return;
                        }
                        obj.getClass();
                        int intValue = ((Integer) obj).intValue();
                        this.A1 = intValue;
                        yoc yocVar4 = this.r1;
                        if (yocVar4 != null) {
                            yocVar4.k(intValue);
                            return;
                        }
                        snc sncVar = this.f1.b;
                        if (sncVar.i != intValue) {
                            sncVar.i = intValue;
                            sncVar.c(true);
                            return;
                        }
                        return;
                    }
                    obj.getClass();
                    int intValue2 = ((Integer) obj).intValue();
                    this.z1 = intValue2;
                    fs6 fs6Var2 = this.c0;
                    if (fs6Var2 != null) {
                        fs6Var2.j(intValue2);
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
            lnc lncVar = (lnc) obj;
            this.R1 = lncVar;
            yoc yocVar5 = this.r1;
            if (yocVar5 != null) {
                yocVar5.t(lncVar);
                return;
            }
            return;
        }
        T0(obj);
    }

    @Override
    public final void f() {
        yoc yocVar = this.r1;
        if (yocVar != null) {
            int i = this.t1;
            if (i != 0 && i != 1) {
                yocVar.w();
                return;
            } else {
                this.t1 = 0;
                return;
            }
        }
        nnc nncVar = this.f1;
        if (nncVar.e == 0) {
            nncVar.e = 1;
        }
    }

    @Override
    public final boolean f0(ur4 ur4Var) {
        yoc yocVar = this.r1;
        if (yocVar != null && !yocVar.v()) {
            try {
                return this.r1.n(ur4Var);
            } catch (xoc e) {
                throw this.e(e, ur4Var, false, 7000);
            }
        }
        return true;
    }

    @Override
    public final void g0(Exception exc) {
        ood.d("MediaCodecVideoRenderer", "Video codec error", exc);
        vec vecVar = this.c1;
        Handler handler = (Handler) vecVar.b;
        if (handler != null) {
            handler.post(new rjc(vecVar, exc, (byte) 16));
        }
    }

    @Override
    public final void h0(long j, long j2, String str) {
        String str2;
        boolean z;
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        vec vecVar = this.c1;
        Handler handler = (Handler) vecVar.b;
        if (handler != null) {
            str2 = str;
            handler.post(new v40(vecVar, str2, j, j2, (byte) 17));
        } else {
            str2 = str;
        }
        this.n1 = J0(str2);
        js6 js6Var = this.j0;
        js6Var.getClass();
        boolean z2 = false;
        if (Build.VERSION.SDK_INT >= 29 && "video/x-vnd.on2.vp9".equals(js6Var.b)) {
            MediaCodecInfo.CodecCapabilities codecCapabilities = js6Var.d;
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
            js6 js6Var2 = this.j0;
            js6Var2.getClass();
            if (js6Var2.b.equals("video/av01")) {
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
        vec vecVar = this.c1;
        Handler handler = (Handler) vecVar.b;
        if (handler != null) {
            handler.post(new rjc(vecVar, pm2Var, (byte) 14));
        }
    }

    @Override
    public final void j0(String str) {
        vec vecVar = this.c1;
        Handler handler = (Handler) vecVar.b;
        if (handler != null) {
            handler.post(new rjc(vecVar, str, (byte) 17));
        }
    }

    @Override
    public final fc3 k0(dq4 dq4Var) {
        fc3 k0 = super.k0(dq4Var);
        this.q1 = false;
        ur4 ur4Var = (ur4) dq4Var.c;
        ur4Var.getClass();
        vec vecVar = this.c1;
        Handler handler = (Handler) vecVar.b;
        if (handler != null) {
            handler.post(new izb(vecVar, ur4Var, k0, (byte) 17));
        }
        onc oncVar = this.k1;
        if (oncVar != null) {
            oncVar.b();
        }
        return k0;
    }

    @Override
    public final void l0(ur4 ur4Var, MediaFormat mediaFormat) {
        int integer;
        int i;
        fs6 fs6Var = this.c0;
        if (fs6Var != null) {
            fs6Var.j(this.z1);
        }
        if (this.O1) {
            i = ur4Var.A;
            integer = ur4Var.B;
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
        float f = ur4Var.I;
        int i2 = ur4Var.G;
        if (i2 == 90 || i2 == 270) {
            f = 1.0f / f;
            int i3 = integer;
            integer = i;
            i = i3;
        }
        this.L1 = new zoc(f, i, integer);
        yoc yocVar = this.r1;
        if (yocVar != null && this.T1) {
            if (i > 0 && integer > 0) {
                tr4 a = ur4Var.a();
                a.z = i;
                a.A = integer;
                a.H = f;
                ur4 ur4Var2 = new ur4(a);
                int i4 = this.t1;
                List list = this.u1;
                if (list == null) {
                    au5 au5Var = cu5.b;
                    list = mh9.e;
                }
                yocVar.h(ur4Var2, this.P0.b, i4, list);
                this.t1 = 2;
            } else {
                return;
            }
        } else {
            float f2 = ur4Var.F;
            hn4 hn4Var = this.h1;
            hn4Var.f = f2;
            hn4Var.a.c();
            hn4Var.b.c();
            hn4Var.c = false;
            hn4Var.d = -9223372036854775807L;
            hn4Var.e = 0;
            hn4Var.c();
        }
        this.T1 = false;
    }

    @Override
    public final boolean n() {
        if (this.K0) {
            yoc yocVar = this.r1;
            if (yocVar == null || yocVar.a()) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xs6.o():boolean");
    }

    @Override
    public final void o0() {
        yoc yocVar = this.r1;
        if (yocVar != null) {
            yocVar.j();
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
    public final void p0(bc3 bc3Var) {
        ByteBuffer byteBuffer;
        int i;
        int i2;
        ByteBuffer byteBuffer2;
        boolean z;
        bo2 bo2Var;
        js6 js6Var = this.j0;
        js6Var.getClass();
        String str = js6Var.b;
        if (str.equals("video/av01") && (byteBuffer2 = bc3Var.c) != null) {
            ur4 ur4Var = this.d0;
            if (ur4Var != null && (bo2Var = ur4Var.L) != null && bo2Var.e > 8) {
                z = true;
            } else {
                z = false;
            }
            if (this.q1 && !byteBuffer2.isReadOnly()) {
                yz0.b(byteBuffer2, false);
            } else if (z && this.o1 && !byteBuffer2.isReadOnly()) {
                yz0.b(byteBuffer2, true);
            }
            i37 i37Var = this.i1;
            if (i37Var != null && bc3Var.isKeyFrame()) {
                int position = byteBuffer2.position();
                int limit = byteBuffer2.limit();
                byteBuffer2.limit(Math.min(limit, position + 500));
                ByteBuffer byteBuffer3 = (ByteBuffer) i37Var.b;
                byteBuffer3.clear();
                byteBuffer3.put(byteBuffer2);
                byteBuffer3.flip();
                byteBuffer2.position(position);
                byteBuffer2.limit(limit);
            }
        } else if (str.equals("video/hevc") && (byteBuffer = bc3Var.c) != null && this.q1 && !byteBuffer.isReadOnly()) {
            ByteBuffer byteBuffer4 = bc3Var.c;
            int position2 = byteBuffer4.position();
            int limit2 = byteBuffer4.limit();
            if (limit2 - position2 >= 4) {
                while (position2 < limit2) {
                    int a = uxe.a(byteBuffer4, position2, limit2);
                    if (a == limit2 || (i = a + 3) >= limit2 || ((i2 = (byteBuffer4.get(i) & 126) >> 1) >= 0 && i2 <= 31)) {
                        break;
                    }
                    if (i2 == 39) {
                        int i3 = a + 5;
                        i = uxe.a(byteBuffer4, i3, limit2);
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
        int U = U(bc3Var);
        if ((Build.VERSION.SDK_INT < 34 || (U & 32) == 0) && !this.O1) {
            this.E1++;
        }
    }

    @Override
    public final void q() {
        vec vecVar = this.c1;
        this.M1 = null;
        R0();
        this.y1 = false;
        this.Q1 = null;
        this.H1 = B0();
        try {
            super.q();
        } finally {
            vecVar.n(this.O0);
            vecVar.v(zoc.d);
        }
    }

    @Override
    public final void r(boolean z, boolean z2) {
        boolean z3;
        yoc yocVar;
        this.O0 = new Object();
        ti9 ti9Var = this.d;
        ti9Var.getClass();
        boolean z4 = ti9Var.b;
        if (z4 && this.P1 == 0) {
            z3 = false;
        } else {
            z3 = true;
        }
        p5f.p(z3);
        if (this.O1 != z4) {
            this.O1 = z4;
            t0();
        }
        yb3 yb3Var = this.O0;
        vec vecVar = this.c1;
        Handler handler = (Handler) vecVar.b;
        if (handler != null) {
            handler.post(new noc(vecVar, yb3Var, (byte) 0));
        }
        boolean z5 = this.s1;
        nnc nncVar = this.f1;
        if (!z5) {
            if (this.u1 != null && this.r1 == null) {
                bp3 bp3Var = new bp3(this.a1, nncVar);
                bp3Var.a = true;
                long j = this.j1;
                long j2 = -9223372036854775807L;
                if (j != -9223372036854775807L) {
                    j2 = -j;
                }
                bp3Var.c = j2;
                ipb ipbVar = this.h;
                ipbVar.getClass();
                bp3Var.g = ipbVar;
                p5f.p(!bp3Var.b);
                if (((wn8) bp3Var.f) == null) {
                    bp3Var.f = new wn8();
                }
                yn8 yn8Var = new yn8(bp3Var);
                bp3Var.b = true;
                if (1 >= yn8Var.p) {
                    yn8Var.p = 1;
                }
                SparseArray sparseArray = yn8Var.c;
                if (sparseArray.indexOfKey(0) >= 0) {
                    yocVar = (yoc) sparseArray.get(0);
                } else {
                    un8 un8Var = new un8(yn8Var, yn8Var.a);
                    yn8Var.g.add(un8Var);
                    sparseArray.put(0, un8Var);
                    yocVar = un8Var;
                }
                this.r1 = yocVar;
            }
            this.s1 = true;
        }
        yoc yocVar2 = this.r1;
        if (yocVar2 != null) {
            yocVar2.f(new tm4(this, (byte) 15));
            lnc lncVar = this.R1;
            if (lncVar != null) {
                this.r1.t(lncVar);
            }
            if (this.v1 != null && !this.x1.equals(dva.c)) {
                this.r1.c(this.v1, this.x1);
            }
            this.r1.k(this.A1);
            this.r1.d(this.a0);
            List list = this.u1;
            if (list != null) {
                this.r1.p(list);
            }
            this.t1 = !z2 ? 1 : 0;
            this.S0 = true;
            return;
        }
        ipb ipbVar2 = this.h;
        ipbVar2.getClass();
        nncVar.k = ipbVar2;
        nncVar.e(!z2 ? 1 : 0);
    }

    @Override
    public final boolean r0(long j, long j2, fs6 fs6Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, ur4 ur4Var) {
        boolean z3;
        hn4 hn4Var;
        fs6Var.getClass();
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
            hn4Var = this.h1;
            if (l == null || l.longValue() >= j3) {
                break;
            }
            priorityQueue.poll();
            hn4Var.b(1000 * l.longValue());
            if (l.longValue() >= this.x && !z3) {
                i4++;
            } else {
                i5++;
            }
        }
        Y0(i4, 0);
        this.O0.d += i5;
        hn4Var.b(j3 * 1000);
        yoc yocVar = this.r1;
        if (yocVar != null) {
            if (z && !z2) {
                X0(fs6Var, i);
                return true;
            }
            return yocVar.m(j3, new us6(this, fs6Var, i, j4));
        }
        int a = this.f1.a(j3, j, j2, this.P0.b, z, z2, hn4Var.a(), hn4Var.h, this.g1);
        a01 a01Var = this.g1;
        onc oncVar = this.k1;
        if (oncVar != null && a != 5 && a != 4) {
            oncVar.a(j3, a01Var.a);
        }
        if (a != 0) {
            if (a != 1) {
                if (a != 2) {
                    if (a != 3) {
                        if (a != 4 && a != 5) {
                            bqb.d(String.valueOf(a));
                            return false;
                        }
                        return false;
                    }
                    X0(fs6Var, i);
                    Z0(a01Var.a);
                    return true;
                }
                Trace.beginSection("dropVideoBuffer");
                fs6Var.d(i);
                Trace.endSection();
                Y0(0, 1);
                Z0(a01Var.a);
                return true;
            }
            long j5 = a01Var.b;
            long j6 = a01Var.a;
            if (j5 == this.K1) {
                X0(fs6Var, i);
            } else {
                lnc lncVar = this.R1;
                if (lncVar != null) {
                    lncVar.b(j4, j5, ur4Var, this.e0);
                }
                S0(fs6Var, i, j5);
            }
            Z0(j6);
            this.K1 = j5;
            return true;
        }
        this.h.getClass();
        long nanoTime = System.nanoTime();
        lnc lncVar2 = this.R1;
        if (lncVar2 != null) {
            lncVar2.b(j4, nanoTime, ur4Var, this.e0);
        }
        S0(fs6Var, i, nanoTime);
        Z0(a01Var.a);
        return true;
    }

    @Override
    public final void s(long j, boolean z, boolean z2) {
        yoc yocVar = this.r1;
        if (yocVar != null && !z) {
            yocVar.o(true);
        }
        if (z2) {
            this.G1 = j;
        }
        super.s(j, z, z2);
        yoc yocVar2 = this.r1;
        nnc nncVar = this.f1;
        if (yocVar2 == null) {
            nncVar.b.b();
            nncVar.f = -9223372036854775807L;
            nncVar.e = Math.min(nncVar.e, 1);
            nncVar.h = -9223372036854775807L;
            nncVar.m = false;
        }
        onc oncVar = this.k1;
        if (oncVar != null) {
            oncVar.b();
        }
        if (z) {
            yoc yocVar3 = this.r1;
            if (yocVar3 != null) {
                yocVar3.r(false);
            } else {
                nncVar.c(false);
            }
        }
        R0();
        this.D1 = 0;
    }

    @Override
    public final void t() {
        yoc yocVar = this.r1;
        if (yocVar != null && this.b1) {
            yocVar.release();
        }
    }

    @Override
    public final void u0() {
        yoc yocVar = this.r1;
        if (yocVar != null) {
            yocVar.j();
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
            lu2.C(this.X, null);
            this.X = null;
        } finally {
            this.s1 = false;
            this.S1 = -9223372036854775807L;
            this.q1 = false;
            en8 en8Var = this.w1;
            if (en8Var != null) {
                en8Var.release();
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
        yoc yocVar = this.r1;
        if (yocVar != null) {
            yocVar.g();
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
        i37 i37Var = this.i1;
        if (i37Var != null) {
            i37Var.c = null;
            ByteBuffer byteBuffer = (ByteBuffer) i37Var.b;
            byteBuffer.position(byteBuffer.limit());
        }
    }

    @Override
    public final void x() {
        Q0();
        int i = this.J1;
        if (i != 0) {
            long j = this.I1;
            vec vecVar = this.c1;
            Handler handler = (Handler) vecVar.b;
            if (handler != null) {
                handler.post(new moc(vecVar, j, i));
            }
            this.I1 = 0L;
            this.J1 = 0;
        }
        yoc yocVar = this.r1;
        if (yocVar != null) {
            yocVar.e();
        } else {
            nnc nncVar = this.f1;
            nncVar.d = false;
            nncVar.h = -9223372036854775807L;
            snc sncVar = nncVar.b;
            sncVar.d = false;
            pnc pncVar = sncVar.c;
            if (pncVar != null) {
                pncVar.b();
            }
            sncVar.a();
        }
        onc oncVar = this.k1;
        if (oncVar != null) {
            oncVar.b();
        }
    }

    @Override
    public final void y(ur4[] ur4VarArr, long j, long j2, n57 n57Var) {
        super.y(ur4VarArr, j, j2, n57Var);
        onc oncVar = this.k1;
        if (oncVar != null) {
            oncVar.b();
        }
    }
}
