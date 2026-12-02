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
    public final d7d t;
    public final d7d u;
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
                        xVar.o((f7d) arrayList.get(arrayList.size() - 1));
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
                                    f7d f7dVar = (f7d) obj;
                                    if (f7dVar.e == 0) {
                                        xVar.o(f7dVar);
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
                        xVar.o((f7d) arrayList.get(arrayList.size() - 1));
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
                                    f7d f7dVar = (f7d) obj;
                                    if (f7dVar.e == 0) {
                                        xVar.o(f7dVar);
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
        ep5 ep5Var;
        w wVar = (w) this.g.get(Long.valueOf(j));
        if (wVar == null) {
            ep5Var = null;
        } else {
            ep5Var = wVar.a.d;
        }
        ep5 ep5Var2 = ep5Var;
        if (ep5Var2 != null) {
            try {
                ep5Var2.l(wVar.c, j2, i, bArr);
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
        ep5 ep5Var;
        w wVar = (w) this.g.get(Long.valueOf(j));
        if (wVar == null) {
            ep5Var = null;
        } else {
            ep5Var = wVar.a.d;
        }
        if (ep5Var != null) {
            try {
                ep5Var.s(wVar.c, bArr);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override
    public final void d(long j) {
        w wVar = (w) this.g.remove(Long.valueOf(j));
        if (wVar != null) {
            ep5 ep5Var = wVar.a.d;
            if (ep5Var != null) {
                try {
                    ep5Var.r(wVar.c);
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
        ep5 ep5Var;
        w wVar = (w) this.g.get(Long.valueOf(j));
        if (wVar == null) {
            ep5Var = null;
        } else {
            ep5Var = wVar.a.d;
        }
        ep5 ep5Var2 = ep5Var;
        if (ep5Var2 != null) {
            try {
                ep5Var2.K(wVar.c, i, f, f2, i2);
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
        ep5 ep5Var;
        w wVar = (w) this.g.get(Long.valueOf(j));
        if (wVar == null) {
            ep5Var = null;
        } else {
            ep5Var = wVar.a.d;
        }
        if (ep5Var != null) {
            try {
                ep5Var.H(wVar.c);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override
    public final void h(long j, byte[] bArr) {
        ep5 ep5Var;
        w wVar = (w) this.g.get(Long.valueOf(j));
        if (wVar == null) {
            ep5Var = null;
        } else {
            ep5Var = wVar.a.d;
        }
        if (ep5Var != null) {
            try {
                ep5Var.M(wVar.c, bArr);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override
    public final void i(long j, byte[] bArr) {
        ep5 ep5Var;
        w wVar = (w) this.g.get(Long.valueOf(j));
        if (wVar == null) {
            ep5Var = null;
        } else {
            ep5Var = wVar.a.d;
        }
        if (ep5Var != null) {
            try {
                ep5Var.u(wVar.c, bArr);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override
    public final void j(long j, float f, boolean z, boolean z2, boolean z3) {
        ep5 ep5Var;
        w wVar = (w) this.g.get(Long.valueOf(j));
        if (wVar == null) {
            ep5Var = null;
        } else {
            ep5Var = wVar.a.d;
        }
        ep5 ep5Var2 = ep5Var;
        if (ep5Var2 != null) {
            try {
                ep5Var2.k(wVar.c, f, z, z2, z3);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override
    public final void k(long j, int i, float f, float f2, int i2, boolean z, boolean z2, int i3, int i4) {
        ep5 ep5Var;
        w wVar = (w) this.g.get(Long.valueOf(j));
        if (wVar == null) {
            ep5Var = null;
        } else {
            ep5Var = wVar.a.d;
        }
        ep5 ep5Var2 = ep5Var;
        if (ep5Var2 != null) {
            try {
                ep5Var2.x(wVar.c, i, f, f2, i2, z, z2, i3, i4);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override
    public final void l(long j, boolean z) {
        ep5 ep5Var;
        w wVar = (w) this.g.get(Long.valueOf(j));
        if (wVar == null) {
            ep5Var = null;
        } else {
            ep5Var = wVar.a.d;
        }
        if (ep5Var != null) {
            try {
                ep5Var.A(wVar.c, z);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override
    public final void m(long j, float f) {
        ep5 ep5Var;
        w wVar = (w) this.g.get(Long.valueOf(j));
        if (wVar == null) {
            ep5Var = null;
        } else {
            ep5Var = wVar.a.d;
        }
        if (ep5Var != null) {
            try {
                ep5Var.D(wVar.c, f);
            } catch (RemoteException unused) {
            }
        }
    }

    public final defpackage.f7d n(java.util.ArrayList r22, long r23) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.utils.twidget.x.n(java.util.ArrayList, long):f7d");
    }

    public final void o(f7d f7dVar) {
        if (f7dVar.n) {
            return;
        }
        f7dVar.n = true;
        if (f7dVar.d != null && f7dVar.d.asBinder().isBinderAlive()) {
            this.p = SystemClock.elapsedRealtime() + 1000;
        }
        f7dVar.d = null;
        this.c.remove(f7dVar);
        this.d.remove(f7dVar);
        this.b.removeCallbacks(f7dVar.y);
        try {
            this.j.unbindService(f7dVar);
        } catch (RuntimeException unused) {
        }
        this.a.notifyAll();
    }

    public final void p(f7d f7dVar, String str) {
        String str2 = "";
        try {
            List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) this.j.getSystemService("activity")).getHistoricalProcessExitReasons(this.j.getPackageName(), f7dVar.w, 1);
            if (!historicalProcessExitReasons.isEmpty()) {
                ApplicationExitInfo b = dx9.b(historicalProcessExitReasons.get(0));
                str2 = ": exit reason " + b.getReason() + ", status " + b.getStatus() + ", " + b.getDescription() + ", rss " + (b.getRss() >> 10) + " MB";
            }
        } catch (Exception unused) {
        }
        Log.w("WidgetEngine", "process " + f7dVar.a + str2);
        ve4.b(str.concat(str2));
    }

    public final void q(f7d f7dVar, String str) {
        ArrayList arrayList = new ArrayList();
        synchronized (this.a) {
            if (f7dVar.n) {
                return;
            }
            Iterator it = this.g.entrySet().iterator();
            while (it.hasNext()) {
                w wVar = (w) ((Map.Entry) it.next()).getValue();
                if (wVar.a == f7dVar) {
                    arrayList.add(wVar);
                    it.remove();
                }
            }
            if (str != null) {
                if (f7dVar.d == null && f7dVar.b) {
                    this.q = false;
                }
                if (!f7dVar.h) {
                    int i = this.n + 1;
                    this.n = i;
                    if (i >= 3) {
                        this.o = SystemClock.elapsedRealtime() + 60000;
                    }
                }
            }
            o(f7dVar);
            u();
            if (str != null) {
                String str2 = "widget engine process " + f7dVar.a + " " + str + " with " + arrayList.size() + " sessions";
                Log.w("WidgetEngine", str2);
                if (Build.VERSION.SDK_INT >= 30 && f7dVar.w != 0 && this.j != null) {
                    Utilities.e.d(new lyc(this, f7dVar, str2, (byte) 9), 700L);
                } else {
                    ve4.b(str2);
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
                    i = zg7.s1(ygc.t0).l4.C0.f();
                } catch (Exception unused) {
                    i = 6;
                }
                return Math.max(1, Math.min(8, i));
            }
        }
        return 1;
    }

    public final void s(f7d f7dVar) {
        boolean z = f7dVar.n;
        a7d a7dVar = f7dVar.y;
        if (!z) {
            int i = f7dVar.e - 1;
            f7dVar.e = i;
            if (i <= 0) {
                this.a.notifyAll();
                Handler handler = this.b;
                handler.removeCallbacks(a7dVar);
                if (r() <= 1) {
                    if (!this.k || !this.l) {
                        handler.postDelayed(a7dVar, 30000L);
                    }
                } else if (f7dVar.s != 0) {
                    handler.postDelayed(a7dVar, 5000L);
                } else {
                    o(f7dVar);
                    u();
                }
            }
        }
    }

    public final f7d t(boolean z) {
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
        f7d f7dVar = new f7d(this, i, z2, z3);
        f7dVar.r = z;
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
                z4 = context2.bindIsolatedService(intent, 65, "w" + f7dVar.a, w, f7dVar);
            } else {
                z4 = context2.bindService(intent, f7dVar, 65);
            }
        } catch (RuntimeException e) {
            ve4.g(e, true);
            z4 = false;
        }
        if (!z4) {
            try {
                this.j.unbindService(f7dVar);
            } catch (RuntimeException unused) {
            }
            if (z2) {
                this.q = false;
                return t(z);
            }
            knb.g("Widget engine service is unavailable");
            return null;
        }
        this.c.add(f7dVar);
        return f7dVar;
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
                ve4.g(e, true);
            }
        }
    }
}
