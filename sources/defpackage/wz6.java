package defpackage;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import j$.util.Objects;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
public class wz6 extends c07 implements tz6 {
    public final Context d1;
    public final la7 e1;
    public final r60 f1;
    public final pv6 g1;
    public final AtomicBoolean h1;
    public int i1;
    public boolean j1;
    public boolean k1;
    public gx4 l1;
    public gx4 m1;
    public long n1;
    public boolean o1;
    public boolean p1;
    public boolean q1;
    public boolean r1;
    public int s1;
    public boolean t1;
    public long u1;
    public long v1;
    public boolean w1;

    public wz6(Context context, uz6 uz6Var, Handler handler, sd4 sd4Var, r60 r60Var) {
        super(context.getApplicationContext(), 1, uz6Var);
        pv6 pv6Var;
        if (Build.VERSION.SDK_INT >= 35) {
            pv6Var = new pv6();
        } else {
            pv6Var = null;
        }
        this.d1 = context.getApplicationContext();
        this.f1 = r60Var;
        this.g1 = pv6Var;
        this.s1 = -1000;
        this.e1 = new la7(handler, sd4Var);
        this.h1 = new AtomicBoolean();
        this.u1 = -9223372036854775807L;
        this.v1 = -9223372036854775807L;
        this.w1 = false;
    }

    public static zp9 L0(gx4 gx4Var, boolean z, r60 r60Var) {
        zz6 zz6Var;
        if (gx4Var.t == null) {
            zv4 zv4Var = x06.b;
            return zp9.e;
        }
        if (((uf3) r60Var).j(gx4Var) != 0) {
            List e = i07.e("audio/raw", false, false);
            if (e.isEmpty()) {
                zz6Var = null;
            } else {
                zz6Var = (zz6) e.get(0);
            }
            if (zz6Var != null) {
                return x06.u(zz6Var);
            }
        }
        return i07.g(gx4Var, z, false);
    }

    @Override
    public final boolean E0(gx4 gx4Var) {
        gr9 gr9Var = this.d;
        gr9Var.getClass();
        if (gr9Var.a != 0) {
            int J0 = J0(gx4Var);
            if ((J0 & 512) != 0) {
                gr9 gr9Var2 = this.d;
                gr9Var2.getClass();
                if (gr9Var2.a == 2 || (J0 & 1024) != 0 || (gx4Var.R == 0 && gx4Var.S == 0)) {
                    return true;
                }
            }
        }
        if (((uf3) this.f1).j(gx4Var) != 0) {
            return true;
        }
        return false;
    }

    @Override
    public final int F0(defpackage.gx4 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wz6.F0(gx4):int");
    }

    public final int J0(gx4 gx4Var) {
        d30 a;
        int i;
        uf3 uf3Var = (uf3) this.f1;
        if (uf3Var.a0) {
            a = d30.d;
        } else {
            h30 b = ((g70) uf3Var.r).b(uf3Var.i(gx4Var));
            ?? obj = new Object();
            obj.a = b.a;
            obj.b = b.b;
            obj.c = b.c;
            a = obj.a();
        }
        if (!a.a) {
            return 0;
        }
        if (a.b) {
            i = 1536;
        } else {
            i = 512;
        }
        if (a.c) {
            return i | 2048;
        }
        return i;
    }

    public final int K0(zz6 zz6Var, gx4 gx4Var) {
        if ("OMX.google.raw.decoder".equals(zz6Var.a) && Build.VERSION.SDK_INT == 23 && !swc.T(this.d1)) {
            return -1;
        }
        return gx4Var.u;
    }

    @Override
    public df3 M(zz6 zz6Var, gx4 gx4Var, gx4 gx4Var2, boolean z) {
        byte b;
        df3 b2 = zz6Var.b(gx4Var, gx4Var2);
        int i = b2.e;
        if (this.a0 == null && E0(gx4Var2)) {
            i |= 32768;
        }
        if (K0(zz6Var, gx4Var2) > this.i1) {
            i |= 64;
        }
        int i2 = i;
        String str = zz6Var.a;
        if (i2 != 0) {
            b = 0;
        } else {
            b = b2.d;
        }
        return new df3(str, gx4Var, gx4Var2, b, i2);
    }

    public final void M0() {
        l();
        long h = ((uf3) this.f1).h();
        if (h != Long.MIN_VALUE) {
            if (!this.o1) {
                h = Math.max(this.n1, h);
            }
            this.n1 = h;
            this.o1 = false;
        }
    }

    @Override
    public final ArrayList W(gx4 gx4Var, boolean z) {
        zp9 L0 = L0(gx4Var, z, this.f1);
        HashMap hashMap = i07.a;
        ArrayList arrayList = new ArrayList(L0);
        Collections.sort(arrayList, new g21(new d07(this.d1, gx4Var, (byte) 0), (byte) 7));
        return arrayList;
    }

    @Override
    public final long X(long j, long j2, boolean z) {
        boolean z2;
        float f;
        uf3 uf3Var = (uf3) this.f1;
        if (uf3Var.n() && this.u1 != -9223372036854775807L) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!this.t1) {
            if (z2 || this.N0) {
                return 1000000L;
            }
        } else {
            long g = uf3Var.g();
            if (this.r1 && z2 && g != -9223372036854775807L) {
                float min = (float) Math.min(g, this.u1 - j);
                if (j() != null) {
                    f = j().a;
                } else {
                    f = 1.0f;
                }
                return Math.max(10000L, (min / f) / 2.0f);
            }
        }
        return 10000L;
    }

    @Override
    public final defpackage.fr Z(defpackage.zz6 r17, defpackage.gx4 r18, android.media.MediaCrypto r19, float r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wz6.Z(zz6, gx4, android.media.MediaCrypto, float):fr");
    }

    @Override
    public final void a0(ze3 ze3Var) {
        gx4 gx4Var;
        cm2 cm2Var;
        if (Build.VERSION.SDK_INT >= 29 && (gx4Var = ze3Var.a) != null && Objects.equals(gx4Var.t, "audio/opus") && this.A0) {
            ByteBuffer byteBuffer = ze3Var.f;
            byteBuffer.getClass();
            gx4 gx4Var2 = ze3Var.a;
            gx4Var2.getClass();
            int i = gx4Var2.R;
            if (byteBuffer.remaining() == 8) {
                int i2 = (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / 1000000000);
                uf3 uf3Var = (uf3) this.f1;
                e70 e70Var = uf3Var.t;
                if (e70Var != null && e70Var.c() && (cm2Var = uf3Var.p) != null && ((k30) cm2Var.e).k) {
                    uf3Var.t.d(i, i2);
                }
            }
        }
    }

    @Override
    public final void b(ov8 ov8Var) {
        ((uf3) this.f1).C(ov8Var);
    }

    @Override
    public final void d(int i, Object obj) {
        ov8 ov8Var;
        pv6 pv6Var;
        r60 r60Var = this.f1;
        if (i != 2) {
            if (i != 3) {
                if (i != 6) {
                    if (i != 12) {
                        if (i != 16) {
                            if (i != 9) {
                                if (i != 10) {
                                    if (i != 19) {
                                        if (i != 20) {
                                            super.d(i, obj);
                                            return;
                                        }
                                        obj.getClass();
                                        ((uf3) r60Var).y((l30) obj);
                                        return;
                                    }
                                    obj.getClass();
                                    int intValue = ((Integer) obj).intValue();
                                    uf3 uf3Var = (uf3) r60Var;
                                    if (intValue == 0 || intValue == -1) {
                                        intValue = -1;
                                    }
                                    if (uf3Var.X != intValue) {
                                        uf3Var.X = intValue;
                                        uf3Var.v();
                                        return;
                                    }
                                    return;
                                }
                                obj.getClass();
                                int intValue2 = ((Integer) obj).intValue();
                                ((uf3) r60Var).z(intValue2);
                                if (Build.VERSION.SDK_INT >= 35 && (pv6Var = this.g1) != null) {
                                    pv6Var.d(intValue2);
                                    return;
                                }
                                return;
                            }
                            obj.getClass();
                            uf3 uf3Var2 = (uf3) r60Var;
                            uf3Var2.y = ((Boolean) obj).booleanValue();
                            if (uf3Var2.E()) {
                                ov8Var = ov8.d;
                            } else {
                                ov8Var = uf3Var2.x;
                            }
                            tf3 tf3Var = new tf3(ov8Var, -9223372036854775807L, -9223372036854775807L);
                            if (uf3Var2.p()) {
                                uf3Var2.v = tf3Var;
                                return;
                            } else {
                                uf3Var2.w = tf3Var;
                                return;
                            }
                        }
                        obj.getClass();
                        this.s1 = ((Integer) obj).intValue();
                        vz6 vz6Var = this.f0;
                        if (vz6Var != null && Build.VERSION.SDK_INT >= 35) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("importance", Math.max(0, -this.s1));
                            vz6Var.setParameters(bundle);
                            return;
                        }
                        return;
                    }
                    AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
                    uf3 uf3Var3 = (uf3) r60Var;
                    uf3Var3.W = audioDeviceInfo;
                    e70 e70Var = uf3Var3.t;
                    if (e70Var != null) {
                        e70Var.a.setPreferredDevice(audioDeviceInfo);
                        return;
                    }
                    return;
                }
                pd0 pd0Var = (pd0) obj;
                pd0Var.getClass();
                ((uf3) r60Var).A(pd0Var);
                return;
            }
            e20 e20Var = (e20) obj;
            e20Var.getClass();
            uf3 uf3Var4 = (uf3) r60Var;
            if (!uf3Var4.u.equals(e20Var)) {
                uf3Var4.u = e20Var;
                if (!uf3Var4.Y) {
                    uf3Var4.v();
                    return;
                }
                return;
            }
            return;
        }
        obj.getClass();
        float floatValue = ((Float) obj).floatValue();
        uf3 uf3Var5 = (uf3) r60Var;
        if (uf3Var5.K != floatValue) {
            uf3Var5.K = floatValue;
            if (uf3Var5.p()) {
                uf3Var5.t.a.setVolume(uf3Var5.K);
            }
        }
    }

    @Override
    public final void g0(Exception exc) {
        b2e.e("MediaCodecAudioRenderer", "Audio codec error", exc);
        la7 la7Var = this.e1;
        Handler handler = (Handler) la7Var.b;
        if (handler != null) {
            handler.post(new c60(la7Var, exc, (byte) 0));
        }
    }

    @Override
    public final void h0(long j, long j2, String str) {
        la7 la7Var = this.e1;
        Handler handler = (Handler) la7Var.b;
        if (handler != null) {
            handler.post(new g60(la7Var, str, j, j2, (byte) 0));
        }
    }

    @Override
    public final String i() {
        return "MediaCodecAudioRenderer";
    }

    @Override
    public final void i0(ep2 ep2Var) {
        la7 la7Var = this.e1;
        Handler handler = (Handler) la7Var.b;
        if (handler != null) {
            handler.post(new a30(la7Var, ep2Var, (byte) 4));
        }
    }

    @Override
    public final ov8 j() {
        return ((uf3) this.f1).x;
    }

    @Override
    public final void j0(String str) {
        la7 la7Var = this.e1;
        Handler handler = (Handler) la7Var.b;
        if (handler != null) {
            handler.post(new a30(la7Var, str, (byte) 3));
        }
    }

    @Override
    public final df3 k0(yi4 yi4Var) {
        gx4 gx4Var = (gx4) yi4Var.c;
        gx4Var.getClass();
        this.l1 = gx4Var;
        df3 k0 = super.k0(yi4Var);
        la7 la7Var = this.e1;
        Handler handler = (Handler) la7Var.b;
        if (handler != null) {
            handler.post(new z47(la7Var, gx4Var, k0, (byte) 12));
        }
        return k0;
    }

    @Override
    public final boolean l() {
        if (this.N0) {
            uf3 uf3Var = (uf3) this.f1;
            if (uf3Var.p()) {
                if (uf3Var.O && !uf3Var.n()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void l0(gx4 gx4Var, MediaFormat mediaFormat) {
        int i;
        boolean z;
        int integer;
        gx4 gx4Var2 = this.m1;
        boolean z2 = true;
        u06 u06Var = null;
        if (gx4Var2 != null) {
            gx4Var = gx4Var2;
        } else if (this.f0 != null) {
            mediaFormat.getClass();
            String str = gx4Var.t;
            int i2 = gx4Var.N;
            if ("audio/raw".equals(str)) {
                i = gx4Var.Q;
            } else if (Build.VERSION.SDK_INT >= 24 && mediaFormat.containsKey("pcm-encoding")) {
                i = mediaFormat.getInteger("pcm-encoding");
            } else if (mediaFormat.containsKey("v-bits-per-sample")) {
                i = swc.H(mediaFormat.getInteger("v-bits-per-sample"), ByteOrder.LITTLE_ENDIAN);
            } else {
                i = 2;
            }
            int integer2 = mediaFormat.getInteger("channel-count");
            int i3 = gx4Var.O;
            if (i3 == -1 || i2 != integer2) {
                i3 = -1;
            }
            if (mediaFormat.containsKey("channel-mask") && (integer = mediaFormat.getInteger("channel-mask")) != 0 && Integer.bitCount(integer) == integer2) {
                i3 = integer;
            }
            fx4 fx4Var = new fx4();
            fx4Var.s = lt7.n("audio/raw");
            fx4Var.P = i;
            fx4Var.Q = gx4Var.R;
            fx4Var.R = gx4Var.S;
            fx4Var.l = gx4Var.m;
            fx4Var.a = gx4Var.a;
            fx4Var.b = gx4Var.b;
            fx4Var.c = x06.q(gx4Var.c);
            fx4Var.d = gx4Var.d;
            fx4Var.e = gx4Var.e;
            fx4Var.f = gx4Var.f;
            fx4Var.M = integer2;
            fx4Var.N = i3;
            fx4Var.O = mediaFormat.getInteger("sample-rate");
            gx4Var = new gx4(fx4Var);
            boolean z3 = this.j1;
            int i4 = gx4Var.N;
            if (z3 && i4 == 6 && i2 < 6) {
                if (i2 >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                tjf.c(i2, "Invalid initialCapacity: %s", z);
                int[] iArr = new int[i2];
                int i5 = 0;
                int i6 = 0;
                while (i5 < i2) {
                    int i7 = i6 + 1;
                    if (i7 > iArr.length) {
                        int length = iArr.length;
                        if (i7 >= 0) {
                            int i8 = length + (length >> 1) + 1;
                            if (i8 < i7) {
                                i8 = Integer.highestOneBit(i6) << 1;
                            }
                            if (i8 < 0) {
                                i8 = Integer.MAX_VALUE;
                            }
                            iArr = Arrays.copyOf(iArr, i8);
                        } else {
                            rs7.h("cannot store more than MAX_VALUE elements");
                            return;
                        }
                    }
                    int[] iArr2 = iArr;
                    iArr[i6] = i5;
                    i5++;
                    i6 = i7;
                    iArr = iArr2;
                }
                u06Var = i6 == 0 ? u06.c : new u06(iArr, i6);
            } else if (this.k1) {
                if (i4 != 3) {
                    if (i4 != 5) {
                        if (i4 != 6) {
                            if (i4 != 7) {
                                if (i4 != 8) {
                                    u06 u06Var2 = oad.a;
                                } else {
                                    u06Var = oad.e;
                                }
                            } else {
                                u06Var = oad.d;
                            }
                        } else {
                            u06Var = oad.c;
                        }
                    } else {
                        u06Var = oad.b;
                    }
                } else {
                    u06Var = oad.a;
                }
            }
        }
        try {
            int i9 = Build.VERSION.SDK_INT;
            r60 r60Var = this.f1;
            if (i9 >= 29) {
                if (this.A0) {
                    gr9 gr9Var = this.d;
                    gr9Var.getClass();
                    if (gr9Var.a != 0) {
                        gr9 gr9Var2 = this.d;
                        gr9Var2.getClass();
                        byte b = gr9Var2.a;
                        uf3 uf3Var = (uf3) r60Var;
                        if (i9 < 29) {
                            z2 = false;
                        }
                        tjf.q(z2);
                        uf3Var.i = b;
                    }
                }
                uf3 uf3Var2 = (uf3) r60Var;
                if (i9 < 29) {
                    z2 = false;
                }
                tjf.q(z2);
                uf3Var2.i = (byte) 0;
            }
            qqa qqaVar = new qqa(gx4Var);
            qqaVar.c = u06Var;
            qqaVar.d = this.J;
            qqaVar.e = this.K;
            ((uf3) r60Var).c(qqaVar.i());
            G0(this.g0);
        } catch (m60 e) {
            throw e(e, e.a, false, 5001);
        }
    }

    @Override
    public final boolean m() {
        if (((uf3) this.f1).n()) {
            this.v1 = -9223372036854775807L;
            this.w1 = true;
            return true;
        } else if (this.w1 && this.t1 && n() && !k()) {
            this.h.getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j = this.v1;
            if (j == -9223372036854775807L) {
                this.v1 = elapsedRealtime;
                return true;
            } else if (elapsedRealtime - j < 100) {
                return true;
            } else {
                return false;
            }
        } else {
            return false;
        }
    }

    @Override
    public final void m0(long j) {
        ((uf3) this.f1).J = j;
    }

    @Override
    public final void o() {
        la7 la7Var = this.e1;
        this.p1 = true;
        this.l1 = null;
        this.u1 = -9223372036854775807L;
        this.r1 = false;
        try {
            ((uf3) this.f1).f();
            super.o();
        } finally {
            la7Var.l(this.R0);
        }
    }

    @Override
    public final void o0() {
        ((uf3) this.f1).G = true;
    }

    @Override
    public final long p() {
        if (this.n == 2) {
            M0();
        }
        return this.n1;
    }

    @Override
    public final void q(boolean z, boolean z2) {
        ?? obj = new Object();
        this.R0 = obj;
        la7 la7Var = this.e1;
        Handler handler = (Handler) la7Var.b;
        if (handler != null) {
            handler.post(new d60(la7Var, obj, (byte) 1));
        }
        gr9 gr9Var = this.d;
        gr9Var.getClass();
        boolean z3 = gr9Var.b;
        r60 r60Var = this.f1;
        if (z3) {
            uf3 uf3Var = (uf3) r60Var;
            tjf.q(uf3Var.S);
            if (!uf3Var.Y) {
                uf3Var.Y = true;
                uf3Var.v();
            }
        } else {
            uf3 uf3Var2 = (uf3) r60Var;
            if (uf3Var2.Y) {
                uf3Var2.Y = false;
                uf3Var2.v();
            }
        }
        jw8 jw8Var = this.f;
        jw8Var.getClass();
        uf3 uf3Var3 = (uf3) r60Var;
        uf3Var3.m = jw8Var;
        yzb yzbVar = this.h;
        yzbVar.getClass();
        ((g70) uf3Var3.r).f = yzbVar;
        uf3Var3.n = new jo4(this, (byte) 17);
    }

    @Override
    public final void r(long j, boolean z, boolean z2) {
        super.r(j, z, z2);
        ((uf3) this.f1).f();
        this.n1 = j;
        this.u1 = -9223372036854775807L;
        this.v1 = -9223372036854775807L;
        this.w1 = false;
        this.q1 = false;
        this.r1 = false;
        this.o1 = true;
    }

    @Override
    public final boolean r0(long j, long j2, vz6 vz6Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, gx4 gx4Var) {
        wz6 wz6Var;
        int i4;
        int i5;
        byteBuffer.getClass();
        this.u1 = -9223372036854775807L;
        if (this.m1 != null && (i2 & 2) != 0) {
            vz6Var.getClass();
            vz6Var.f(i);
            return true;
        } else if (z) {
            if (vz6Var != null) {
                vz6Var.f(i);
            }
            this.R0.f += i3;
            ((uf3) this.f1).G = true;
            return true;
        } else {
            try {
                try {
                    wz6Var = this;
                } catch (RuntimeException e) {
                    throw e;
                } catch (Exception e2) {
                    wfa.q(e2);
                    return false;
                }
            } catch (n60 e3) {
                e = e3;
                wz6Var = this;
            } catch (q60 e4) {
                e = e4;
                wz6Var = this;
            }
            try {
                bh bhVar = new bh(wz6Var, byteBuffer, j3, i3);
                if (vz6Var != null) {
                    vz6Var.l(bhVar);
                } else {
                    bhVar.run();
                }
                if (wz6Var.h1.get()) {
                    if (vz6Var != null) {
                        vz6Var.f(i);
                    }
                    wz6Var.R0.e += i3;
                    return true;
                }
                wz6Var.u1 = j3;
                return false;
            } catch (n60 e5) {
                e = e5;
                n60 n60Var = e;
                gx4 gx4Var2 = wz6Var.l1;
                if (wz6Var.A0) {
                    gr9 gr9Var = wz6Var.d;
                    gr9Var.getClass();
                    if (gr9Var.a != 0) {
                        i5 = 5004;
                        throw wz6Var.e(n60Var, gx4Var2, n60Var.a, i5);
                    }
                }
                i5 = 5001;
                throw wz6Var.e(n60Var, gx4Var2, n60Var.a, i5);
            } catch (q60 e6) {
                e = e6;
                q60 q60Var = e;
                if (wz6Var.A0) {
                    gr9 gr9Var2 = wz6Var.d;
                    gr9Var2.getClass();
                    if (gr9Var2.a != 0) {
                        i4 = 5003;
                        throw wz6Var.e(q60Var, gx4Var, q60Var.b, i4);
                    }
                }
                i4 = 5002;
                throw wz6Var.e(q60Var, gx4Var, q60Var.b, i4);
            }
        }
    }

    @Override
    public final boolean s() {
        boolean z = this.q1;
        this.q1 = false;
        return z;
    }

    @Override
    public final void t() {
        pv6 pv6Var;
        ((g70) ((uf3) this.f1).r).d();
        if (Build.VERSION.SDK_INT >= 35 && (pv6Var = this.g1) != null) {
            pv6Var.b();
        }
    }

    @Override
    public final void u0() {
        int i;
        try {
            ((uf3) this.f1).t();
            long j = this.S0.h;
            if (j != -9223372036854775807L) {
                this.u1 = j;
            }
        } catch (q60 e) {
            if (this.A0) {
                i = 5003;
            } else {
                i = 5002;
            }
            throw e(e, e.c, e.b, i);
        }
    }

    @Override
    public final void v() {
        r60 r60Var = this.f1;
        this.q1 = false;
        this.r1 = false;
        this.u1 = -9223372036854775807L;
        try {
            this.A0 = false;
            v0();
            t0();
            yw2.D(this.a0, null);
            this.a0 = null;
        } finally {
            if (this.p1) {
                this.p1 = false;
                ((uf3) r60Var).w();
            }
        }
    }

    @Override
    public final void w() {
        ((uf3) this.f1).r();
        this.t1 = true;
    }

    @Override
    public final void x() {
        M0();
        this.t1 = false;
        ((uf3) this.f1).q();
        this.r1 = false;
        this.v1 = -9223372036854775807L;
        this.w1 = false;
    }

    @Override
    public final tz6 h() {
        return this;
    }
}
