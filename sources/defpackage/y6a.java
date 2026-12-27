package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.s;
public final class y6a {
    public static z15 n0;
    public boolean A;
    public r6a B;
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean L;
    public volatile boolean M;
    public long N;
    public long O;
    public final ArrayList P;
    public final ArrayList Q;
    public long R;
    public long S;
    public long T;
    public long U;
    public long V;
    public long W;
    public int X;
    public int Y;
    public int Z;
    public final Context a;
    public boolean a0;
    public final g36 b;
    public volatile u6a b0;
    public final File c;
    public volatile q5a c0;
    public final hk3 d;
    public volatile File d0;
    public final v6a e;
    public td4 e0;
    public final a36 f;
    public final i6a f0;
    public final ak7 g0;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public final r50 k0;
    public final w4a l;
    public int l0;
    public final b5a m;
    public int m0;
    public final c50 n;
    public final z4a o;
    public final w6a p;
    public final int q;
    public final t6a r;
    public final boolean s;
    public final char t;
    public r6a u;
    public r6a v;
    public s6a w;
    public t6a x;
    public float y;
    public boolean z;
    public final Object g = new Object();
    public final Matrix h = new Matrix();
    public final Handler i = new Handler(Looper.getMainLooper());
    public final ExecutorService j = Executors.newSingleThreadExecutor(new o50((byte) 7));
    public final ExecutorService k = Executors.newSingleThreadExecutor(new o50((byte) 8));

    public y6a(p6a p6aVar) {
        Context context;
        c50 c50Var;
        ?? obj = new Object();
        obj.a = 0;
        obj.c = (byte) 0;
        this.m = obj;
        this.l0 = 1;
        this.m0 = 1;
        this.y = 1.0f;
        this.P = new ArrayList();
        this.Q = new ArrayList();
        this.U = 1L;
        this.f0 = new i6a(this, (byte) 1);
        this.g0 = new ak7(this, (byte) 22);
        qs8 qs8Var = new qs8(this, (byte) 11);
        this.k0 = new r50(this, (byte) 1);
        E();
        Context context2 = p6aVar.a;
        Context applicationContext = context2.getApplicationContext();
        if (applicationContext == null) {
            context = context2;
        } else {
            context = applicationContext;
        }
        this.a = context;
        g36 g36Var = p6aVar.b;
        this.b = g36Var;
        File file = p6aVar.c;
        this.c = file == null ? context.getCacheDir() : file;
        this.u = p6aVar.d;
        w6a w6aVar = p6aVar.e;
        this.p = w6aVar;
        int i = p6aVar.h;
        this.q = i;
        s6a s6aVar = p6aVar.f;
        t6a t6aVar = p6aVar.g;
        this.r = t6aVar;
        this.t = (char) 60000;
        boolean z = p6aVar.i;
        boolean z2 = p6aVar.j;
        this.s = z2;
        this.d = p6aVar.l;
        this.e = p6aVar.m;
        this.f = p6aVar.n;
        z4a z4aVar = new z4a();
        this.o = z4aVar;
        StringBuilder sb = new StringBuilder("session created: device=");
        sb.append(Build.MANUFACTURER);
        sb.append(" ");
        sb.append(Build.MODEL);
        sb.append(", sdk=");
        sb.append(Build.VERSION.SDK_INT);
        sb.append(", output=");
        sb.append((int) w6aVar.a);
        sb.append("x");
        sw2.w(sb, w6aVar.a, ", bitrate=", i, ", cameraMode=");
        sb.append(s6aVar);
        sb.append(", fps=");
        sb.append((int) t6aVar.a);
        sb.append(", composition=");
        sb.append(z);
        sb.append(", appendOnlyOutput=");
        sb.append(z2);
        sb.append(", facing=");
        sb.append(this.u);
        sb.append(", maxDurationMs=60000");
        z4aVar.b(sb.toString());
        w4a w4aVar = new w4a(context, g36Var, w6aVar, i, s6aVar, t6aVar, z, z4aVar, qs8Var);
        this.l = w4aVar;
        if (p6aVar.k) {
            c50Var = new c50((byte) 3);
        } else {
            c50Var = null;
        }
        this.n = c50Var;
        if (c50Var != null) {
            w4aVar.q1 = obj;
            w4aVar.r1 = c50Var;
        }
    }

    public static void E() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        dld.b("RoundVideoSession must be used from the main thread");
    }

    public static long i(long j) {
        return (System.nanoTime() - j) / 1000000;
    }

    public final void A() {
        E();
        int i = this.l0;
        if (i == 10) {
            if (!this.K) {
                m();
            }
        } else if (i == 7) {
            if (this.L) {
                return;
            }
            this.L = true;
            this.o.b("release deferred: output is still finishing");
            h();
            B();
        } else if (i != 8) {
            b();
        } else {
            h();
            B();
            this.l.O();
            this.K = true;
            F(10);
            t("released");
            H();
        }
    }

    public final void B() {
        this.i.removeCallbacks(this.g0);
        this.E = false;
        td4 td4Var = this.e0;
        if (td4Var == null) {
            return;
        }
        td4Var.p0(this.k0);
        this.e0.T0(this.b);
        this.e0.h1();
        this.e0 = null;
    }

    public final void C() {
        this.i.removeCallbacks(this.g0);
        this.E = false;
        td4 td4Var = this.e0;
        if (td4Var == null) {
            return;
        }
        this.e0 = null;
        td4Var.p0(this.k0);
        td4Var.V(false);
        g36 g36Var = this.b;
        z15 z15Var = new z15(g36Var, td4Var, (byte) 11);
        z15 z15Var2 = n0;
        if (z15Var2 != null) {
            z15Var2.run();
        }
        n0 = z15Var;
        g36Var.postDelayed(z15Var, 1500L);
    }

    public final void D(File file, q5a q5aVar, long j, long j2, boolean z, int i) {
        long nanoTime = System.nanoTime();
        z4a z4aVar = this.o;
        StringBuilder o = g19.o(j, "final range remux started: range=", "..");
        o.append(j2);
        o.append(", includeAudio=");
        o.append(z);
        o.append(", reason=");
        o.append(de9.A(i));
        z4aVar.b(o.toString());
        k();
        p(this.b0, i);
        e(z);
        k();
        hf3 a = z5h.a(file, this.c0, j, j2, z, j(q5aVar));
        this.c0.g();
        c50 c50Var = this.n;
        if (c50Var != null) {
            c50Var.d(a.a * 1000, 1000 * j2);
        }
        long h = this.c0.h();
        z4a z4aVar2 = this.o;
        StringBuilder o2 = g19.o(h, "final range remux completed: durationMs=", ", requestedDurationMs=");
        o2.append(j2 - j);
        o2.append(", actualStartMs=");
        o2.append(a.a);
        o2.append(", mode=");
        o2.append((String) a.c);
        o2.append(", size=");
        o2.append(this.c0.a.length());
        o2.append(", elapsedMs=");
        o2.append(i(nanoTime));
        z4aVar2.b(o2.toString());
        k();
        d(this.b0, this.c0.a, h, z);
    }

    public final void F(int i) {
        int i2 = this.l0;
        this.l0 = i;
        this.o.b("state: " + de9.B(i2) + " -> " + de9.B(i) + ", durationMs=" + o());
        v();
    }

    public final void G(float f) {
        E();
        if (this.l0 == 3 && !this.D) {
            this.l.X(Math.max(0.0f, Math.min(1.0f, f)));
        }
    }

    public final void H() {
        this.i.removeCallbacksAndMessages(null);
        ArrayList arrayList = this.P;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Bitmap) obj).recycle();
        }
        arrayList.clear();
        this.Q.clear();
        this.R = 0L;
        this.j.shutdown();
        this.k.shutdown();
    }

    public final void I() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y6a.I():void");
    }

    public final void J(boolean z) {
        if (this.E == z) {
            return;
        }
        this.E = z;
        Handler handler = this.i;
        ak7 ak7Var = this.g0;
        handler.removeCallbacks(ak7Var);
        if (z) {
            handler.post(ak7Var);
        }
        this.d.getClass();
        v();
    }

    public final void a() {
        r6a r6aVar;
        boolean z;
        boolean z2;
        boolean z3;
        r6a r6aVar2 = r6a.b;
        w4a w4aVar = this.l;
        if (this.B != null && w4aVar.n0 && !w4aVar.m0) {
            r6aVar = this.B;
        } else {
            r6aVar = this.v;
        }
        boolean z4 = true;
        if (this.z && this.m0 != 1) {
            z = true;
        } else {
            z = false;
        }
        this.o.b("flash applied: enabled=" + z + ", target=" + r6aVar + ", active=" + this.v + ", type=" + de9.z(this.m0));
        if (z && r6aVar == r6a.a) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.C != z2) {
            this.C = z2;
            a36 a36Var = this.f;
            if (a36Var != null) {
                a36Var.a.setScreenFlashEnabled(z2);
            }
        }
        if (z && r6aVar == r6aVar2 && r6aVar == this.v) {
            z3 = true;
        } else {
            z3 = false;
        }
        Handler handler = w4aVar.n;
        if (w4aVar.V && handler != null) {
            handler.post(new l4a(w4aVar, z3, (byte) 1));
        }
        if (!z || r6aVar != r6aVar2 || r6aVar == this.v) {
            z4 = false;
        }
        Handler handler2 = w4aVar.n;
        if (w4aVar.V && handler2 != null) {
            handler2.post(new l4a(w4aVar, z4, (byte) 0));
        }
    }

    public final boolean b() {
        E();
        int i = this.l0;
        if (i != 10 && i != 8) {
            this.o.b("cancel requested: state=".concat(de9.B(this.l0)));
            c(3, true);
            h();
            C();
            F(10);
            if (!this.J && !this.l.b0()) {
                m();
                return true;
            }
            this.J = true;
            this.H = true;
            return true;
        }
        return false;
    }

    public final boolean c(int i, boolean z) {
        synchronized (this.g) {
            u6a u6aVar = this.b0;
            if (u6aVar != null && u6aVar.e && !z) {
                return false;
            }
            this.M = true;
            if (u6aVar != null && !u6aVar.d) {
                u6aVar.d = true;
                z4a z4aVar = this.o;
                z4aVar.b("output generation invalidated: id=" + u6aVar.a + ", reason=" + de9.A(i) + ", availableSize=" + u6aVar.c);
                this.k.execute(new h6a(this, u6aVar, i, (byte) 0));
            }
            return true;
        }
    }

    public final void d(u6a u6aVar, File file, long j, boolean z) {
        dgc b;
        int j2 = this.c0.j();
        int i = this.c0.i();
        c50 c50Var = this.n;
        if (c50Var == null) {
            b = null;
        } else {
            b = c50Var.b(j2, i);
        }
        this.k.execute(new k6a(this, u6aVar, file, j, z, j2, i, b));
    }

    public final void e(boolean z) {
        synchronized (this.g) {
            k();
            File g = g("round_video_");
            long j = this.U;
            this.U = 1 + j;
            u6a u6aVar = new u6a(j, g);
            this.b0 = u6aVar;
            this.c0 = new q5a(g, this.p.a, z, this.s, this.o, new m6a(this, u6aVar, (byte) 0));
            c50 c50Var = this.n;
            if (c50Var != null) {
                c50Var.i();
                this.c0.g = this.n;
            }
            z4a z4aVar = this.o;
            z4aVar.b("output generation started: id=" + j + ", includeAudio=" + z + ", file=" + g.getName());
            this.k.execute(new zc9(this, u6aVar, g, (byte) 14));
        }
    }

    public final void f() {
        try {
            File g = g("round_video_preview_");
            this.d0 = g;
            this.V = System.nanoTime();
            z4a z4aVar = this.o;
            z4aVar.b("preview snapshot started: file=" + g.getName());
            this.j.execute(new zc9(this, this.c0, g, (byte) 15));
        } catch (IOException e) {
            l(e);
        }
    }

    public final File g(String str) {
        File file = this.c;
        if (file.exists()) {
            if (!file.isDirectory()) {
                yz.b(file, "Round-video output path is not a directory: ");
                return null;
            }
        } else if (!file.mkdirs() && !file.isDirectory()) {
            yz.b(file, "Cannot create round-video output directory: ");
            return null;
        }
        return File.createTempFile(str, ".mp4", file);
    }

    public final void h() {
        this.z = false;
        w4a w4aVar = this.l;
        w4aVar.X(0.0f);
        this.A = false;
        Handler handler = w4aVar.n;
        if (w4aVar.V && handler != null) {
            handler.post(new l4a(w4aVar, false, (byte) 1));
        }
        Handler handler2 = w4aVar.n;
        if (w4aVar.V && handler2 != null) {
            handler2.post(new l4a(w4aVar, false, (byte) 0));
        }
        if (this.C) {
            this.C = false;
            a36 a36Var = this.f;
            if (a36Var != null) {
                a36Var.a.setScreenFlashEnabled(false);
            }
        }
    }

    public final e6a j(q5a q5aVar) {
        byte b;
        synchronized (q5aVar) {
            b = q5aVar.u;
        }
        int j = q5aVar.j();
        int i = q5aVar.i();
        short s = this.p.a;
        int i2 = this.q;
        if (i > s) {
            i2 = (i2 * 3) / 2;
        }
        if (b <= 0) {
            b = this.r.a;
        }
        return new e6a(j, i, i2, b);
    }

    public final void k() {
        if (!this.M) {
            return;
        }
        po6.o("Round-video operation was cancelled");
    }

    public final void l(Exception exc) {
        int i = this.l0;
        if (i != 9 && i != 10) {
            this.o.a("fatal error in state=".concat(de9.B(this.l0)), exc);
            if (c(4, false)) {
                h();
                B();
                this.i.removeCallbacks(this.f0);
                u6a u6aVar = this.b0;
                if (u6aVar != null) {
                    this.k.execute(new h6a(this, u6aVar, exc));
                }
                F(9);
                t("error");
                s sVar = (s) this.d.b;
                sVar.S();
                mk4.g(exc, true);
                und undVar = sVar.c0;
                if (undVar != null) {
                    undVar.d(true);
                }
                sVar.c0 = null;
                if (sVar.g0) {
                    sVar.g0 = false;
                    sVar.V = null;
                } else {
                    MediaController.x().W(false);
                    if (sVar.k0) {
                        sVar.H(6);
                    } else {
                        e38.f(sVar.n).k(e38.o2, Integer.valueOf(sVar.r));
                    }
                    sVar.Q(false);
                }
                if (!this.J && !this.l.b0()) {
                    m();
                    return;
                }
                this.J = true;
                this.H = true;
            }
        }
    }

    public final void m() {
        if (this.K) {
            return;
        }
        this.K = true;
        t("cancelled");
        this.j.execute(new i6a(this, (byte) 0));
        this.l.O();
        H();
    }

    public final ArrayList n(long j) {
        Bitmap copy;
        E();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.P;
        int size = arrayList2.size();
        if (size != 0 && j > 0) {
            Bitmap[] bitmapArr = new Bitmap[size];
            int i = 0;
            for (int i2 = 0; i2 < size; i2++) {
                long j2 = ((1000 * j) * i2) / size;
                while (true) {
                    int i3 = i + 1;
                    if (i3 >= size) {
                        break;
                    }
                    ArrayList arrayList3 = this.Q;
                    if (Math.abs(((Long) arrayList3.get(i3)).longValue() - j2) > Math.abs(((Long) arrayList3.get(i)).longValue() - j2)) {
                        break;
                    }
                    i = i3;
                }
                if (bitmapArr[i] == null) {
                    Bitmap bitmap = (Bitmap) arrayList2.get(i);
                    if (bitmap.isRecycled()) {
                        copy = null;
                    } else {
                        copy = bitmap.copy(Bitmap.Config.ARGB_8888, false);
                    }
                    bitmapArr[i] = copy;
                    if (copy == null) {
                        for (int i4 = 0; i4 < size; i4++) {
                            Bitmap bitmap2 = bitmapArr[i4];
                            if (bitmap2 != null) {
                                bitmap2.recycle();
                            }
                        }
                        arrayList.clear();
                        return arrayList;
                    }
                    copy.setHasAlpha(false);
                }
                arrayList.add(bitmapArr[i]);
            }
        }
        return arrayList;
    }

    public final long o() {
        E();
        if (this.l0 != 3) {
            return this.N;
        }
        return Math.min(this.t, (SystemClock.elapsedRealtime() + this.N) - this.O);
    }

    public final void p(u6a u6aVar, int i) {
        synchronized (this.g) {
            if (!u6aVar.d && !u6aVar.e) {
                u6aVar.d = true;
                z4a z4aVar = this.o;
                z4aVar.b("output generation invalidated: id=" + u6aVar.a + ", reason=" + de9.A(i) + ", availableSize=" + u6aVar.c);
                this.k.execute(new h6a(this, u6aVar, i, (byte) 1));
            }
        }
    }

    public final boolean q() {
        m5a m5aVar = this.l.v;
        if (m5aVar != null) {
            if ((((m5aVar.z0 != 0 && m5aVar.N0) || m5aVar.d0 != 0) && m5aVar.b2 >= 2) || SystemClock.elapsedRealtimeNanos() < m5aVar.b0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean r() {
        int i = this.l0;
        if (i != 7 && i != 8 && i != 9 && i != 10) {
            return false;
        }
        return true;
    }

    public final boolean s() {
        long j = this.W;
        if (j <= 0) {
            j = this.N;
        }
        if (j <= this.t && this.S <= 0 && this.T + 10 >= j) {
            return false;
        }
        return true;
    }

    public final void t(String str) {
        long j;
        if (this.a0) {
            return;
        }
        this.a0 = true;
        u6a u6aVar = this.b0;
        z4a z4aVar = this.o;
        StringBuilder p = g19.p("session summary: terminal=", str, ", state=");
        p.append(de9.B(this.l0));
        p.append(", durationMs=");
        p.append(o());
        p.append(", pauses=");
        p.append(this.X);
        p.append(", resumes=");
        p.append(this.Y);
        p.append(", cameraSwitches=");
        p.append(this.Z);
        p.append(", facing=");
        p.append(this.v);
        p.append(", cameraMode=");
        p.append(this.w);
        p.append(", generation=");
        long j2 = 0;
        if (u6aVar == null) {
            j = 0;
        } else {
            j = u6aVar.a;
        }
        p.append(j);
        p.append(", availableSize=");
        if (u6aVar != null) {
            j2 = u6aVar.c;
        }
        p.append(j2);
        z4aVar.b(p.toString());
    }

    public final void u() {
        r6a r6aVar = this.u;
        r6a r6aVar2 = this.v;
        int i = this.m0;
        float f = this.y;
        q6a q6aVar = new q6a(r6aVar, r6aVar2, i, f);
        s sVar = (s) this.d.b;
        sVar.b0 = q6aVar;
        sVar.c2.setMaxRatio(Math.min(10.0f, f));
        if (r6aVar2 != null) {
            dpf.g.b(r6aVar2);
        }
        if (sVar.y()) {
            sVar.b0();
        }
        sVar.a0();
    }

    public final void v() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y6a.v():void");
    }

    public final void w() {
        td4 td4Var;
        E();
        if (this.l0 == 5 && (td4Var = this.e0) != null) {
            td4Var.V(false);
            J(false);
            this.e0.j();
            this.d.getClass();
        }
    }

    public final void x() {
        E();
        if (this.l0 != 3) {
            return;
        }
        this.N = o();
        this.X++;
        this.o.b("pause requested: durationMs=" + this.N);
        h();
        this.i.removeCallbacks(this.f0);
        F(4);
        boolean b0 = this.l.b0();
        this.J = b0;
        if (!b0) {
            l(new IllegalStateException("Unable to stop the camera segment"));
        }
    }

    public final boolean y() {
        E();
        int i = this.l0;
        if (i != 2 && i != 6) {
            return false;
        }
        this.o.b("pause requested while starting: state=".concat(de9.B(this.l0)));
        this.I = true;
        return true;
    }

    public final void z() {
        td4 td4Var;
        E();
        if (this.l0 == 5 && (td4Var = this.e0) != null) {
            long j = td4Var.j();
            long j2 = this.S;
            if (j < j2 || j >= this.T) {
                this.e0.l1(j2);
            }
            this.e0.V(true);
            J(true);
        }
    }
}
