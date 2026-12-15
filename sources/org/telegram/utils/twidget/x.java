package org.telegram.utils.twidget;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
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
    public static final x w = new x();
    public static final tc x = new tc((byte) 1);
    public static volatile int y = -1;
    public static volatile boolean z = true;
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
    public volatile String s;
    public boolean t;
    public final fbd u;
    public final fbd v;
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
                        xVar.p((hbd) arrayList.get(arrayList.size() - 1));
                    }
                    xVar.w();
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
                                    hbd hbdVar = (hbd) obj;
                                    if (hbdVar.e == 0) {
                                        xVar.p(hbdVar);
                                    }
                                }
                                return;
                            }
                            return;
                        }
                }
            }
        };
        this.v = new Runnable(this) {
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
                        xVar.p((hbd) arrayList.get(arrayList.size() - 1));
                    }
                    xVar.w();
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
                                    hbd hbdVar = (hbd) obj;
                                    if (hbdVar.e == 0) {
                                        xVar.p(hbdVar);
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
        rr5 rr5Var;
        w wVar = (w) this.g.get(Long.valueOf(j));
        if (wVar == null) {
            rr5Var = null;
        } else {
            rr5Var = wVar.a.d;
        }
        rr5 rr5Var2 = rr5Var;
        if (rr5Var2 != null) {
            try {
                rr5Var2.l(wVar.c, j2, i, bArr);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override
    public final long b(android.content.Context r27, java.lang.String r28, java.lang.String r29, float r30, float r31, int r32, java.lang.String r33, java.lang.String r34, java.lang.String r35, java.lang.String r36, boolean r37, org.telegram.utils.twidget.WidgetSandboxBackend r38) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.utils.twidget.x.b(android.content.Context, java.lang.String, java.lang.String, float, float, int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, org.telegram.utils.twidget.WidgetSandboxBackend):long");
    }

    @Override
    public final void c(long j, byte[] bArr) {
        rr5 rr5Var;
        w wVar = (w) this.g.get(Long.valueOf(j));
        if (wVar == null) {
            rr5Var = null;
        } else {
            rr5Var = wVar.a.d;
        }
        if (rr5Var != null) {
            try {
                rr5Var.s(wVar.c, bArr);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override
    public final void d(long j) {
        w wVar = (w) this.g.remove(Long.valueOf(j));
        if (wVar != null) {
            rr5 rr5Var = wVar.a.d;
            if (rr5Var != null) {
                try {
                    rr5Var.r(wVar.c);
                } catch (RemoteException unused) {
                }
            }
            synchronized (this.a) {
                u(wVar.a);
            }
        }
    }

    @Override
    public final void e(long j, int i, float f, float f2, int i2) {
        rr5 rr5Var;
        w wVar = (w) this.g.get(Long.valueOf(j));
        if (wVar == null) {
            rr5Var = null;
        } else {
            rr5Var = wVar.a.d;
        }
        rr5 rr5Var2 = rr5Var;
        if (rr5Var2 != null) {
            try {
                rr5Var2.K(wVar.c, i, f, f2, i2);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override
    public final void f(long j) {
        w wVar = (w) this.g.get(Long.valueOf(j));
        if (wVar != null) {
            r(wVar.a, "did not answer a tick");
        }
    }

    @Override
    public final void g(long j) {
        rr5 rr5Var;
        w wVar = (w) this.g.get(Long.valueOf(j));
        if (wVar == null) {
            rr5Var = null;
        } else {
            rr5Var = wVar.a.d;
        }
        if (rr5Var != null) {
            try {
                rr5Var.H(wVar.c);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override
    public final void h(long j, byte[] bArr) {
        rr5 rr5Var;
        w wVar = (w) this.g.get(Long.valueOf(j));
        if (wVar == null) {
            rr5Var = null;
        } else {
            rr5Var = wVar.a.d;
        }
        if (rr5Var != null) {
            try {
                rr5Var.M(wVar.c, bArr);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override
    public final void i(long j, byte[] bArr) {
        rr5 rr5Var;
        w wVar = (w) this.g.get(Long.valueOf(j));
        if (wVar == null) {
            rr5Var = null;
        } else {
            rr5Var = wVar.a.d;
        }
        if (rr5Var != null) {
            try {
                rr5Var.u(wVar.c, bArr);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override
    public final void j(long j, float f, boolean z2, boolean z3, boolean z4) {
        rr5 rr5Var;
        w wVar = (w) this.g.get(Long.valueOf(j));
        if (wVar == null) {
            rr5Var = null;
        } else {
            rr5Var = wVar.a.d;
        }
        rr5 rr5Var2 = rr5Var;
        if (rr5Var2 != null) {
            try {
                rr5Var2.k(wVar.c, f, z2, z3, z4);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override
    public final void k(long j, int i, float f, float f2, int i2, boolean z2, boolean z3, int i3, int i4) {
        rr5 rr5Var;
        w wVar = (w) this.g.get(Long.valueOf(j));
        if (wVar == null) {
            rr5Var = null;
        } else {
            rr5Var = wVar.a.d;
        }
        rr5 rr5Var2 = rr5Var;
        if (rr5Var2 != null) {
            try {
                rr5Var2.x(wVar.c, i, f, f2, i2, z2, z3, i3, i4);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override
    public final void l(long j, boolean z2) {
        rr5 rr5Var;
        w wVar = (w) this.g.get(Long.valueOf(j));
        if (wVar == null) {
            rr5Var = null;
        } else {
            rr5Var = wVar.a.d;
        }
        if (rr5Var != null) {
            try {
                rr5Var.A(wVar.c, z2);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override
    public final void m(long j, float f) {
        rr5 rr5Var;
        w wVar = (w) this.g.get(Long.valueOf(j));
        if (wVar == null) {
            rr5Var = null;
        } else {
            rr5Var = wVar.a.d;
        }
        if (rr5Var != null) {
            try {
                rr5Var.D(wVar.c, f);
            } catch (RemoteException unused) {
            }
        }
    }

    public final defpackage.hbd n(java.util.ArrayList r22, long r23) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.utils.twidget.x.n(java.util.ArrayList, long):hbd");
    }

    public final void o() {
        Context context;
        if (!this.t && (context = this.j) != null) {
            this.t = true;
            try {
                ApplicationInfo applicationInfo = context.getApplicationInfo();
                if ((applicationInfo.flags & 268435456) != 0 && applicationInfo.nativeLibraryDir != null && !new File(applicationInfo.nativeLibraryDir, "libtwidget.so").isFile()) {
                    t("Widget engine: libtwidget did not load", "Widget engine: libtwidget did not load: no libtwidget.so in " + applicationInfo.nativeLibraryDir);
                }
            } catch (RuntimeException e) {
                zf4.g(e, true);
            }
        }
    }

    public final void p(hbd hbdVar) {
        if (hbdVar.n) {
            return;
        }
        hbdVar.n = true;
        if (hbdVar.d != null && hbdVar.d.asBinder().isBinderAlive()) {
            this.p = SystemClock.elapsedRealtime() + 1000;
        }
        hbdVar.d = null;
        this.c.remove(hbdVar);
        this.d.remove(hbdVar);
        this.b.removeCallbacks(hbdVar.y);
        try {
            this.j.unbindService(hbdVar);
        } catch (RuntimeException unused) {
        }
        this.a.notifyAll();
    }

    public final void q(hbd hbdVar, String str) {
        String str2 = "";
        try {
            List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) this.j.getSystemService("activity")).getHistoricalProcessExitReasons(this.j.getPackageName(), hbdVar.w, 1);
            if (!historicalProcessExitReasons.isEmpty()) {
                ApplicationExitInfo c = dy9.c(historicalProcessExitReasons.get(0));
                str2 = ": exit reason " + c.getReason() + ", status " + c.getStatus() + ", " + c.getDescription() + ", rss " + (c.getRss() >> 10) + " MB";
            }
        } catch (Exception unused) {
        }
        Log.w("WidgetEngine", "process " + hbdVar.a + str2);
        zf4.b(str.concat(str2));
    }

    public final void r(hbd hbdVar, String str) {
        ArrayList arrayList = new ArrayList();
        synchronized (this.a) {
            if (hbdVar.n) {
                return;
            }
            Iterator it = this.g.entrySet().iterator();
            while (it.hasNext()) {
                w wVar = (w) ((Map.Entry) it.next()).getValue();
                if (wVar.a == hbdVar) {
                    arrayList.add(wVar);
                    it.remove();
                }
            }
            if (str != null) {
                if (hbdVar.d == null && hbdVar.b) {
                    this.q = false;
                }
                if (!hbdVar.h) {
                    int i = this.n + 1;
                    this.n = i;
                    if (i >= 3) {
                        this.o = SystemClock.elapsedRealtime() + 60000;
                    }
                }
            }
            p(hbdVar);
            w();
            if (str != null) {
                String str2 = "widget engine process " + hbdVar.a + " " + str + " with " + arrayList.size() + " sessions";
                Log.w("WidgetEngine", str2);
                if (Build.VERSION.SDK_INT >= 30 && hbdVar.w != 0 && this.j != null) {
                    Utilities.e.c(new szc(this, hbdVar, str2, (byte) 14), 700L);
                } else {
                    zf4.b(str2);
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

    public final int s() {
        int i;
        Context context;
        boolean z2;
        if (Build.VERSION.SDK_INT >= 29) {
            int i2 = y;
            if (i2 >= 0) {
                return Math.max(1, Math.min(8, i2));
            }
            Boolean bool = this.r;
            if (bool == null && (context = this.j) != null) {
                ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
                if (activityManager != null && activityManager.isLowRamDevice()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                bool = Boolean.valueOf(z2);
                this.r = bool;
            }
            if (bool == null || !bool.booleanValue()) {
                try {
                    i = ij7.s1(wkc.t0).n4.C0.f();
                } catch (Exception unused) {
                    i = 6;
                }
                return Math.max(1, Math.min(8, i));
            }
        }
        return 1;
    }

    public final void t(String str, String str2) {
        if (this.s == null) {
            this.s = str;
            if ("Widget engine: libtwidget did not load".equals(str)) {
                zf4.g(new IllegalStateException("widgets are off: ".concat(str2)), true);
            } else {
                zf4.d("widgets are off: ".concat(str2));
            }
            ArrayList arrayList = new ArrayList(this.c);
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                hbd hbdVar = (hbd) obj;
                if (hbdVar.e == 0) {
                    p(hbdVar);
                }
            }
        }
    }

    public final void u(hbd hbdVar) {
        boolean z2 = hbdVar.n;
        q2d q2dVar = hbdVar.y;
        if (!z2) {
            int i = hbdVar.e - 1;
            hbdVar.e = i;
            if (i <= 0) {
                this.a.notifyAll();
                Handler handler = this.b;
                handler.removeCallbacks(q2dVar);
                if (s() <= 1) {
                    if (!this.k || !this.l) {
                        handler.postDelayed(q2dVar, 30000L);
                    }
                } else if (hbdVar.s != 0) {
                    handler.postDelayed(q2dVar, 5000L);
                } else {
                    p(hbdVar);
                    w();
                }
            }
        }
    }

    public final hbd v(boolean z2) {
        boolean z3;
        boolean z4;
        Class cls;
        boolean z5;
        o();
        if (this.s == null) {
            if (this.q && z) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (s() <= 1) {
                z4 = true;
            } else {
                z4 = false;
            }
            int i = this.m + 1;
            this.m = i;
            hbd hbdVar = new hbd(this, i, z3, z4);
            hbdVar.r = z2;
            Context context = this.j;
            if (z3) {
                cls = WidgetEngineService.Forked.class;
            } else {
                cls = WidgetEngineService.class;
            }
            Intent intent = new Intent(context, cls);
            intent.putExtra("shared", z4);
            boolean z6 = o21.a;
            try {
                int i2 = Build.VERSION.SDK_INT;
                Context context2 = this.j;
                if (i2 >= 29) {
                    z5 = context2.bindIsolatedService(intent, 65, "w" + hbdVar.a, x, hbdVar);
                } else {
                    z5 = context2.bindService(intent, hbdVar, 65);
                }
            } catch (RuntimeException e) {
                zf4.g(e, true);
                z5 = false;
            }
            if (!z5) {
                try {
                    this.j.unbindService(hbdVar);
                } catch (RuntimeException unused) {
                }
                if (z3) {
                    this.q = false;
                    return v(z2);
                }
                irb.b("Widget engine service is unavailable");
                return null;
            }
            this.c.add(hbdVar);
            return hbdVar;
        }
        irb.b(this.s);
        return null;
    }

    public final void w() {
        boolean z2;
        int i;
        if (this.j != null && this.k && this.l) {
            o();
            if (this.s == null) {
                int s = s();
                try {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (Build.VERSION.SDK_INT < 29 && elapsedRealtime < this.p) {
                        this.b.removeCallbacks(this.u);
                        this.b.postDelayed(this.u, (this.p - elapsedRealtime) + 20);
                        return;
                    }
                    if (this.n >= 3 && elapsedRealtime < this.o) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (s <= 1) {
                        if (this.c.isEmpty() && z2) {
                            v(true);
                            return;
                        }
                        return;
                    }
                    if (elapsedRealtime < this.f) {
                        i = this.e;
                    } else {
                        i = 1;
                    }
                    while (this.d.size() < i && this.c.size() < s && z2) {
                        this.d.add(v(true));
                    }
                } catch (RuntimeException e) {
                    zf4.g(e, true);
                }
            }
        }
    }
}
