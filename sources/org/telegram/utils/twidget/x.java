package org.telegram.utils.twidget;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicLong;
import org.telegram.messenger.Utilities;
import org.telegram.utils.twidget.WidgetEngineService;
import org.telegram.utils.twidget.x;
public final class x extends b {
    public static final x v = new x();
    public static final pc w = new pc((byte) 1);
    public static volatile int x = -1;
    public static volatile boolean y = true;
    public int e;
    public long f;
    public Context j;
    public boolean k;
    public int m;
    public int n;
    public long o;
    public long p;
    public boolean q;
    public Boolean r;
    public volatile boolean s;
    public final c7d t;
    public final c7d u;
    public final Object a = new Object();
    public final Handler b = new Handler(Looper.getMainLooper());
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final ConcurrentHashMap g = new ConcurrentHashMap();
    public final AtomicLong h = new AtomicLong();
    public final Semaphore i = new Semaphore(12);
    public boolean l = true;

    public x() {
        this.q = Build.VERSION.SDK_INT >= 29;
        this.t = new Runnable(this) {
            public final x b;

            {
                this.b = this;
            }

            private final void a() {
                int i;
                x xVar = this.b;
                synchronized (xVar.a) {
                    if (SystemClock.elapsedRealtime() < xVar.f) {
                        i = xVar.e;
                    } else {
                        i = 1;
                    }
                    while (xVar.d.size() > i) {
                        ArrayList arrayList = xVar.d;
                        xVar.o((e7d) arrayList.get(arrayList.size() - 1));
                    }
                    xVar.u();
                }
            }

            @Override
            public final void run() {
                switch (r2) {
                    case 0:
                        a();
                        return;
                    default:
                        x xVar = this.b;
                        synchronized (xVar.a) {
                            if (!xVar.l) {
                                ArrayList arrayList = new ArrayList(xVar.c);
                                int size = arrayList.size();
                                int i = 0;
                                while (i < size) {
                                    Object obj = arrayList.get(i);
                                    i++;
                                    e7d e7dVar = (e7d) obj;
                                    if (e7dVar.e == 0) {
                                        xVar.o(e7dVar);
                                    }
                                }
                                return;
                            }
                            return;
                        }
                }
            }
        };
        this.u = new Runnable(this) {
            public final x b;

            {
                this.b = this;
            }

            private final void a() {
                int i;
                x xVar = this.b;
                synchronized (xVar.a) {
                    if (SystemClock.elapsedRealtime() < xVar.f) {
                        i = xVar.e;
                    } else {
                        i = 1;
                    }
                    while (xVar.d.size() > i) {
                        ArrayList arrayList = xVar.d;
                        xVar.o((e7d) arrayList.get(arrayList.size() - 1));
                    }
                    xVar.u();
                }
            }

            @Override
            public final void run() {
                switch (r2) {
                    case 0:
                        a();
                        return;
                    default:
                        x xVar = this.b;
                        synchronized (xVar.a) {
                            if (!xVar.l) {
                                ArrayList arrayList = new ArrayList(xVar.c);
                                int size = arrayList.size();
                                int i = 0;
                                while (i < size) {
                                    Object obj = arrayList.get(i);
                                    i++;
                                    e7d e7dVar = (e7d) obj;
                                    if (e7dVar.e == 0) {
                                        xVar.o(e7dVar);
                                    }
                                }
                                return;
                            }
                            return;
                        }
                }
            }
        };
    }

    @Override
    public final void a(long j, long j2, int i, byte[] bArr) {
        dp5 dp5Var;
        w wVar = (w) this.g.get(Long.valueOf(j));
        if (wVar == null) {
            dp5Var = null;
        } else {
            dp5Var = wVar.a.d;
        }
        dp5 dp5Var2 = dp5Var;
        if (dp5Var2 != null) {
            try {
                dp5Var2.l(wVar.c, j2, i, bArr);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override
    public final long b(android.content.Context r26, java.lang.String r27, java.lang.String r28, float r29, float r30, int r31, java.lang.String r32, java.lang.String r33, java.lang.String r34, java.lang.String r35, boolean r36, org.telegram.utils.twidget.WidgetSandboxBackend r37) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.utils.twidget.x.b(android.content.Context, java.lang.String, java.lang.String, float, float, int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, org.telegram.utils.twidget.WidgetSandboxBackend):long");
    }

    @Override
    public final void c(long j, byte[] bArr) {
        dp5 dp5Var;
        w wVar = (w) this.g.get(Long.valueOf(j));
        if (wVar == null) {
            dp5Var = null;
        } else {
            dp5Var = wVar.a.d;
        }
        if (dp5Var != null) {
            try {
                dp5Var.s(wVar.c, bArr);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override
    public final void d(long j) {
        w wVar = (w) this.g.remove(Long.valueOf(j));
        if (wVar != null) {
            dp5 dp5Var = wVar.a.d;
            if (dp5Var != null) {
                try {
                    dp5Var.r(wVar.c);
                } catch (RemoteException unused) {
                }
            }
            synchronized (this.a) {
                s(wVar.a);
            }
        }
    }

    @Override
    public final void e(long j, int i, float f, float f2, int i2) {
        dp5 dp5Var;
        w wVar = (w) this.g.get(Long.valueOf(j));
        if (wVar == null) {
            dp5Var = null;
        } else {
            dp5Var = wVar.a.d;
        }
        dp5 dp5Var2 = dp5Var;
        if (dp5Var2 != null) {
            try {
                dp5Var2.K(wVar.c, i, f, f2, i2);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override
    public final void f(long j) {
        w wVar = (w) this.g.get(Long.valueOf(j));
        if (wVar != null) {
            q(wVar.a, "did not answer a tick");
        }
    }

    @Override
    public final void g(long j) {
        dp5 dp5Var;
        w wVar = (w) this.g.get(Long.valueOf(j));
        if (wVar == null) {
            dp5Var = null;
        } else {
            dp5Var = wVar.a.d;
        }
        if (dp5Var != null) {
            try {
                dp5Var.H(wVar.c);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override
    public final void h(long j, byte[] bArr) {
        dp5 dp5Var;
        w wVar = (w) this.g.get(Long.valueOf(j));
        if (wVar == null) {
            dp5Var = null;
        } else {
            dp5Var = wVar.a.d;
        }
        if (dp5Var != null) {
            try {
                dp5Var.M(wVar.c, bArr);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override
    public final void i(long j, byte[] bArr) {
        dp5 dp5Var;
        w wVar = (w) this.g.get(Long.valueOf(j));
        if (wVar == null) {
            dp5Var = null;
        } else {
            dp5Var = wVar.a.d;
        }
        if (dp5Var != null) {
            try {
                dp5Var.u(wVar.c, bArr);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override
    public final void j(long j, float f, boolean z, boolean z2, boolean z3) {
        dp5 dp5Var;
        w wVar = (w) this.g.get(Long.valueOf(j));
        if (wVar == null) {
            dp5Var = null;
        } else {
            dp5Var = wVar.a.d;
        }
        dp5 dp5Var2 = dp5Var;
        if (dp5Var2 != null) {
            try {
                dp5Var2.k(wVar.c, f, z, z2, z3);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override
    public final void k(long j, int i, float f, float f2, int i2, boolean z, boolean z2, int i3, int i4) {
        dp5 dp5Var;
        w wVar = (w) this.g.get(Long.valueOf(j));
        if (wVar == null) {
            dp5Var = null;
        } else {
            dp5Var = wVar.a.d;
        }
        dp5 dp5Var2 = dp5Var;
        if (dp5Var2 != null) {
            try {
                dp5Var2.x(wVar.c, i, f, f2, i2, z, z2, i3, i4);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override
    public final void l(long j, boolean z) {
        dp5 dp5Var;
        w wVar = (w) this.g.get(Long.valueOf(j));
        if (wVar == null) {
            dp5Var = null;
        } else {
            dp5Var = wVar.a.d;
        }
        if (dp5Var != null) {
            try {
                dp5Var.A(wVar.c, z);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override
    public final void m(long j, float f) {
        dp5 dp5Var;
        w wVar = (w) this.g.get(Long.valueOf(j));
        if (wVar == null) {
            dp5Var = null;
        } else {
            dp5Var = wVar.a.d;
        }
        if (dp5Var != null) {
            try {
                dp5Var.D(wVar.c, f);
            } catch (RemoteException unused) {
            }
        }
    }

    public final defpackage.e7d n(java.util.ArrayList r22, long r23) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.utils.twidget.x.n(java.util.ArrayList, long):e7d");
    }

    public final void o(e7d e7dVar) {
        if (e7dVar.n) {
            return;
        }
        e7dVar.n = true;
        if (e7dVar.d != null && e7dVar.d.asBinder().isBinderAlive()) {
            this.p = SystemClock.elapsedRealtime() + 1000;
        }
        e7dVar.d = null;
        this.c.remove(e7dVar);
        this.d.remove(e7dVar);
        this.b.removeCallbacks(e7dVar.y);
        try {
            this.j.unbindService(e7dVar);
        } catch (RuntimeException unused) {
        }
        this.a.notifyAll();
    }

    public final void p(e7d e7dVar, String str) {
        String str2 = "";
        try {
            List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) this.j.getSystemService("activity")).getHistoricalProcessExitReasons(this.j.getPackageName(), e7dVar.w, 1);
            if (!historicalProcessExitReasons.isEmpty()) {
                ApplicationExitInfo b = cx9.b(historicalProcessExitReasons.get(0));
                str2 = ": exit reason " + b.getReason() + ", status " + b.getStatus() + ", " + b.getDescription() + ", rss " + (b.getRss() >> 10) + " MB";
            }
        } catch (Exception unused) {
        }
        Log.w("WidgetEngine", "process " + e7dVar.a + str2);
        ue4.b(str.concat(str2));
    }

    public final void q(e7d e7dVar, String str) {
        ArrayList arrayList = new ArrayList();
        synchronized (this.a) {
            if (e7dVar.n) {
                return;
            }
            Iterator it = this.g.entrySet().iterator();
            while (it.hasNext()) {
                w wVar = (w) ((Map.Entry) it.next()).getValue();
                if (wVar.a == e7dVar) {
                    arrayList.add(wVar);
                    it.remove();
                }
            }
            if (str != null) {
                if (e7dVar.d == null && e7dVar.b) {
                    this.q = false;
                }
                if (!e7dVar.h) {
                    int i = this.n + 1;
                    this.n = i;
                    if (i >= 3) {
                        this.o = SystemClock.elapsedRealtime() + 60000;
                    }
                }
            }
            o(e7dVar);
            u();
            if (str != null) {
                String str2 = "widget engine process " + e7dVar.a + " " + str + " with " + arrayList.size() + " sessions";
                Log.w("WidgetEngine", str2);
                if (Build.VERSION.SDK_INT >= 30 && e7dVar.w != 0 && this.j != null) {
                    Utilities.e.d(new kyc(this, e7dVar, str2, (byte) 9), 700L);
                } else {
                    ue4.b(str2);
                }
            }
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ((w) obj).b.session().b(false);
            }
        }
    }

    public final int r() {
        int i;
        Context context;
        boolean z;
        if (Build.VERSION.SDK_INT >= 29) {
            int i2 = x;
            if (i2 >= 0) {
                return Math.max(1, Math.min(8, i2));
            }
            Boolean bool = this.r;
            if (bool == null && (context = this.j) != null) {
                ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
                if (activityManager != null && activityManager.isLowRamDevice()) {
                    z = true;
                } else {
                    z = false;
                }
                bool = Boolean.valueOf(z);
                this.r = bool;
            }
            if (bool == null || !bool.booleanValue()) {
                try {
                    i = yg7.s1(xgc.t0).l4.D0.f();
                } catch (Exception unused) {
                    i = 6;
                }
                return Math.max(1, Math.min(8, i));
            }
        }
        return 1;
    }

    public final void s(e7d e7dVar) {
        boolean z = e7dVar.n;
        z6d z6dVar = e7dVar.y;
        if (!z) {
            int i = e7dVar.e - 1;
            e7dVar.e = i;
            if (i <= 0) {
                this.a.notifyAll();
                Handler handler = this.b;
                handler.removeCallbacks(z6dVar);
                if (r() <= 1) {
                    if (!this.k || !this.l) {
                        handler.postDelayed(z6dVar, 30000L);
                    }
                } else if (e7dVar.s != 0) {
                    handler.postDelayed(z6dVar, 5000L);
                } else {
                    o(e7dVar);
                    u();
                }
            }
        }
    }

    public final e7d t(boolean z) {
        boolean z2;
        boolean z3;
        Class cls;
        boolean z4;
        if (this.q && y) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (r() <= 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        int i = this.m + 1;
        this.m = i;
        e7d e7dVar = new e7d(this, i, z2, z3);
        e7dVar.r = z;
        Context context = this.j;
        if (z2) {
            cls = WidgetEngineService.Forked.class;
        } else {
            cls = WidgetEngineService.class;
        }
        Intent intent = new Intent(context, cls);
        intent.putExtra("shared", z3);
        boolean z5 = d21.a;
        try {
            int i2 = Build.VERSION.SDK_INT;
            Context context2 = this.j;
            if (i2 >= 29) {
                z4 = context2.bindIsolatedService(intent, 65, "w" + e7dVar.a, w, e7dVar);
            } else {
                z4 = context2.bindService(intent, e7dVar, 65);
            }
        } catch (RuntimeException e) {
            ue4.g(e, true);
            z4 = false;
        }
        if (!z4) {
            try {
                this.j.unbindService(e7dVar);
            } catch (RuntimeException unused) {
            }
            if (z2) {
                this.q = false;
                return t(z);
            }
            jnb.g("Widget engine service is unavailable");
            return null;
        }
        this.c.add(e7dVar);
        return e7dVar;
    }

    public final void u() {
        boolean z;
        int i;
        if (this.j != null && this.k && this.l && !this.s) {
            int r = r();
            try {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (Build.VERSION.SDK_INT < 29 && elapsedRealtime < this.p) {
                    this.b.removeCallbacks(this.t);
                    this.b.postDelayed(this.t, (this.p - elapsedRealtime) + 20);
                    return;
                }
                if (this.n >= 3 && elapsedRealtime < this.o) {
                    z = false;
                } else {
                    z = true;
                }
                if (r <= 1) {
                    if (this.c.isEmpty() && z) {
                        t(true);
                        return;
                    }
                    return;
                }
                if (elapsedRealtime < this.f) {
                    i = this.e;
                } else {
                    i = 1;
                }
                while (this.d.size() < i && this.c.size() < r && z) {
                    this.d.add(t(true));
                }
            } catch (RuntimeException e) {
                ue4.g(e, true);
            }
        }
    }
}
