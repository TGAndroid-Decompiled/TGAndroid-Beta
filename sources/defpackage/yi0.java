package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
public class yi0 extends j1e {
    public final Long A;
    public final snd B;
    public final String c;
    public final String d;
    public volatile jj0 f;
    public final Context g;
    public final bec h;
    public volatile jld i;
    public volatile aqd j;
    public boolean k;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public final fje x;
    public final boolean y;
    public ExecutorService z;
    public final Object a = new Object();
    public volatile byte b = 0;
    public final Handler e = new Handler(Looper.getMainLooper());
    public int l = 0;

    public yi0(fje fjeVar, Context context, gj0 gj0Var, hk hkVar) {
        long nextLong = new Random().nextLong();
        this.A = Long.valueOf(nextLong);
        this.B = god.a;
        this.c = "8.0.0";
        String w = w();
        this.d = w;
        this.g = context.getApplicationContext();
        cye x = nye.x();
        x.b();
        nye.v((nye) x.b);
        if (w != null) {
            x.b();
            nye.w((nye) x.b, w);
        }
        String packageName = this.g.getPackageName();
        x.b();
        nye.t((nye) x.b, packageName);
        x.b();
        nye.q((nye) x.b, nextLong);
        x.b();
        nye.u((nye) x.b);
        int i = Build.VERSION.SDK_INT;
        x.b();
        nye.n((nye) x.b, i);
        x.c();
        try {
            int i2 = this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode;
            x.b();
            nye.o((nye) x.b, i2);
        } catch (Throwable th) {
            bud.i("BillingClient", "Error getting app version code.", th);
        }
        this.h = new bec(this.g, (nye) x.a());
        if (gj0Var == null) {
            bud.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        }
        this.f = new jj0(this.g, gj0Var, this.h);
        this.x = fjeVar;
        this.y = false;
        this.g.getPackageName();
    }

    public static Future f(Callable callable, long j, Runnable runnable, Handler handler, ExecutorService executorService) {
        try {
            Future submit = executorService.submit(callable);
            handler.postDelayed(new xyd(submit, runnable, (byte) 14), (long) (j * 0.95d));
            return submit;
        } catch (Exception e) {
            bud.i("BillingClient", "Async task throws exception!", e);
            return null;
        }
    }

    public static void p(yi0 yi0Var, int i) {
        jj0 jj0Var;
        if (i == 0) {
            synchronized (yi0Var.a) {
                if (yi0Var.b == 3) {
                    return;
                }
                yi0Var.k(2);
                if (yi0Var.f != null) {
                    jj0Var = yi0Var.f;
                } else {
                    jj0Var = null;
                }
                if (jj0Var != null) {
                    boolean z = yi0Var.u;
                    IntentFilter intentFilter = new IntentFilter("com.android.vending.billing.PURCHASES_UPDATED");
                    IntentFilter intentFilter2 = new IntentFilter("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
                    intentFilter2.addAction("com.android.vending.billing.ALTERNATIVE_BILLING");
                    jj0Var.b = z;
                    Context context = (Context) jj0Var.a;
                    ((jof) jj0Var.f).a(context, intentFilter2);
                    boolean z2 = jj0Var.b;
                    jof jofVar = (jof) jj0Var.e;
                    if (z2) {
                        jofVar.b(context, intentFilter);
                        return;
                    } else {
                        jofVar.a(context, intentFilter);
                        return;
                    }
                }
                return;
            }
        }
        yi0Var.k(0);
    }

    public static boolean q(yi0 yi0Var) {
        boolean z;
        synchronized (yi0Var.a) {
            z = true;
            if (yi0Var.b != 1) {
                z = false;
            }
        }
        return z;
    }

    public static String w() {
        try {
            return (String) Class.forName("com.android.billingclient.ktx.BuildConfig").getField("VERSION_NAME").get(null);
        } catch (Exception unused) {
            return null;
        }
    }

    public final void A(int i, int i2, kj0 kj0Var, String str) {
        try {
            int i3 = cwd.a;
            h(cwd.b(i, i2, kj0Var, str, fxe.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable th) {
            bud.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void B(int i, kj0 kj0Var, long j, boolean z) {
        try {
            int i2 = cwd.a;
            this.h.C(cwd.b(i, 2, kj0Var, null, fxe.BROADCAST_ACTION_UNSPECIFIED), this.l, j, z);
        } catch (Throwable th) {
            bud.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void C(int i, kj0 kj0Var, String str, long j, boolean z) {
        try {
            int i2 = cwd.a;
            this.h.C(cwd.b(i, 2, kj0Var, str, fxe.BROADCAST_ACTION_UNSPECIFIED), this.l, j, z);
        } catch (Throwable th) {
            bud.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void D(kj0 kj0Var) {
        if (Thread.interrupted()) {
            return;
        }
        this.e.post(new dw4(this, kj0Var, (byte) 16));
    }

    public void a(mv2 mv2Var, nv2 nv2Var) {
        if (f(new thd(this, nv2Var, mv2Var, (byte) 1), 30000L, new dw4(this, nv2Var, mv2Var), r(), e()) == null) {
            kj0 u = u();
            y(25, 4, u);
            nv2Var.e(u);
        }
    }

    public defpackage.kj0 b(android.app.Activity r31, final defpackage.jj0 r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yi0.b(android.app.Activity, jj0):kj0");
    }

    public void c(xu4 xu4Var, wh0 wh0Var) {
        if (f(new thd(this, wh0Var, xu4Var, (byte) 2), 30000L, new xyd(this, wh0Var, (byte) 15), r(), e()) == null) {
            kj0 u = u();
            y(25, 7, u);
            xrd xrdVar = jsd.b;
            ((fj0) wh0Var.b).g(u, rud.e);
        }
    }

    public void d(gj0 gj0Var) {
        l(gj0Var, 0);
    }

    public final synchronized ExecutorService e() {
        ExecutorService executorService;
        executorService = this.z;
        if (executorService == null) {
            executorService = Executors.newFixedThreadPool(bud.a, new zw7(this));
            this.z = executorService;
        }
        return executorService;
    }

    public final void g(nv2 nv2Var, String str, kj0 kj0Var, int i, String str2, Exception exc) {
        bud.i("BillingClient", str2, exc);
        A(i, 4, kj0Var, cwd.a(exc));
        nv2Var.e(kj0Var);
    }

    public final void h(hue hueVar) {
        try {
            bec becVar = this.h;
            int i = this.l;
            becVar.getClass();
            cye cyeVar = (cye) ((nye) becVar.b).g();
            cyeVar.b();
            nye.p((nye) cyeVar.b, i);
            becVar.b = (nye) cyeVar.a();
            becVar.z(hueVar);
        } catch (Throwable th) {
            bud.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void i(hve hveVar) {
        try {
            bec becVar = this.h;
            int i = this.l;
            becVar.getClass();
            cye cyeVar = (cye) ((nye) becVar.b).g();
            cyeVar.b();
            nye.p((nye) cyeVar.b, i);
            nye nyeVar = (nye) cyeVar.a();
            becVar.b = nyeVar;
            becVar.H(hveVar, nyeVar);
        } catch (Throwable th) {
            bud.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void j(int i, int i2, kj0 kj0Var) {
        boolean z;
        try {
            int i3 = cwd.a;
            vte vteVar = (vte) cwd.b(i, 6, kj0Var, null, fxe.BROADCAST_ACTION_UNSPECIFIED).g();
            x3f r = f4f.r();
            if (i2 > 0) {
                z = true;
            } else {
                z = false;
            }
            r.c(z);
            r.d(i2);
            vteVar.d(r);
            h((hue) vteVar.a());
        } catch (Throwable th) {
            bud.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void k(int i) {
        String str;
        String str2;
        synchronized (this.a) {
            if (this.b == 3) {
                return;
            }
            byte b = this.b;
            if (b != 0) {
                if (b != 1) {
                    if (b != 2) {
                        str = "CLOSED";
                    } else {
                        str = "CONNECTED";
                    }
                } else {
                    str = "CONNECTING";
                }
            } else {
                str = "DISCONNECTED";
            }
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        str2 = "CLOSED";
                    } else {
                        str2 = "CONNECTED";
                    }
                } else {
                    str2 = "CONNECTING";
                }
            } else {
                str2 = "DISCONNECTED";
            }
            bud.g("BillingClient", "Setting clientState from " + str + " to " + str2);
            this.b = i;
        }
    }

    public final void l(zi0 zi0Var, int i) {
        int i2;
        kj0 kj0Var;
        boolean bindService;
        kj0 kj0Var2;
        synchronized (this.a) {
            if (o()) {
                kj0Var = t(i);
            } else {
                if (this.b == 1) {
                    bud.h("BillingClient", "Client is already in the process of connecting to billing service.");
                    kj0Var2 = uwd.c;
                    j(37, i, kj0Var2);
                } else if (this.b == 3) {
                    bud.h("BillingClient", "Client was already closed and can't be reused. Please create another instance.");
                    kj0Var2 = uwd.h;
                    j(38, i, kj0Var2);
                } else {
                    k(1);
                    if (i == 0) {
                        i = 0;
                    }
                    m();
                    bud.g("BillingClient", "Starting in-app billing setup.");
                    this.j = new aqd(this, zi0Var, i);
                    mqd mqdVar = this.j.b;
                    mqdVar.c = 0L;
                    mqdVar.b = false;
                    mqdVar.a();
                    Intent intent = new Intent("com.android.vending.billing.InAppBillingService.BIND");
                    intent.setPackage("com.android.vending");
                    List<ResolveInfo> queryIntentServices = this.g.getPackageManager().queryIntentServices(intent, 0);
                    if (queryIntentServices != null && !queryIntentServices.isEmpty()) {
                        ServiceInfo serviceInfo = queryIntentServices.get(0).serviceInfo;
                        i2 = 40;
                        if (serviceInfo != null) {
                            String str = serviceInfo.packageName;
                            String str2 = serviceInfo.name;
                            if (Objects.equals(str, "com.android.vending") && str2 != null) {
                                ComponentName componentName = new ComponentName(str, str2);
                                Intent intent2 = new Intent(intent);
                                intent2.setComponent(componentName);
                                intent2.putExtra("playBillingLibraryVersion", this.c);
                                synchronized (this.a) {
                                    if (this.b == 2) {
                                        kj0Var = t(i);
                                    } else if (this.b != 1) {
                                        bud.h("BillingClient", "Client state no longer CONNECTING, returning service disconnected.");
                                        kj0Var2 = uwd.h;
                                        j(105, i, kj0Var2);
                                    } else {
                                        aqd aqdVar = this.j;
                                        if (i > 0 && Build.VERSION.SDK_INT >= 29) {
                                            bindService = this.g.bindService(intent2, 1, e(), aqdVar);
                                        } else {
                                            bindService = this.g.bindService(intent2, aqdVar, 1);
                                        }
                                        if (bindService) {
                                            bud.g("BillingClient", "Service was bonded successfully.");
                                            kj0Var = null;
                                        } else {
                                            bud.h("BillingClient", "Connection to Billing service is blocked.");
                                            i2 = 39;
                                        }
                                    }
                                }
                            } else {
                                bud.h("BillingClient", "The device doesn't have valid Play Store.");
                            }
                        } else {
                            bud.h("BillingClient", "The device doesn't have valid Play Store.");
                        }
                    } else {
                        i2 = 41;
                    }
                    k(0);
                    bud.g("BillingClient", "Billing service unavailable on device.");
                    kj0 kj0Var3 = uwd.a;
                    j(i2, i, kj0Var3);
                    kj0Var = kj0Var3;
                }
                kj0Var = kj0Var2;
            }
        }
        if (kj0Var != null) {
            zi0Var.a(kj0Var);
        }
    }

    public final void m() {
        synchronized (this.a) {
            if (this.j != null) {
                this.g.unbindService(this.j);
                this.i = null;
                this.j = null;
            }
        }
    }

    public final boolean n() {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        snd sndVar = this.B;
        if (sndVar != null) {
            long a = sndVar.a();
            long j = 30000;
            int i = 1;
            long j2 = 30000;
            while (i <= 3) {
                try {
                } catch (Exception e) {
                    if (e instanceof InterruptedException) {
                        Thread.currentThread().interrupt();
                    }
                    bud.i("BillingClient", "Error during reconnection attempt: ", e);
                }
                if (Math.max(0L, j2) <= 0) {
                    bud.h("BillingClient", "No time remaining for reconnection attempt.");
                    return o();
                }
                timeUnit.getClass();
                int i2 = ((kj0) ((qzd) v(i)).a).a;
                if (i2 == 0) {
                    bud.g("BillingClient", "Reconnection succeeded with result: " + i2);
                    return o();
                }
                bud.h("BillingClient", "Reconnection failed with result: " + i2);
                j2 = j - (((sndVar.a() - a) + 0) / 1000000);
                long j3 = j;
                long pow = ((long) Math.pow(2.0d, i - 1)) * 1000;
                if (j2 < pow) {
                    bud.h("BillingClient", "Reconnection failed due to timeout limit reached.");
                    return o();
                }
                if (i < 3 && pow > 0) {
                    try {
                        Thread.sleep(pow);
                        j2 = j3 - (((sndVar.a() - a) + 0) / 1000000);
                    } catch (InterruptedException e2) {
                        Thread.currentThread().interrupt();
                        bud.i("BillingClient", "Error sleeping during reconnection attempt: ", e2);
                    }
                }
                i++;
                j = j3;
            }
            bud.h("BillingClient", "Max retries reached.");
            return o();
        }
        i8d.i("ticker");
        return false;
    }

    public final boolean o() {
        boolean z;
        synchronized (this.a) {
            z = false;
            if (this.b == 2 && this.i != null && this.j != null) {
                z = true;
            }
        }
        return z;
    }

    public final Handler r() {
        if (Looper.myLooper() == null) {
            return this.e;
        }
        return new Handler(Looper.myLooper());
    }

    public final cq s(kj0 kj0Var, int i, String str, Exception exc) {
        bud.i("BillingClient", str, exc);
        A(i, 7, kj0Var, cwd.a(exc));
        return new cq(kj0Var.a, kj0Var.c, new ArrayList(), new ArrayList());
    }

    public final kj0 t(int i) {
        boolean z;
        bud.g("BillingClient", "Service connection is valid. No need to re-initialize.");
        pue s = hve.s();
        s.b();
        hve.r((hve) s.b, 6);
        x3f r = f4f.r();
        r.b();
        f4f.q((f4f) r.b);
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        r.c(z);
        r.d(i);
        s.b();
        hve.q((hve) s.b, (f4f) r.a());
        i((hve) s.a());
        return uwd.g;
    }

    public final kj0 u() {
        int[] iArr = {0, 3};
        synchronized (this.a) {
            for (int i = 0; i < 2; i++) {
                if (this.b == iArr[i]) {
                    return uwd.h;
                }
            }
            return uwd.f;
        }
    }

    public final b0e v(int i) {
        bud.g("BillingClient", "Already connected or not opted into auto reconnection.");
        return new qzd(uwd.g);
    }

    public final bec x(kj0 kj0Var, int i, String str, Exception exc) {
        A(i, 9, kj0Var, cwd.a(exc));
        bud.i("BillingClient", str, exc);
        return new bec(kj0Var, null, (byte) 16);
    }

    public final void y(int i, int i2, kj0 kj0Var) {
        try {
            int i3 = cwd.a;
            h(cwd.b(i, i2, kj0Var, null, fxe.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable th) {
            bud.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void z(int i, kj0 kj0Var, long j) {
        try {
            int i2 = cwd.a;
            this.h.A(cwd.b(i, 2, kj0Var, null, fxe.BROADCAST_ACTION_UNSPECIFIED), this.l, j);
        } catch (Throwable th) {
            bud.i("BillingClient", "Unable to log.", th);
        }
    }

    public yi0(fje fjeVar, Context context, hk hkVar) {
        long nextLong = new Random().nextLong();
        this.A = Long.valueOf(nextLong);
        this.B = god.a;
        this.c = "8.0.0";
        String w = w();
        this.d = w;
        this.g = context.getApplicationContext();
        cye x = nye.x();
        x.b();
        nye.v((nye) x.b);
        if (w != null) {
            x.b();
            nye.w((nye) x.b, w);
        }
        String packageName = this.g.getPackageName();
        x.b();
        nye.t((nye) x.b, packageName);
        x.b();
        nye.q((nye) x.b, nextLong);
        x.b();
        nye.u((nye) x.b);
        int i = Build.VERSION.SDK_INT;
        x.b();
        nye.n((nye) x.b, i);
        x.c();
        try {
            int i2 = this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode;
            x.b();
            nye.o((nye) x.b, i2);
        } catch (Throwable th) {
            bud.i("BillingClient", "Error getting app version code.", th);
        }
        this.h = new bec(this.g, (nye) x.a());
        bud.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        this.f = new jj0(this.g, null, this.h);
        this.x = fjeVar;
        this.g.getPackageName();
    }
}
