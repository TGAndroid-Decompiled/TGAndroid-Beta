package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicLong;
import org.telegram.messenger.MediaController;
import org.telegram.utils.recorder.audio.b;
import org.telegram.utils.recorder.audio.c;
import org.telegram.utils.recorder.audio.d;
public final class y50 {
    public static final ju7 H = new Object();
    public static final AtomicLong I = new AtomicLong(1);
    public td4 A;
    public byte[] B;
    public c50 C;
    public final p50 D;
    public final p50 E;
    public final Context a;
    public final File b;
    public final short c;
    public final u50 d;
    public final boolean e;
    public final sl2 f;
    public final sa7 g;
    public final g50 h;
    public d n;
    public long o;
    public long p;
    public long q;
    public long r;
    public long s;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;
    public volatile v50 z;
    public final Handler i = new Handler(Looper.getMainLooper());
    public final ExecutorService j = Executors.newSingleThreadExecutor(new o50((byte) 0));
    public final ExecutorService k = Executors.newSingleThreadExecutor(new o50((byte) 1));
    public final Object l = new Object();
    public final ArrayList m = new ArrayList();
    public int G = 1;
    public long t = 1;
    public final r50 F = new r50(this, (byte) 0);

    public y50(s50 s50Var) {
        s();
        Context context = (Context) s50Var.b;
        Context applicationContext = context.getApplicationContext();
        context = applicationContext != null ? applicationContext : context;
        this.a = context;
        File file = (File) s50Var.c;
        this.b = file == null ? context.getCacheDir() : file;
        this.c = (short) 700;
        u50 u50Var = (u50) s50Var.d;
        this.d = u50Var;
        this.e = s50Var.a;
        this.f = (sl2) s50Var.e;
        this.g = (sa7) s50Var.f;
        g50 g50Var = new g50((t50) s50Var.g);
        this.h = g50Var;
        this.D = new Runnable(this) {
            public final y50 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                td4 td4Var;
                byte b = r2;
                y50 y50Var = this.b;
                switch (b) {
                    case 0:
                        if (y50Var.G == 3 && !y50Var.w) {
                            y50Var.w = true;
                            g50 g50Var2 = y50Var.h;
                            g50Var2.b("maximum duration reached: durationMs=" + y50Var.k());
                            y50Var.f.getClass();
                            y50Var.o();
                            return;
                        }
                        return;
                    default:
                        if (y50Var.G == 5 && (td4Var = y50Var.A) != null && y50Var.u) {
                            long j = td4Var.j();
                            long j2 = y50Var.r;
                            if (j < j2 || j >= y50Var.s) {
                                y50Var.A.l1(j2);
                            }
                            sl2 sl2Var = y50Var.f;
                            y50Var.k();
                            sl2Var.getClass();
                            y50Var.i.postDelayed(y50Var.E, 32L);
                            return;
                        }
                        return;
                }
            }
        };
        this.E = new Runnable(this) {
            public final y50 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                td4 td4Var;
                byte b = r2;
                y50 y50Var = this.b;
                switch (b) {
                    case 0:
                        if (y50Var.G == 3 && !y50Var.w) {
                            y50Var.w = true;
                            g50 g50Var2 = y50Var.h;
                            g50Var2.b("maximum duration reached: durationMs=" + y50Var.k());
                            y50Var.f.getClass();
                            y50Var.o();
                            return;
                        }
                        return;
                    default:
                        if (y50Var.G == 5 && (td4Var = y50Var.A) != null && y50Var.u) {
                            long j = td4Var.j();
                            long j2 = y50Var.r;
                            if (j < j2 || j >= y50Var.s) {
                                y50Var.A.l1(j2);
                            }
                            sl2 sl2Var = y50Var.f;
                            y50Var.k();
                            sl2Var.getClass();
                            y50Var.i.postDelayed(y50Var.E, 32L);
                            return;
                        }
                        return;
                }
            }
        };
        g50Var.b("session created: device=" + Build.MANUFACTURER + " " + Build.MODEL + ", sdk=" + Build.VERSION.SDK_INT + ", sampleRate=48000, noiseSuppression=" + u50Var + ", minimumDurationMs=700, maximumDurationMs=0");
    }

    public static void s() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        dld.b("AudioRecordingSession must be used on the main thread");
    }

    public static long t(long j) {
        return (j * 1000) / 48000;
    }

    public final void a(v50 v50Var, long j) {
        if (j <= 0) {
            return;
        }
        synchronized (this.l) {
            if (v50Var.d && !v50Var.e) {
                long j2 = v50Var.c;
                if (j > j2) {
                    v50Var.c = j;
                    this.k.execute(new n50(this, v50Var, j2, j - j2, (byte) 0));
                }
            }
        }
    }

    public final void b() {
        s();
        int i = this.G;
        if (i != 10 && i != 8) {
            this.h.b("cancel requested: state=".concat(w50.C(this.G)));
            p50 p50Var = this.D;
            Handler handler = this.i;
            handler.removeCallbacks(p50Var);
            handler.removeCallbacks(this.E);
            r();
            l(2);
            u(10);
            d dVar = this.n;
            if (dVar != null) {
                dVar.e();
                return;
            }
            c();
            v();
        }
    }

    public final void c() {
        File file;
        if (this.x) {
            return;
        }
        this.x = true;
        c50 c50Var = this.C;
        if (c50Var == null) {
            file = null;
        } else {
            file = (File) c50Var.b;
        }
        y20 y20Var = new y20(this, file, (byte) 1);
        try {
            this.j.execute(y20Var);
        } catch (RejectedExecutionException unused) {
            y20Var.run();
        }
    }

    public final v50 d() {
        File f = f();
        long j = this.t;
        this.t = 1 + j;
        v50 v50Var = new v50(j, f);
        synchronized (this.l) {
            this.z = v50Var;
            this.k.execute(new l50(this, v50Var, f, (byte) 1));
        }
        g50 g50Var = this.h;
        StringBuilder o = g19.o(j, "output generation started: id=", ", file=");
        o.append(f.getName());
        g50Var.b(o.toString());
        return v50Var;
    }

    public final x50 e() {
        return new x50(this.G);
    }

    public final File f() {
        File file = this.b;
        File file2 = new File(file, "audio_recording_voice_" + System.currentTimeMillis() + "_" + I.getAndIncrement() + ".ogg");
        synchronized (this.m) {
            this.m.add(file2);
        }
        return file2;
    }

    public final boolean g() {
        File file = this.b;
        if ((file.isDirectory() || file.mkdirs()) && file.canWrite()) {
            return true;
        }
        h(new IllegalStateException("Output directory is not writable: " + file));
        return false;
    }

    public final void h(Exception exc) {
        int i = this.G;
        if (i != 9 && i != 10 && i != 8) {
            this.h.a("fatal error in state=".concat(w50.C(this.G)), exc);
            Handler handler = this.i;
            handler.removeCallbacks(this.D);
            handler.removeCallbacks(this.E);
            r();
            l(3);
            u(9);
            v50 v50Var = this.z;
            if (v50Var != null) {
                this.k.execute(new n50(this, v50Var, exc));
            }
            MediaController mediaController = ((e17) this.f.b).a;
            ConcurrentHashMap concurrentHashMap = MediaController.N1;
            mk4.e("AudioRecorderV2 failed", exc);
            e38.f(mediaController.j1).k(e38.o2, Integer.valueOf(mediaController.i1));
            mediaController.s(false);
            d dVar = this.n;
            if (dVar != null) {
                dVar.e();
            } else {
                c();
                v();
            }
            m("error");
        }
    }

    public final void i() {
        s();
        int i = this.G;
        if (i != 3 && i != 5) {
            return;
        }
        g50 g50Var = this.h;
        g50Var.b("finish requested: state=" + w50.C(this.G) + ", durationMs=" + k() + ", trim=" + this.r + ".." + this.s);
        if (this.G == 3) {
            this.v = true;
            this.i.removeCallbacks(this.D);
            u(7);
            this.n.e();
            return;
        }
        r();
        u(7);
        final v50 v50Var = this.z;
        if (v50Var == null) {
            h(new IllegalStateException("Output generation is missing"));
            return;
        }
        long t = t(this.p);
        final long j = this.r;
        if (j == 0 && this.s == t) {
            j();
            return;
        }
        final long j2 = this.s;
        l(1);
        final v50 d = d();
        this.j.execute(new Runnable() {
            @Override
            public final void run() {
                Object obj;
                v50 v50Var2 = v50Var;
                v50 v50Var3 = d;
                long j3 = j;
                long j4 = j2;
                y50 y50Var = y50.this;
                Handler handler = y50Var.i;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    String absolutePath = v50Var2.b.getAbsolutePath();
                    File file = v50Var3.b;
                    obj = file.getAbsolutePath();
                    try {
                        if (AudioRecorderNative.b(absolutePath, obj, j3, j4)) {
                            g50 g50Var2 = y50Var.h;
                            g50Var2.b("final trim completed: source=" + v50Var2.b.getName() + ", output=" + file.getName() + ", trim=" + j3 + ".." + j4 + ", bytes=" + file.length() + ", elapsedMs=" + (SystemClock.elapsedRealtime() - elapsedRealtime));
                            y50Var.a(v50Var3, file.length());
                            handler.post(new m50(y50Var, j4, j3, (byte) 0));
                            return;
                        }
                        throw new IllegalStateException("Unable to trim final Opus output");
                    } catch (Throwable th) {
                        th = th;
                        handler.post(new y20(obj, th, (byte) 2));
                    }
                } catch (Throwable th2) {
                    th = th2;
                    obj = y50Var;
                }
            }
        });
    }

    public final void j() {
        if (this.G != 7) {
            return;
        }
        v50 v50Var = this.z;
        if (v50Var == null) {
            h(new IllegalStateException("Output generation is missing"));
            return;
        }
        long k = k();
        if (k < this.c) {
            g50 g50Var = this.h;
            g50Var.b("recording rejected as too short: durationMs=" + k);
            MediaController mediaController = ((e17) this.f.b).a;
            e38.f(mediaController.j1).k(e38.u2, Integer.valueOf(mediaController.i1), Boolean.FALSE, Integer.valueOf((int) k));
            mediaController.s(false);
            l(2);
            u(10);
            c();
            v();
            m("too_short");
            return;
        }
        this.j.execute(new b(this, v50Var, k));
    }

    public final long k() {
        s();
        return t(this.p + this.q);
    }

    public final void l(int i) {
        String str;
        synchronized (this.l) {
            v50 v50Var = this.z;
            if (v50Var != null && v50Var.d && !v50Var.e) {
                v50Var.d = false;
                this.k.execute(new n50(this, v50Var, i));
                g50 g50Var = this.h;
                StringBuilder sb = new StringBuilder("output generation invalidated: id=");
                sb.append(v50Var.a);
                sb.append(", reason=");
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            str = "null";
                        } else {
                            str = "ERROR";
                        }
                    } else {
                        str = "CANCELLED";
                    }
                } else {
                    str = "REBUILT";
                }
                sb.append(str);
                g50Var.b(sb.toString());
            }
        }
    }

    public final void m(String str) {
        if (this.y) {
            return;
        }
        this.y = true;
        StringBuilder p = g19.p("session summary: terminal=", str, ", durationMs=");
        p.append(t(this.p + this.q));
        p.append(", generations=");
        p.append(this.t - 1);
        this.h.b(p.toString());
    }

    public final void n() {
        boolean z;
        sl2 sl2Var = this.f;
        x50 e = e();
        sl2Var.getClass();
        int i = e.a;
        k50 k50Var = (k50) sl2Var.c;
        int i2 = k50Var.f;
        k50Var.f = i;
        if (i != 2 && i != 3 && i != 6) {
            z = false;
        } else {
            z = true;
        }
        k50Var.g = z;
        if (i == 3) {
            if (!((k50) sl2Var.c).h) {
                if (i2 == 2) {
                    MediaController mediaController = ((e17) sl2Var.b).a;
                    if (!mediaController.C1) {
                        e38.f(mediaController.j1).k(e38.n2, Integer.valueOf(mediaController.i1), Boolean.TRUE);
                    }
                } else if (i2 == 6) {
                    MediaController mediaController2 = ((e17) sl2Var.b).a;
                    mediaController2.W(true);
                    e38.f(mediaController2.j1).k(e38.r2, new Object[0]);
                }
            }
            k50 k50Var2 = (k50) sl2Var.c;
            if (k50Var2.h && (i == 3 || i == 5)) {
                k50Var2.h = false;
                k50Var2.b.i();
            }
            k50 k50Var3 = (k50) sl2Var.c;
            if (k50Var3.j && !k50Var3.h) {
                k50Var3.j = false;
                k50Var3.b.o();
            }
        }
    }

    public final boolean o() {
        s();
        if (this.G == 3 && this.n != null) {
            this.h.b("pause requested: durationMs=" + k());
            this.i.removeCallbacks(this.D);
            u(4);
            this.n.e();
            return true;
        }
        return false;
    }

    public final void p() {
        v50 v50Var = this.z;
        if (v50Var == null) {
            h(new IllegalStateException("Output generation is missing"));
            return;
        }
        long k = k();
        this.r = 0L;
        this.s = k;
        this.j.execute(new c(this, v50Var, (byte) 1));
    }

    public final void q() {
        s();
        int i = this.G;
        if (i == 10) {
            return;
        }
        if (i != 8) {
            b();
            return;
        }
        r();
        c();
        u(10);
        m("released");
    }

    public final void r() {
        this.i.removeCallbacks(this.E);
        this.u = false;
        td4 td4Var = this.A;
        if (td4Var != null) {
            td4Var.p0(this.F);
            this.A.h1();
            this.A = null;
        }
    }

    public final void u(int i) {
        int i2 = this.G;
        if (i2 == i) {
            return;
        }
        this.G = i;
        this.h.b("state: " + w50.C(i2) + " -> " + w50.C(i) + ", durationMs=" + t(this.p + this.q));
        n();
    }

    public final void v() {
        this.j.shutdown();
        this.k.shutdown();
    }

    public final void w(long j, long j2, File file) {
        long j3 = this.o + 1;
        this.o = j3;
        v50 v50Var = this.z;
        if (v50Var == null) {
            h(new IllegalStateException("Output generation is missing"));
            return;
        }
        File file2 = v50Var.b;
        u50 u50Var = this.d;
        g50 g50Var = this.h;
        ?? obj = new Object();
        obj.c = this;
        obj.a = j3;
        obj.b = v50Var;
        final d dVar = new d(file2, file, j, j2, u50Var, g50Var, obj);
        this.n = dVar;
        this.q = 0L;
        dVar.k.post(new Runnable() {
            @Override
            public final void run() {
                String str;
                d dVar2 = d.this;
                File file3 = dVar2.b;
                g50 g50Var2 = dVar2.f;
                try {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    AudioRecorderNative a = AudioRecorderNative.a(dVar2.c, dVar2.d, dVar2.a, dVar2.b);
                    dVar2.t = a;
                    if (a != null) {
                        if (dVar2.e == u50.b) {
                            AudioNoiseSuppressor a2 = AudioNoiseSuppressor.a();
                            dVar2.u = a2;
                            if (a2 == null) {
                                g50Var2.b("RNNoise unavailable; recording unprocessed PCM");
                            } else {
                                g50Var2.b("RNNoise started: sampleRate=48000, captureFrameSamples=960");
                            }
                        }
                        long d = dVar2.t.d();
                        StringBuilder sb = new StringBuilder("Opus encoder started: prefix=");
                        if (file3 == null) {
                            str = "none";
                        } else {
                            str = file3.getName() + " " + dVar2.c + ".." + dVar2.d;
                        }
                        sb.append(str);
                        sb.append(", initialBytes=");
                        sb.append(d);
                        sb.append(", queuedChunks=");
                        sb.append(dVar2.m.get());
                        sb.append(", elapsedMs=");
                        sb.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                        g50Var2.b(sb.toString());
                        dVar2.x = SystemClock.elapsedRealtime();
                        if (d > 0) {
                            c50 c50Var = dVar2.g;
                            ((y50) c50Var.c).a((v50) c50Var.b, d);
                            return;
                        }
                        return;
                    }
                    throw new IllegalStateException("Unable to initialize native Opus recorder");
                } catch (Throwable th) {
                    if (dVar2.v == null) {
                        dVar2.f.a("encoding failed", th);
                        dVar2.v = d.a(th);
                        dVar2.n = true;
                    }
                }
            }
        });
        dVar.i.post(new j20(dVar, (byte) 0));
    }
}
