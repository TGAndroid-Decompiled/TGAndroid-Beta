package org.telegram.utils.twidget;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import android.view.Choreographer;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
public final class z {
    public static boolean g0;
    public volatile boolean A;
    public volatile boolean B;
    public volatile long C;
    public volatile long D;
    public volatile boolean E;
    public volatile boolean F;
    public volatile boolean G;
    public String H;
    public boolean I;
    public boolean J;
    public boolean K;
    public volatile boolean L;
    public int M;
    public o9d N;
    public o9d O;
    public JSONObject P;
    public boolean Q;
    public f9d R;
    public float[] S;
    public f9d T;
    public String U;
    public long Z;
    public boolean a0;
    public long c0;
    public final Context e;
    public volatile boolean e0;
    public final String f;
    public boolean f0;
    public final boolean g;
    public final String h;
    public final String i;
    public volatile String k;
    public final float l;
    public volatile int t;
    public volatile boolean u;
    public volatile long v;
    public volatile float x;
    public volatile long z;
    public final Handler a = new Handler(Looper.getMainLooper());
    public final WidgetSandboxBackend b = new WidgetSandboxBackend(this);
    public final b c = x.w;
    public volatile s8d d = new s8d(null);
    public volatile String j = "{}";
    public final long m = System.nanoTime();
    public final AtomicBoolean n = new AtomicBoolean();
    public final AtomicBoolean o = new AtomicBoolean();
    public final AtomicBoolean p = new AtomicBoolean();
    public final AtomicBoolean q = new AtomicBoolean();
    public final AtomicBoolean r = new AtomicBoolean();
    public final Object s = new Object();
    public final HashMap w = new HashMap();
    public final AtomicBoolean y = new AtomicBoolean();
    public final m9d V = new m9d(this, (byte) 0);
    public final m9d W = new m9d(this, (byte) 1);
    public final m9d X = new m9d(this, (byte) 2);
    public final ou4 Y = new ou4(this, (byte) 4);
    public final m9d b0 = new m9d(this, (byte) 3);
    public final m9d d0 = new m9d(this, (byte) 4);

    public z(Context context, String str, String str2, String str3, String str4) {
        this.e = context.getApplicationContext();
        this.f = str;
        this.H = str2;
        str2.contains("\"dark\"");
        this.g = true;
        this.h = str3 == null ? "en-US" : str3;
        this.i = str4 == null ? "{}" : str4;
        this.l = context.getResources().getDisplayMetrics().density;
    }

    public static boolean a() {
        for (int i = 0; i < 4; i++) {
            if (uic.h(i).o() && qh7.s1(i).n4.D0.f) {
                return true;
            }
        }
        return false;
    }

    public static void d(Context context) {
        ActivityManager activityManager;
        if (!a() && (activityManager = (ActivityManager) context.getSystemService("activity")) != null && !activityManager.isLowRamDevice()) {
            ms msVar = ms.f;
            if (msVar == null || msVar.a > 0) {
                try {
                    x xVar = x.w;
                    synchronized (xVar.a) {
                        if (xVar.j == null) {
                            xVar.j = context.getApplicationContext();
                        }
                        xVar.k = true;
                        xVar.l = true;
                        xVar.b.removeCallbacks(xVar.v);
                        xVar.w();
                    }
                } catch (Exception e) {
                    if4.g(e, true);
                }
            }
            if (!g0 && msVar != null) {
                g0 = true;
                msVar.d.add(new n9d(context));
            }
        }
    }

    public final void b(boolean z) {
        this.a.post(new ga8((byte) 27, this, z));
    }

    public final void c(r8d r8dVar, p9d[] p9dVarArr, double d, int i, int i2, float f, float f2, int i3, int i4, int i5, v9d v9dVar) {
        Object obj;
        boolean z = this.E;
        if (this.D == 0) {
            long uptimeMillis = SystemClock.uptimeMillis();
            if (this.C == 0) {
                this.C = uptimeMillis;
            }
            if (z) {
                this.D = uptimeMillis;
            }
        }
        Object obj2 = this.s;
        synchronized (obj2) {
            try {
                try {
                    if (this.A) {
                        r8dVar.b();
                        return;
                    }
                    o9d o9dVar = this.O;
                    if (o9dVar != null) {
                        o9dVar.a.b();
                    }
                    try {
                        this.O = new o9d(r8dVar, p9dVarArr, d, i, i2, f, f2, i3, i4, i5, v9dVar, z, this.G);
                        if (!this.Q) {
                            this.Q = true;
                            this.a.post(this.V);
                        }
                        this.t = i2;
                        this.u = true;
                    } catch (Throwable th) {
                        th = th;
                        obj = obj2;
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
                obj = obj2;
            }
        }
    }

    public final void e() {
        if (!this.A && this.v != 0 && !this.J && !this.o.get()) {
            if (!this.n.get()) {
                if (this.L) {
                    if (!this.p.get() && !this.q.get() && !this.r.get()) {
                        return;
                    }
                } else {
                    return;
                }
            }
            this.J = true;
            Choreographer.getInstance().postFrameCallback(this.Y);
        }
    }

    public final void f(String str) {
        if (!this.A && str != null && !str.equals(this.k)) {
            this.k = str;
            long j = this.v;
            if (j != 0) {
                this.c.h(j, str.getBytes(StandardCharsets.UTF_8));
            }
        }
    }

    public final void g(boolean z) {
        if (!this.A && this.L != z) {
            this.L = z;
            if (z) {
                this.Z = SystemClock.uptimeMillis();
            }
            long j = this.v;
            if (j != 0) {
                this.c.l(j, z);
            }
            if (z) {
                e();
            }
        }
    }

    public final void h(int i) {
        long j;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            if (!a()) {
                if (this.M == 0) {
                    this.M = i;
                }
                SystemClock.uptimeMillis();
                Trace.beginSection("WidgetSandbox:Create");
                try {
                    try {
                        if (!this.A) {
                            String str = this.k;
                            String str2 = this.j;
                            if (str != null) {
                                JSONObject jSONObject = new JSONObject(str);
                                JSONObject jSONObject2 = new JSONObject(str2);
                                if (jSONObject.has("content")) {
                                    jSONObject2.put("contentSafeArea", jSONObject.optJSONObject("content"));
                                    jSONObject2.put("safeArea", jSONObject.optJSONObject("device"));
                                    jSONObject2.put("viewportHeight", jSONObject.optDouble("viewportHeight", 0.0d));
                                } else {
                                    jSONObject2.put("contentSafeArea", jSONObject);
                                }
                                str2 = jSONObject2.toString();
                            }
                            b bVar = this.c;
                            Context context = this.e;
                            String str3 = this.f;
                            String str4 = this.H;
                            float f = this.l;
                            j = bVar.b(context, str3, str4, i / f, f, this.g ? 1 : 0, this.h, this.i, str2, fg6.M0(2131742367, null), this.L, this.b);
                            try {
                                SystemClock.uptimeMillis();
                                this.a.post(new a00(this, j, i, this.H, str, (byte) 15));
                            } catch (Exception e) {
                                e = e;
                                if (j != 0) {
                                    l9d.a.execute(new dya(this, j, (byte) 9));
                                }
                                this.a.post(new u8d(this, e, (byte) 5));
                                throw e;
                            }
                        }
                    } catch (Exception e2) {
                        e = e2;
                        j = 0;
                    }
                } finally {
                    Trace.endSection();
                }
            } else {
                fpb.c("Widgets are disabled by the app config");
            }
        } else {
            fpb.c("Start WidgetSandboxSession off UI");
        }
    }

    public final void i(int i, float f, float f2, int i2, boolean z, boolean z2, int i3, int i4) {
        if (i == 0 && this.L) {
            s8d s8dVar = this.d;
            synchronized (s8dVar) {
                s8dVar.d++;
                s8dVar.f = SystemClock.elapsedRealtime();
            }
        }
        long j = this.v;
        if (!this.A && j != 0) {
            this.c.k(j, i, f, f2, i2, z, z2, i3, i4);
        }
    }
}
