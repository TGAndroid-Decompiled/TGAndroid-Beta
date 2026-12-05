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
    public static final qc x = new qc((byte) 1);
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
    public final u8d u;
    public final u8d v;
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
                        xVar.p((w8d) arrayList.get(arrayList.size() - 1));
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
                                    w8d w8dVar = (w8d) obj;
                                    if (w8dVar.e == 0) {
                                        xVar.p(w8dVar);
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
                        xVar.p((w8d) arrayList.get(arrayList.size() - 1));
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
                                    w8d w8dVar = (w8d) obj;
                                    if (w8dVar.e == 0) {
                                        xVar.p(w8dVar);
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
        mp5 mp5Var;
        w wVar = (w) this.g.get(Long.valueOf(j));
        if (wVar == null) {
            mp5Var = null;
        } else {
            mp5Var = wVar.a.d;
        }
        mp5 mp5Var2 = mp5Var;
        if (mp5Var2 != null) {
            try {
                mp5Var2.l(wVar.c, j2, i, bArr);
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
        mp5 mp5Var;
        w wVar = (w) this.g.get(Long.valueOf(j));
        if (wVar == null) {
            mp5Var = null;
        } else {
            mp5Var = wVar.a.d;
        }
        if (mp5Var != null) {
            try {
                mp5Var.s(wVar.c, bArr);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override
    public final void d(long j) {
        w wVar = (w) this.g.remove(Long.valueOf(j));
        if (wVar != null) {
            mp5 mp5Var = wVar.a.d;
            if (mp5Var != null) {
                try {
                    mp5Var.r(wVar.c);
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
        mp5 mp5Var;
        w wVar = (w) this.g.get(Long.valueOf(j));
        if (wVar == null) {
            mp5Var = null;
        } else {
            mp5Var = wVar.a.d;
        }
        mp5 mp5Var2 = mp5Var;
        if (mp5Var2 != null) {
            try {
                mp5Var2.K(wVar.c, i, f, f2, i2);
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
        mp5 mp5Var;
        w wVar = (w) this.g.get(Long.valueOf(j));
        if (wVar == null) {
            mp5Var = null;
        } else {
            mp5Var = wVar.a.d;
        }
        if (mp5Var != null) {
            try {
                mp5Var.H(wVar.c);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override
    public final void h(long j, byte[] bArr) {
        mp5 mp5Var;
        w wVar = (w) this.g.get(Long.valueOf(j));
        if (wVar == null) {
            mp5Var = null;
        } else {
            mp5Var = wVar.a.d;
        }
        if (mp5Var != null) {
            try {
                mp5Var.M(wVar.c, bArr);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override
    public final void i(long j, byte[] bArr) {
        mp5 mp5Var;
        w wVar = (w) this.g.get(Long.valueOf(j));
        if (wVar == null) {
            mp5Var = null;
        } else {
            mp5Var = wVar.a.d;
        }
        if (mp5Var != null) {
            try {
                mp5Var.u(wVar.c, bArr);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override
    public final void j(long j, float f, boolean z2, boolean z3, boolean z4) {
        mp5 mp5Var;
        w wVar = (w) this.g.get(Long.valueOf(j));
        if (wVar == null) {
            mp5Var = null;
        } else {
            mp5Var = wVar.a.d;
        }
        mp5 mp5Var2 = mp5Var;
        if (mp5Var2 != null) {
            try {
                mp5Var2.k(wVar.c, f, z2, z3, z4);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override
    public final void k(long j, int i, float f, float f2, int i2, boolean z2, boolean z3, int i3, int i4) {
        mp5 mp5Var;
        w wVar = (w) this.g.get(Long.valueOf(j));
        if (wVar == null) {
            mp5Var = null;
        } else {
            mp5Var = wVar.a.d;
        }
        mp5 mp5Var2 = mp5Var;
        if (mp5Var2 != null) {
            try {
                mp5Var2.x(wVar.c, i, f, f2, i2, z2, z3, i3, i4);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override
    public final void l(long j, boolean z2) {
        mp5 mp5Var;
        w wVar = (w) this.g.get(Long.valueOf(j));
        if (wVar == null) {
            mp5Var = null;
        } else {
            mp5Var = wVar.a.d;
        }
        if (mp5Var != null) {
            try {
                mp5Var.A(wVar.c, z2);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override
    public final void m(long j, float f) {
        mp5 mp5Var;
        w wVar = (w) this.g.get(Long.valueOf(j));
        if (wVar == null) {
            mp5Var = null;
        } else {
            mp5Var = wVar.a.d;
        }
        if (mp5Var != null) {
            try {
                mp5Var.D(wVar.c, f);
            } catch (RemoteException unused) {
            }
        }
    }

    public final defpackage.w8d n(java.util.ArrayList r22, long r23) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.utils.twidget.x.n(java.util.ArrayList, long):w8d");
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
                ef4.g(e, true);
            }
        }
    }

    public final void p(w8d w8dVar) {
        if (w8dVar.n) {
            return;
        }
        w8dVar.n = true;
        if (w8dVar.d != null && w8dVar.d.asBinder().isBinderAlive()) {
            this.p = SystemClock.elapsedRealtime() + 1000;
        }
        w8dVar.d = null;
        this.c.remove(w8dVar);
        this.d.remove(w8dVar);
        this.b.removeCallbacks(w8dVar.y);
        try {
            this.j.unbindService(w8dVar);
        } catch (RuntimeException unused) {
        }
        this.a.notifyAll();
    }

    public final void q(w8d w8dVar, String str) {
        String str2 = "";
        try {
            List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) this.j.getSystemService("activity")).getHistoricalProcessExitReasons(this.j.getPackageName(), w8dVar.w, 1);
            if (!historicalProcessExitReasons.isEmpty()) {
                ApplicationExitInfo b = zv9.b(historicalProcessExitReasons.get(0));
                str2 = ": exit reason " + b.getReason() + ", status " + b.getStatus() + ", " + b.getDescription() + ", rss " + (b.getRss() >> 10) + " MB";
            }
        } catch (Exception unused) {
        }
        Log.w("WidgetEngine", "process " + w8dVar.a + str2);
        ef4.b(str.concat(str2));
    }

    public final void r(w8d w8dVar, String str) {
        ArrayList arrayList = new ArrayList();
        synchronized (this.a) {
            if (w8dVar.n) {
                return;
            }
            Iterator it = this.g.entrySet().iterator();
            while (it.hasNext()) {
                w wVar = (w) ((Map.Entry) it.next()).getValue();
                if (wVar.a == w8dVar) {
                    arrayList.add(wVar);
                    it.remove();
                }
            }
            if (str != null) {
                if (w8dVar.d == null && w8dVar.b) {
                    this.q = false;
                }
                if (!w8dVar.h) {
                    int i = this.n + 1;
                    this.n = i;
                    if (i >= 3) {
                        this.o = SystemClock.elapsedRealtime() + 60000;
                    }
                }
            }
            p(w8dVar);
            w();
            if (str != null) {
                String str2 = "widget engine process " + w8dVar.a + " " + str + " with " + arrayList.size() + " sessions";
                Log.w("WidgetEngine", str2);
                if (Build.VERSION.SDK_INT >= 30 && w8dVar.w != 0 && this.j != null) {
                    Utilities.e.c(new tyc(this, w8dVar, str2, (byte) 11), 700L);
                } else {
                    ef4.b(str2);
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
                    i = kh7.s1(nic.t0).n4.E0.f();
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
                ef4.g(new IllegalStateException("widgets are off: ".concat(str2)), true);
            } else {
                ef4.d("widgets are off: ".concat(str2));
            }
            ArrayList arrayList = new ArrayList(this.c);
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                w8d w8dVar = (w8d) obj;
                if (w8dVar.e == 0) {
                    p(w8dVar);
                }
            }
        }
    }

    public final void u(w8d w8dVar) {
        boolean z2 = w8dVar.n;
        i5d i5dVar = w8dVar.y;
        if (!z2) {
            int i = w8dVar.e - 1;
            w8dVar.e = i;
            if (i <= 0) {
                this.a.notifyAll();
                Handler handler = this.b;
                handler.removeCallbacks(i5dVar);
                if (s() <= 1) {
                    if (!this.k || !this.l) {
                        handler.postDelayed(i5dVar, 30000L);
                    }
                } else if (w8dVar.s != 0) {
                    handler.postDelayed(i5dVar, 5000L);
                } else {
                    p(w8dVar);
                    w();
                }
            }
        }
    }

    public final w8d v(boolean z2) {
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
            w8d w8dVar = new w8d(this, i, z3, z4);
            w8dVar.r = z2;
            Context context = this.j;
            if (z3) {
                cls = WidgetEngineService.Forked.class;
            } else {
                cls = WidgetEngineService.class;
            }
            Intent intent = new Intent(context, cls);
            intent.putExtra("shared", z4);
            boolean z6 = e21.a;
            try {
                int i2 = Build.VERSION.SDK_INT;
                Context context2 = this.j;
                if (i2 >= 29) {
                    z5 = context2.bindIsolatedService(intent, 65, "w" + w8dVar.a, x, w8dVar);
                } else {
                    z5 = context2.bindService(intent, w8dVar, 65);
                }
            } catch (RuntimeException e) {
                ef4.g(e, true);
                z5 = false;
            }
            if (!z5) {
                try {
                    this.j.unbindService(w8dVar);
                } catch (RuntimeException unused) {
                }
                if (z3) {
                    this.q = false;
                    return v(z2);
                }
                xob.c("Widget engine service is unavailable");
                return null;
            }
            this.c.add(w8dVar);
            return w8dVar;
        }
        xob.c(this.s);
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
                    ef4.g(e, true);
                }
            }
        }
    }
}
