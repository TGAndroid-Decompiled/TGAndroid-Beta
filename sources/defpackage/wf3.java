package defpackage;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioTrack;
import android.media.PlaybackParams;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
public final class wf3 implements r60 {
    public long A;
    public long B;
    public long C;
    public int D;
    public int E;
    public long F;
    public boolean G;
    public boolean H;
    public long I;
    public long J;
    public float K;
    public ByteBuffer L;
    public int M;
    public ByteBuffer N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public int T;
    public boolean U;
    public pd0 V;
    public AudioDeviceInfo W;
    public int X;
    public boolean Y;
    public long Z;
    public final Context a;
    public boolean a0;
    public final b73 b;
    public boolean b0;
    public final pl1 c;
    public long c0;
    public final krc d;
    public long d0;
    public final bec e;
    public Handler e0;
    public final bec f;
    public final zq9 g;
    public final ArrayDeque h;
    public byte i;
    public uf3 j;
    public final q11 k;
    public final q11 l;
    public jx8 m;
    public o60 n;
    public em2 o;
    public em2 p;
    public c50 q;
    public l30 r;
    public tf3 s;
    public e70 t;
    public e20 u;
    public vf3 v;
    public vf3 w;
    public ow8 x;
    public boolean y;
    public long z;

    public wf3(u50 u50Var) {
        Context applicationContext;
        int deviceId;
        Context context = (Context) u50Var.b;
        if (context == null) {
            applicationContext = null;
        } else {
            applicationContext = context.getApplicationContext();
        }
        this.a = applicationContext;
        this.u = e20.i;
        this.b = (b73) u50Var.d;
        this.i = (byte) 0;
        this.r = (g70) u50Var.f;
        ?? zh0Var = new zh0();
        this.c = zh0Var;
        ?? zh0Var2 = new zh0();
        zh0Var2.m = ayc.b;
        this.d = zh0Var2;
        this.e = new bec((byte) 1);
        this.f = new bec((byte) 0);
        this.g = b16.v(zh0Var2, zh0Var);
        this.K = 1.0f;
        this.T = 0;
        this.V = new Object();
        ow8 ow8Var = ow8.d;
        this.w = new vf3(ow8Var, 0L, 0L);
        this.x = ow8Var;
        this.y = false;
        this.h = new ArrayDeque();
        this.k = new q11(this);
        this.l = new q11(this);
        int i = -1;
        if (Build.VERSION.SDK_INT >= 34 && context != null && (deviceId = context.getDeviceId()) != 0 && deviceId != -1) {
            i = deviceId;
        }
        this.X = i;
    }

    public static int k(int r10, java.nio.ByteBuffer r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wf3.k(int, java.nio.ByteBuffer):int");
    }

    public final void A(pd0 pd0Var) {
        if (this.V.equals(pd0Var)) {
            return;
        }
        pd0Var.getClass();
        if (this.t != null) {
            this.V.getClass();
        }
        this.V = pd0Var;
    }

    public final void B(java.nio.ByteBuffer r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wf3.B(java.nio.ByteBuffer):void");
    }

    public final void C(ow8 ow8Var) {
        if (E()) {
            this.x = ow8Var;
            x();
            return;
        }
        ow8 ow8Var2 = new ow8(ayc.i(ow8Var.a, 0.1f, 8.0f), ayc.i(ow8Var.b, 0.1f, 8.0f));
        this.x = ow8Var2;
        vf3 vf3Var = new vf3(ow8Var2, -9223372036854775807L, -9223372036854775807L);
        if (p()) {
            this.v = vf3Var;
        } else {
            this.w = vf3Var;
        }
    }

    public final void D(long j) {
        long j2;
        em2 em2Var = this.p;
        this.q = (c50) em2Var.f;
        if (j == -9223372036854775807L) {
            j2 = 0;
        } else {
            j2 = j - this.J;
            if (((wcc) em2Var.g) != wcc.a && em2Var.h != null) {
                tcc tccVar = new tcc();
                em2 em2Var2 = this.p;
                ((wcc) em2Var2.g).g(em2Var2.h, tccVar);
                j2 += tccVar.e;
            }
        }
        c50 c50Var = this.q;
        e50 e50Var = new e50();
        em2 em2Var3 = this.p;
        e50Var.b = (wcc) em2Var3.g;
        e50Var.c = em2Var3.h;
        e50Var.a = j2;
        c50Var.b(e50Var.a());
    }

    public final boolean E() {
        em2 em2Var = this.p;
        if (em2Var != null && ((k30) em2Var.e).j) {
            return true;
        }
        return false;
    }

    public final void a(long j) {
        ow8 ow8Var;
        boolean z;
        boolean z2;
        boolean E = E();
        boolean z3 = false;
        b73 b73Var = this.b;
        if (!E) {
            if (!this.Y && this.p.d()) {
                int i = ((ix4) this.p.c).Q;
                ow8Var = this.x;
                r7b r7bVar = (r7b) b73Var.d;
                float f = ow8Var.a;
                if (f > 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                alf.f(z);
                if (r7bVar.d != f) {
                    r7bVar.d = f;
                    r7bVar.j = true;
                }
                float f2 = ow8Var.b;
                if (f2 > 0.0f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                alf.f(z2);
                if (r7bVar.e != f2) {
                    r7bVar.e = f2;
                    r7bVar.j = true;
                }
            } else {
                ow8Var = ow8.d;
            }
            this.x = ow8Var;
        } else {
            ow8Var = ow8.d;
        }
        ow8 ow8Var2 = ow8Var;
        if (!this.Y && this.p.d()) {
            int i2 = ((ix4) this.p.c).Q;
            z3 = this.y;
            ((b4b) b73Var.c).j = z3;
        }
        this.y = z3;
        this.h.add(new vf3(ow8Var2, Math.max(0L, j), ayc.e0(((k30) this.p.e).b, l())));
        D(j);
        o60 o60Var = this.n;
        if (o60Var != null) {
            o60Var.j(this.y);
        }
    }

    public final e70 b(k30 k30Var) {
        try {
            return ((g70) this.r).a(k30Var);
        } catch (i30 e) {
            n60 n60Var = new n60(k30Var.b, k30Var.c, k30Var.a, k30Var.f, (ix4) this.p.c, k30Var.e, e);
            o60 o60Var = this.n;
            if (o60Var != null) {
                o60Var.b0(n60Var);
            }
            throw n60Var;
        }
    }

    public final void c(l60 l60Var) {
        int i;
        int i2;
        c50 c50Var;
        ix4 ix4Var;
        Object obj;
        if (this.s == null && this.a != null) {
            tf3 tf3Var = new tf3(this);
            this.s = tf3Var;
            g70 g70Var = (g70) this.r;
            g70Var.f();
            kl6 kl6Var = g70Var.e;
            if (kl6Var == null) {
                kl6Var = new kl6(Thread.currentThread());
                g70Var.e = kl6Var;
            }
            kl6Var.a(tf3Var);
        }
        ix4 ix4Var2 = l60Var.a;
        String str = ix4Var2.t;
        int i3 = ix4Var2.N;
        int i4 = ix4Var2.Q;
        int i5 = -1;
        if ("audio/raw".equals(str)) {
            alf.f(ayc.P(i4));
            int w = ayc.w(i4) * i3;
            ?? u06Var = new u06(4);
            u06Var.d(this.g);
            u06Var.c(this.e);
            u06Var.f((h50[]) this.b.b);
            c50 c50Var2 = new c50(u06Var.g());
            if (c50Var2.equals(this.q)) {
                c50Var2 = this.q;
            }
            int i6 = ix4Var2.R;
            int i7 = ix4Var2.S;
            krc krcVar = this.d;
            krcVar.i = i6;
            krcVar.j = i7;
            this.c.i = l60Var.b;
            try {
                d50 a = c50Var2.a(new d50(ix4Var2));
                int i8 = a.b;
                int i9 = a.c;
                hx4 a2 = ix4Var2.a();
                a2.P = i9;
                a2.O = a.a;
                a2.M = i8;
                if (i8 == i3) {
                    i5 = ix4Var2.O;
                }
                a2.N = i5;
                ix4 ix4Var3 = new ix4(a2);
                int w2 = ayc.w(i9) * i8;
                i = w;
                i2 = w2;
                c50Var = c50Var2;
                ix4Var = ix4Var3;
            } catch (g50 e) {
                throw new m60(e, ix4Var2);
            }
        } else {
            bw4 bw4Var = b16.b;
            i = -1;
            i2 = -1;
            c50Var = new c50(zq9.e);
            ix4Var = ix4Var2;
        }
        g30 i10 = i(ix4Var);
        ix4 ix4Var4 = (ix4) i10.a;
        try {
            k30 c = ((g70) this.r).c(i10);
            boolean z = c.e;
            if (c.a != 0) {
                if (c.c != 0) {
                    this.a0 = false;
                    wcc wccVar = l60Var.c;
                    fd7 fd7Var = l60Var.d;
                    if (fd7Var != null) {
                        obj = fd7Var.a;
                    } else {
                        obj = null;
                    }
                    em2 em2Var = new em2(ix4Var2, ix4Var, i, i2, c, c50Var, wccVar, obj);
                    if (p()) {
                        this.o = em2Var;
                        return;
                    } else {
                        this.p = em2Var;
                        return;
                    }
                }
                throw new m60(ix4Var4, "Invalid output channel config (isOffload=" + z + ")");
            }
            throw new m60(ix4Var4, "Invalid output encoding (isOffload=" + z + ")");
        } catch (f30 e2) {
            throw new m60(e2, ix4Var2);
        }
    }

    public final void d(long r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wf3.d(long):void");
    }

    public final boolean e() {
        ByteBuffer byteBuffer;
        if (!this.q.f()) {
            d(Long.MIN_VALUE);
            if (this.N != null) {
                return false;
            }
            return true;
        }
        this.q.h();
        u(Long.MIN_VALUE);
        if (!this.q.e() || ((byteBuffer = this.N) != null && byteBuffer.hasRemaining())) {
            return false;
        }
        return true;
    }

    public final void f() {
        z60 z60Var;
        if (p()) {
            this.z = 0L;
            this.A = 0L;
            this.B = 0L;
            this.C = 0L;
            this.b0 = false;
            this.D = 0;
            this.E = 0;
            this.F = 0L;
            this.w = new vf3(this.x, 0L, 0L);
            this.I = 0L;
            this.v = null;
            this.h.clear();
            this.L = null;
            this.M = 0;
            this.N = null;
            this.P = false;
            this.O = false;
            this.Q = false;
            this.d.o = 0L;
            D(-9223372036854775807L);
            this.j = null;
            em2 em2Var = this.o;
            if (em2Var != null) {
                this.p = em2Var;
                this.o = null;
            }
            e70 e70Var = this.t;
            if (e70Var.e.d.getPlayState() == 3) {
                e70Var.a.pause();
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 29 && e70Var.c()) {
                d70 d70Var = e70Var.h;
                d70Var.getClass();
                d70Var.a();
            }
            if (i >= 24 && (z60Var = e70Var.d) != null) {
                z60Var.b();
                e70Var.d = null;
            }
            AudioTrack audioTrack = e70Var.a;
            kl6 kl6Var = e70Var.i;
            Handler r = ayc.r(null);
            synchronized (e70.s) {
                ScheduledExecutorService scheduledExecutorService = e70.t;
                if (scheduledExecutorService == null) {
                    scheduledExecutorService = Executors.newSingleThreadScheduledExecutor(new kw2("ExoPlayer:AudioTrackReleaseThread", (byte) 2));
                    e70.t = scheduledExecutorService;
                }
                e70.u++;
                scheduledExecutorService.schedule(new o57(audioTrack, r, kl6Var, (byte) 13), 20L, TimeUnit.MILLISECONDS);
            }
            this.t = null;
        }
        q11 q11Var = this.l;
        q11Var.c = null;
        q11Var.a = -9223372036854775807L;
        q11Var.b = -9223372036854775807L;
        q11 q11Var2 = this.k;
        q11Var2.c = null;
        q11Var2.a = -9223372036854775807L;
        q11Var2.b = -9223372036854775807L;
        this.c0 = 0L;
        this.d0 = 0L;
        Handler handler = this.e0;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    public final long g() {
        boolean z;
        if (!p()) {
            return -9223372036854775807L;
        }
        if (this.p.d()) {
            return ayc.e0(((k30) this.p.e).b, this.t.a.getBufferSizeInFrames());
        }
        long bufferSizeInFrames = this.t.a.getBufferSizeInFrames();
        int b = u9f.b(((k30) this.p.e).a);
        if (b != -2147483647) {
            z = true;
        } else {
            z = false;
        }
        alf.q(z);
        return ayc.g0(bufferSizeInFrames, 1000000L, b, RoundingMode.DOWN);
    }

    public final long h() {
        ArrayDeque arrayDeque;
        long j;
        q7b q7bVar;
        if (p() && !this.H) {
            long min = Math.min(this.t.a(), ayc.e0(((k30) this.p.e).b, l()));
            while (true) {
                arrayDeque = this.h;
                if (arrayDeque.isEmpty() || min < ((vf3) arrayDeque.getFirst()).c) {
                    break;
                }
                this.w = (vf3) arrayDeque.remove();
            }
            vf3 vf3Var = this.w;
            long j2 = min - vf3Var.c;
            long F = ayc.F(j2, vf3Var.a.a);
            boolean isEmpty = arrayDeque.isEmpty();
            b73 b73Var = this.b;
            if (isEmpty) {
                r7b r7bVar = (r7b) b73Var.d;
                if (r7bVar.isActive()) {
                    if (r7bVar.o >= 1024) {
                        long j3 = r7bVar.n;
                        r7bVar.k.getClass();
                        long o = j3 - (q7bVar.i.o() * (q7bVar.j * q7bVar.b));
                        int i = r7bVar.i.a;
                        int i2 = r7bVar.h.a;
                        long j4 = r7bVar.o;
                        if (i == i2) {
                            j2 = ayc.g0(j2, o, j4, RoundingMode.DOWN);
                        } else {
                            j2 = ayc.g0(j2, o * i, j4 * i2, RoundingMode.DOWN);
                        }
                    } else {
                        j2 = (long) (r7bVar.d * j2);
                    }
                }
                vf3 vf3Var2 = this.w;
                j = vf3Var2.b + j2;
                vf3Var2.d = j2 - F;
            } else {
                vf3 vf3Var3 = this.w;
                j = vf3Var3.b + F + vf3Var3.d;
            }
            long j5 = ((b4b) b73Var.c).l;
            long e0 = ayc.e0(((k30) this.p.e).b, j5) + j;
            long j6 = this.c0;
            if (j5 > j6) {
                long e02 = ayc.e0(((k30) this.p.e).b, j5 - j6);
                this.c0 = j5;
                this.d0 += e02;
                Handler handler = this.e0;
                if (handler == null) {
                    handler = new Handler(Looper.myLooper());
                    this.e0 = handler;
                }
                handler.removeCallbacksAndMessages(null);
                this.e0.postDelayed(new mg2(this, (byte) 28), 100L);
            }
            return e0;
        }
        return Long.MIN_VALUE;
    }

    public final g30 i(ix4 ix4Var) {
        ?? obj = new Object();
        obj.a = ix4Var;
        obj.b = e20.i;
        boolean z = false;
        obj.e = 0;
        obj.f = -1;
        obj.b = this.u;
        if (this.i != 0) {
            z = true;
        }
        obj.d = z;
        obj.c = this.W;
        obj.e = this.T;
        obj.g = this.Y;
        obj.f = this.X;
        ?? obj2 = new Object();
        obj2.a = (ix4) obj.a;
        obj2.b = (e20) obj.b;
        obj2.c = (AudioDeviceInfo) obj.c;
        obj2.d = obj.d;
        obj2.e = obj.e;
        obj2.f = obj.f;
        obj2.g = obj.g;
        return obj2;
    }

    public final int j(ix4 ix4Var) {
        boolean z;
        if (ayc.P(ix4Var.Q) && ix4Var.Q != 2) {
            hx4 a = ix4Var.a();
            a.P = 2;
            ix4Var = new ix4(a);
            z = true;
        } else {
            z = false;
        }
        byte b = ((g70) this.r).b(i(ix4Var)).d;
        if (b != 1) {
            if (b != 2) {
                return 0;
            }
            if (!z) {
                return 2;
            }
        }
        return 1;
    }

    public final long l() {
        if (this.p.d()) {
            long j = this.B;
            long j2 = this.p.b;
            return ((j + j2) - 1) / j2;
        }
        return this.C;
    }

    public final boolean m(long r19, int r21, java.nio.ByteBuffer r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wf3.m(long, int, java.nio.ByteBuffer):boolean");
    }

    public final boolean n() {
        if (p()) {
            if (Build.VERSION.SDK_INT < 29 || !this.t.c() || !this.Q) {
                long l = l();
                long a = this.t.a();
                e70 e70Var = this.t;
                e70Var.getClass();
                if (l > ayc.s(e70Var.a.getSampleRate(), a)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final boolean o() {
        int b;
        e70 e70Var;
        boolean z;
        q11 q11Var = this.k;
        boolean z2 = false;
        if (((Exception) q11Var.c) != null) {
            ((g70) ((wf3) q11Var.d).r).getClass();
            synchronized (e70.s) {
                if (e70.u > 0) {
                    z = true;
                } else {
                    z = false;
                }
            }
            if (z || SystemClock.elapsedRealtime() < q11Var.b) {
                return false;
            }
        }
        try {
            e70Var = b((k30) this.p.e);
        } catch (n60 e) {
            k30 k30Var = (k30) this.p.e;
            int i = k30Var.f;
            boolean P = ayc.P(k30Var.a);
            em2 em2Var = this.p;
            if (P) {
                b = ((k30) em2Var.e).b * em2Var.b;
            } else {
                int i2 = ((ix4) em2Var.c).k;
                if (i2 != -1) {
                    b = i2 / 8;
                } else {
                    b = u9f.b(((k30) em2Var.e).a);
                    if (b == -2147483647) {
                        b = 1000000;
                    }
                }
            }
            k30 k30Var2 = (k30) this.p.e;
            int max = Math.max(b, AudioTrack.getMinBufferSize(k30Var2.b, k30Var2.c, k30Var2.a));
            int i3 = this.p.b;
            if (i3 == -1) {
                i3 = 1;
            }
            while (i > max) {
                i = Math.max(max, i / 2);
                int i4 = i % i3;
                if (i4 != 0) {
                    i = (i3 - i4) + i;
                }
                j30 a = ((k30) this.p.e).a();
                a.f = i;
                k30 k30Var3 = new k30(a);
                try {
                    e70 b2 = b(k30Var3);
                    this.p = this.p.c(k30Var3);
                    e70Var = b2;
                } catch (n60 e2) {
                    e.addSuppressed(e2);
                }
            }
            if (((k30) this.p.e).e) {
                this.a0 = true;
            }
            throw e;
        }
        this.t = e70Var;
        uf3 uf3Var = new uf3(this, (k30) this.p.e);
        this.j = uf3Var;
        e70Var.i.a(uf3Var);
        if (this.t.c()) {
            em2 em2Var2 = this.p;
            if (((k30) em2Var2.e).k) {
                e70 e70Var2 = this.t;
                ix4 ix4Var = (ix4) em2Var2.c;
                e70Var2.d(ix4Var.R, ix4Var.S);
            }
        }
        jx8 jx8Var = this.m;
        if (jx8Var != null) {
            this.t.f(jx8Var);
        }
        if (p()) {
            this.t.a.setVolume(this.K);
        }
        this.V.getClass();
        AudioDeviceInfo audioDeviceInfo = this.W;
        if (audioDeviceInfo != null) {
            this.t.a.setPreferredDevice(audioDeviceInfo);
        }
        this.H = true;
        int audioSessionId = this.t.a.getAudioSessionId();
        if (audioSessionId != this.T) {
            z2 = true;
        }
        this.T = audioSessionId;
        o60 o60Var = this.n;
        if (o60Var != 0) {
            Object obj = this.p.e;
            o60Var.Q(new Object());
            if (z2) {
                this.U = true;
                em2 em2Var3 = this.p;
                j30 a2 = ((k30) em2Var3.e).a();
                a2.h = this.T;
                this.p = em2Var3.c(new k30(a2));
                em2 em2Var4 = this.o;
                if (em2Var4 != null) {
                    j30 a3 = ((k30) em2Var4.e).a();
                    a3.h = this.T;
                    this.o = em2Var4.c(new k30(a3));
                }
                this.n.h(this.T);
            }
        }
        return true;
    }

    public final boolean p() {
        if (this.t != null) {
            return true;
        }
        return false;
    }

    public final void q() {
        this.R = false;
        if (p()) {
            e70 e70Var = this.t;
            h70 h70Var = e70Var.e;
            h70Var.e();
            if (h70Var.u == -9223372036854775807L) {
                h70Var.h.a(0);
            }
            h70Var.w = h70Var.a();
            if (!e70Var.j || e70Var.c()) {
                e70Var.a.pause();
            }
        }
    }

    public final void r() {
        this.R = true;
        if (p()) {
            e70 e70Var = this.t;
            h70 h70Var = e70Var.e;
            if (h70Var.u != -9223372036854775807L) {
                h70Var.b.getClass();
                h70Var.u = ayc.X(SystemClock.elapsedRealtime());
            }
            h70Var.j = ayc.e0(h70Var.e, h70Var.a());
            h70Var.h.a(0);
            if (!e70Var.j || e70Var.c()) {
                e70Var.a.play();
            }
        }
    }

    public final void s() {
        if (!this.P) {
            this.P = true;
            if (this.t.c()) {
                this.Q = false;
            }
            e70 e70Var = this.t;
            if (!e70Var.j) {
                e70Var.j = true;
                h70 h70Var = e70Var.e;
                long b = e70Var.b();
                h70Var.w = h70Var.a();
                h70Var.b.getClass();
                h70Var.u = ayc.X(SystemClock.elapsedRealtime());
                h70Var.x = b;
                e70Var.a.stop();
                e70Var.o = 0;
            }
        }
    }

    public final void t() {
        if (!this.O && p() && e()) {
            s();
            this.O = true;
        }
    }

    public final void u(long r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wf3.u(long):void");
    }

    public final void v() {
        em2 em2Var = this.p;
        if (em2Var != null) {
            em2 em2Var2 = this.o;
            if (em2Var2 != null) {
                this.p = em2Var2;
                this.o = null;
                em2Var = em2Var2;
            }
            try {
                this.p = this.p.c(((g70) this.r).c(i((ix4) em2Var.d)));
            } catch (f30 e) {
                vga.q(new m60(e, (ix4) this.p.c));
                return;
            }
        }
        f();
    }

    public final void w() {
        f();
        bw4 listIterator = this.g.listIterator(0);
        while (listIterator.hasNext()) {
            ((h50) listIterator.next()).reset();
        }
        this.e.reset();
        this.f.reset();
        c50 c50Var = this.q;
        if (c50Var != null) {
            c50Var.j();
        }
        this.R = false;
        this.a0 = false;
    }

    public final void x() {
        if (p()) {
            e70 e70Var = this.t;
            ow8 ow8Var = this.x;
            AudioTrack audioTrack = e70Var.a;
            try {
                audioTrack.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(ayc.i(ow8Var.a, 0.1f, 8.0f)).setPitch(ayc.i(ow8Var.b, 0.1f, 8.0f)).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e) {
                j3e.h("AudioTrackAudioOutput", "Failed to set playback params", e);
            }
            h70 h70Var = e70Var.e;
            h70Var.i = audioTrack.getPlaybackParams().getSpeed();
            h70Var.h.a(0);
            h70Var.e();
            PlaybackParams playbackParams = this.t.a.getPlaybackParams();
            this.x = new ow8(playbackParams.getSpeed(), playbackParams.getPitch());
        }
    }

    public final void y(l30 l30Var) {
        if (l30Var.equals(this.r)) {
            return;
        }
        ((g70) this.r).d();
        this.r = l30Var;
        tf3 tf3Var = this.s;
        if (tf3Var != null) {
            g70 g70Var = (g70) l30Var;
            g70Var.f();
            kl6 kl6Var = g70Var.e;
            if (kl6Var == null) {
                kl6Var = new kl6(Thread.currentThread());
                g70Var.e = kl6Var;
            }
            kl6Var.a(tf3Var);
        }
        v();
    }

    public final void z(int i) {
        boolean z = false;
        if (this.U) {
            if (this.T == i) {
                this.U = false;
            } else {
                return;
            }
        }
        if (this.T != i) {
            this.T = i;
            if (i != 0) {
                z = true;
            }
            this.S = z;
            v();
        }
    }
}
