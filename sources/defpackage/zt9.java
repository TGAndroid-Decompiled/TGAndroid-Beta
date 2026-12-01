package defpackage;

import android.content.Context;
import android.graphics.Matrix;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import java.io.File;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.r;
public final class zt9 {
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public volatile boolean I;
    public long J;
    public long K;
    public long L;
    public long M;
    public long O;
    public long P;
    public int Q;
    public int R;
    public int S;
    public boolean T;
    public volatile vt9 U;
    public volatile ts9 V;
    public volatile File W;
    public y74 X;
    public final Context a;
    public final l30 a0;
    public final ut5 b;
    public final File c;
    public final th4 d;
    public final wt9 e;
    public final t25 f;
    public final fs9 l;
    public final js9 m;
    public final xt9 n;
    public final int o;
    public final ut9 p;
    public final boolean q;
    public final char r;
    public st9 s;
    public st9 t;
    public tt9 u;
    public ut9 v;
    public boolean x;
    public boolean y;
    public boolean z;
    public final Object g = new Object();
    public final Matrix h = new Matrix();
    public final Handler i = new Handler(Looper.getMainLooper());
    public final ExecutorService j = Executors.newSingleThreadExecutor(new h30((byte) 7));
    public final ExecutorService k = Executors.newSingleThreadExecutor(new h30((byte) 8));
    public int b0 = 1;
    public int c0 = 1;
    public float w = 1.0f;
    public long N = 1;
    public final kt9 Y = new kt9(this, (byte) 1);
    public final f87 Z = new f87(this, (byte) 23);

    public zt9(qt9 qt9Var) {
        Context context;
        tm8 tm8Var = new tm8(this, (byte) 11);
        this.a0 = new l30(this, (byte) 1);
        v();
        Context context2 = qt9Var.a;
        Context applicationContext = context2.getApplicationContext();
        if (applicationContext == null) {
            context = context2;
        } else {
            context = applicationContext;
        }
        this.a = context;
        ut5 ut5Var = qt9Var.b;
        this.b = ut5Var;
        File file = qt9Var.c;
        this.c = file == null ? context.getCacheDir() : file;
        this.s = qt9Var.d;
        xt9 xt9Var = qt9Var.e;
        this.n = xt9Var;
        int i = qt9Var.h;
        this.o = i;
        tt9 tt9Var = qt9Var.f;
        ut9 ut9Var = qt9Var.g;
        this.p = ut9Var;
        this.r = (char) 60000;
        boolean z = qt9Var.i;
        boolean z2 = qt9Var.j;
        this.q = z2;
        this.d = qt9Var.k;
        this.e = qt9Var.l;
        this.f = qt9Var.m;
        js9 js9Var = new js9();
        this.m = js9Var;
        StringBuilder sb = new StringBuilder("session created: device=");
        sb.append(Build.MANUFACTURER);
        sb.append(" ");
        sb.append(Build.MODEL);
        sb.append(", sdk=");
        sb.append(Build.VERSION.SDK_INT);
        sb.append(", output=");
        sb.append((int) xt9Var.a);
        sb.append("x");
        et2.v(sb, xt9Var.a, ", bitrate=", i, ", cameraMode=");
        sb.append(tt9Var);
        sb.append(", fps=");
        sb.append((int) ut9Var.a);
        sb.append(", composition=");
        sb.append(z);
        sb.append(", appendOnlyOutput=");
        sb.append(z2);
        sb.append(", facing=");
        sb.append(this.s);
        sb.append(", maxDurationMs=60000");
        js9Var.b(sb.toString());
        this.l = new fs9(context, ut5Var, xt9Var, i, tt9Var, ut9Var, z, js9Var, tm8Var);
    }

    public static long f(long j) {
        return (System.nanoTime() - j) / 1000000;
    }

    public static void v() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        nmb.g("RoundVideoSession must be used from the main thread");
    }

    public final boolean a() {
        v();
        int i = this.b0;
        if (i != 10 && i != 8) {
            this.m.b("cancel requested: state=".concat(jm9.A(this.b0)));
            b(3, true);
            e();
            t();
            x(10);
            if (!this.F && !this.l.W()) {
                i();
                return true;
            }
            this.F = true;
            this.D = true;
            return true;
        }
        return false;
    }

    public final boolean b(int i, boolean z) {
        synchronized (this.g) {
            vt9 vt9Var = this.U;
            if (vt9Var != null && vt9Var.e && !z) {
                return false;
            }
            this.I = true;
            if (vt9Var != null && !vt9Var.d) {
                vt9Var.d = true;
                js9 js9Var = this.m;
                js9Var.b("output generation invalidated: id=" + vt9Var.a + ", reason=" + jm9.z(i) + ", availableSize=" + vt9Var.c);
                this.k.execute(new jt9(this, vt9Var, i, (byte) 0));
            }
            return true;
        }
    }

    public final void c(boolean z) {
        synchronized (this.g) {
            g();
            File d = d("round_video_");
            long j = this.N;
            this.N = 1 + j;
            vt9 vt9Var = new vt9(j, d);
            this.U = vt9Var;
            this.V = new ts9(d, this.n.a, z, this.q, this.m, new sc8(this, vt9Var, (byte) 26));
            js9 js9Var = this.m;
            js9Var.b("output generation started: id=" + j + ", includeAudio=" + z + ", file=" + d.getName());
            this.k.execute(new ls9(this, vt9Var, d, (byte) 1));
        }
    }

    public final File d(String str) {
        File file = this.c;
        if (file.exists()) {
            if (!file.isDirectory()) {
                ag.g(file, "Round-video output path is not a directory: ");
                return null;
            }
        } else if (!file.mkdirs() && !file.isDirectory()) {
            ag.g(file, "Cannot create round-video output directory: ");
            return null;
        }
        return File.createTempFile(str, ".mp4", file);
    }

    public final void e() {
        this.x = false;
        fs9 fs9Var = this.l;
        fs9Var.T(0.0f);
        fs9Var.S(false);
        w(false);
    }

    public final void g() {
        if (!this.I) {
            return;
        }
        dt3.d("Round-video operation was cancelled");
    }

    public final void h(Exception exc) {
        int i = this.b0;
        if (i != 9 && i != 10) {
            this.m.a("fatal error in state=".concat(jm9.A(this.b0)), exc);
            if (b(4, false)) {
                e();
                t();
                this.i.removeCallbacks(this.Y);
                vt9 vt9Var = this.U;
                if (vt9Var != null) {
                    this.k.execute(new jt9(this, vt9Var, exc));
                }
                x(9);
                m("error");
                r rVar = (r) this.d.b;
                rVar.x();
                zd4.g(exc, true);
                hpb hpbVar = rVar.U;
                if (hpbVar != null) {
                    hpbVar.d(true);
                }
                rVar.U = null;
                if (rVar.b0) {
                    rVar.b0 = false;
                    rVar.Q = null;
                } else {
                    MediaController.z().b0(false);
                    if (rVar.i0) {
                        rVar.s(6);
                    } else {
                        kr7.f(rVar.h).k(kr7.m2, Integer.valueOf(rVar.n));
                    }
                    rVar.w(false);
                }
                if (!this.F && !this.l.W()) {
                    i();
                    return;
                }
                this.F = true;
                this.D = true;
            }
        }
    }

    public final void i() {
        if (this.G) {
            return;
        }
        this.G = true;
        m("cancelled");
        kt9 kt9Var = new kt9(this, (byte) 0);
        ExecutorService executorService = this.j;
        executorService.execute(kt9Var);
        this.l.K();
        this.i.removeCallbacksAndMessages(null);
        executorService.shutdown();
        this.k.shutdown();
    }

    public final long j() {
        v();
        if (this.b0 != 3) {
            return this.J;
        }
        return Math.min(this.r, (SystemClock.elapsedRealtime() + this.J) - this.K);
    }

    public final void k(vt9 vt9Var, int i) {
        synchronized (this.g) {
            if (!vt9Var.d && !vt9Var.e) {
                vt9Var.d = true;
                js9 js9Var = this.m;
                js9Var.b("output generation invalidated: id=" + vt9Var.a + ", reason=" + jm9.z(i) + ", availableSize=" + vt9Var.c);
                this.k.execute(new jt9(this, vt9Var, i, (byte) 1));
            }
        }
    }

    public final boolean l() {
        long j = this.P;
        if (j <= 0) {
            j = this.J;
        }
        if (j <= this.r && this.L <= 0 && this.M + 10 >= j) {
            return false;
        }
        return true;
    }

    public final void m(String str) {
        long j;
        if (this.T) {
            return;
        }
        this.T = true;
        vt9 vt9Var = this.U;
        js9 js9Var = this.m;
        StringBuilder p = vo8.p("session summary: terminal=", str, ", state=");
        p.append(jm9.A(this.b0));
        p.append(", durationMs=");
        p.append(j());
        p.append(", pauses=");
        p.append(this.Q);
        p.append(", resumes=");
        p.append(this.R);
        p.append(", cameraSwitches=");
        p.append(this.S);
        p.append(", facing=");
        p.append(this.t);
        p.append(", cameraMode=");
        p.append(this.u);
        p.append(", generation=");
        long j2 = 0;
        if (vt9Var == null) {
            j = 0;
        } else {
            j = vt9Var.a;
        }
        p.append(j);
        p.append(", availableSize=");
        if (vt9Var != null) {
            j2 = vt9Var.c;
        }
        p.append(j2);
        js9Var.b(p.toString());
    }

    public final void n() {
        st9 st9Var = this.s;
        st9 st9Var2 = this.t;
        rt9 rt9Var = new rt9(st9Var, st9Var2, this.c0, this.w);
        r rVar = (r) this.d.b;
        rVar.T = rt9Var;
        if (st9Var2 != null) {
            hnd.i.b(st9Var2);
        }
        rVar.z();
    }

    public final void o() {
        int i;
        int i2 = this.b0;
        long j = this.J;
        boolean z = this.A;
        yt9 yt9Var = new yt9(i2, j, this.K, this.r, z, this.z, this.x);
        r rVar = (r) this.d.b;
        yt9 yt9Var2 = rVar.S;
        int i3 = rVar.h;
        if (yt9Var2 == null) {
            i = 0;
        } else {
            i = yt9Var2.a;
        }
        rVar.S = yt9Var;
        if (i == 3 && i2 != 3) {
            rVar.t(true);
        }
        rVar.x0 = Math.max(rVar.x0, j);
        if (i2 != 3) {
            rVar.setRecordingUiFrameClockActive(false);
            rVar.x.setProgress(((float) j) / yt9Var.d);
        } else {
            if (!rVar.F0) {
                rVar.F0 = true;
                kr7.e().k(kr7.j1, 512);
            }
            rVar.o();
            rVar.setRecordingUiFrameClockActive(true);
            rVar.B();
            if (!rVar.i0) {
                rVar.i0 = true;
                kr7.f(i3).k(kr7.l2, Integer.valueOf(rVar.n), Boolean.FALSE);
            } else if (rVar.j0) {
                rVar.j0 = false;
                kr7.f(i3).k(kr7.p2, new Object[0]);
            }
        }
        if (i2 == 8 || i2 == 9 || i2 == 10) {
            rVar.g();
            rVar.x();
        }
        if (i == 3 && i2 == 4) {
            rVar.s(2);
        }
        rVar.z();
        if (rVar.W != null && !rVar.a0) {
            gl.d3(new rt5(rVar, (byte) 1));
        }
        if (z && rVar.getWindowVisibility() != 0) {
            gl.d3(new rt5(rVar, (byte) 2));
        }
    }

    public final void p() {
        y74 y74Var;
        v();
        if (this.b0 == 5 && (y74Var = this.X) != null) {
            y74Var.V(false);
            z(false);
            this.X.k();
            this.d.getClass();
        }
    }

    public final void q() {
        v();
        if (this.b0 != 3) {
            return;
        }
        this.J = j();
        this.Q++;
        this.m.b("pause requested: durationMs=" + this.J);
        e();
        this.i.removeCallbacks(this.Y);
        x(4);
        boolean W = this.l.W();
        this.F = W;
        if (!W) {
            h(new IllegalStateException("Unable to stop the camera segment"));
        }
    }

    public final void r() {
        y74 y74Var;
        v();
        if (this.b0 == 5 && (y74Var = this.X) != null) {
            long k = y74Var.k();
            long j = this.L;
            if (k < j || k >= this.M) {
                this.X.k1(j);
            }
            this.X.V(true);
            z(true);
        }
    }

    public final void s() {
        v();
        int i = this.b0;
        if (i == 10) {
            if (!this.G) {
                i();
            }
        } else if (i == 7) {
            if (this.H) {
                return;
            }
            this.H = true;
            this.m.b("release deferred: output is still finishing");
            e();
            t();
        } else if (i != 8) {
            a();
        } else {
            e();
            t();
            this.l.K();
            this.G = true;
            x(10);
            m("released");
            this.i.removeCallbacksAndMessages(null);
            this.j.shutdown();
            this.k.shutdown();
        }
    }

    public final void t() {
        this.i.removeCallbacks(this.Z);
        this.A = false;
        y74 y74Var = this.X;
        if (y74Var == null) {
            return;
        }
        y74Var.p0(this.a0);
        y74 y74Var2 = this.X;
        y74Var2.y1();
        ut5 ut5Var = this.b;
        if (ut5Var != null && ut5Var == y74Var2.X) {
            y74Var2.y1();
            y74Var2.i1();
            y74Var2.q1(null);
            y74Var2.f1(0, 0);
        }
        this.X.g1();
        this.X = null;
    }

    public final void u(File file, int i, long j, long j2, boolean z, int i2) {
        long nanoTime = System.nanoTime();
        js9 js9Var = this.m;
        StringBuilder o = vo8.o(j, "final range remux started: range=", "..");
        o.append(j2);
        o.append(", includeAudio=");
        o.append(z);
        o.append(", reason=");
        o.append(jm9.z(i2));
        js9Var.b(o.toString());
        g();
        k(this.U, i2);
        c(z);
        g();
        ts9 ts9Var = this.V;
        int i3 = i;
        short s = this.n.a;
        int i4 = this.o;
        if (i3 <= 0) {
            i3 = this.p.a;
        }
        it9 a = q3f.a(file, ts9Var, j, j2, z, new ht9(s, i4, i3));
        this.V.g();
        long h = this.V.h();
        js9 js9Var2 = this.m;
        StringBuilder o2 = vo8.o(h, "final range remux completed: durationMs=", ", requestedDurationMs=");
        o2.append(j2 - j);
        o2.append(", actualStartMs=");
        o2.append(a.a);
        o2.append(", mode=");
        o2.append(a.c);
        o2.append(", size=");
        o2.append(this.V.a.length());
        o2.append(", elapsedMs=");
        o2.append(f(nanoTime));
        js9Var2.b(o2.toString());
        g();
        this.k.execute(new ot9(this, this.U, this.V.a, h, z));
    }

    public final void w(boolean z) {
        if (this.y != z) {
            this.y = z;
            t25 t25Var = this.f;
            if (t25Var != null) {
                ((r) t25Var.b).setScreenFlashEnabled(z);
            }
        }
    }

    public final void x(int i) {
        int i2 = this.b0;
        this.b0 = i;
        this.m.b("state: " + jm9.A(i2) + " -> " + jm9.A(i) + ", durationMs=" + j());
        o();
    }

    public final void y(float f) {
        v();
        if (this.b0 == 3 && !this.z) {
            this.l.T(Math.max(0.0f, Math.min(1.0f, f)));
        }
    }

    public final void z(boolean z) {
        if (this.A == z) {
            return;
        }
        this.A = z;
        Handler handler = this.i;
        f87 f87Var = this.Z;
        handler.removeCallbacks(f87Var);
        if (z) {
            handler.post(f87Var);
        }
        this.d.getClass();
        o();
    }
}
