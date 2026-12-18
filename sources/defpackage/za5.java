package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.Status;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
public final class za5 implements Handler.Callback {
    public static final Status I = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);
    public static final Status J = new Status(4, "The user must be signed in to make this API call.", null, null);
    public static final Object K = new Object();
    public static za5 L;
    public volatile boolean H;
    public int a;
    public boolean b;
    public p2c c;
    public di4 d;
    public final Context e;
    public final ua5 f;
    public final iga h;
    public final AtomicInteger n;
    public final AtomicInteger r;
    public final ConcurrentHashMap s;
    public final tt w;
    public final tt x;
    public final yo9 y;

    public za5(Context context, Looper looper) {
        ua5 ua5Var = ua5.e;
        this.a = 10000;
        this.b = false;
        boolean z = true;
        this.n = new AtomicInteger(1);
        this.r = new AtomicInteger(0);
        this.s = new ConcurrentHashMap(5, 0.75f, 1);
        this.w = new tt(0);
        this.x = new tt(0);
        this.H = true;
        this.e = context;
        yo9 yo9Var = new yo9(looper, this);
        this.y = yo9Var;
        this.f = ua5Var;
        this.h = new iga(ua5Var);
        PackageManager packageManager = context.getPackageManager();
        Boolean bool = l4f.d;
        if (bool == null) {
            bool = Boolean.valueOf((iif.a() && packageManager.hasSystemFeature("android.hardware.type.automotive")) ? z : false);
            l4f.d = bool;
        }
        if (bool.booleanValue()) {
            this.H = false;
        }
        yo9Var.sendMessage(yo9Var.obtainMessage(6));
    }

    public static void a() {
        synchronized (K) {
            za5 za5Var = L;
            if (za5Var != null) {
                za5Var.r.incrementAndGet();
                yo9 yo9Var = za5Var.y;
                yo9Var.sendMessageAtFrontOfQueue(yo9Var.obtainMessage(10));
            }
        }
    }

    public static Status d(ip ipVar, sw2 sw2Var) {
        String str = ipVar.b.c;
        String valueOf = String.valueOf(sw2Var);
        StringBuilder sb = new StringBuilder(str.length() + 63 + valueOf.length());
        sb.append("API: ");
        sb.append(str);
        sb.append(" is not available on this device. Connection failed with: ");
        sb.append(valueOf);
        return new Status(17, sb.toString(), sw2Var.c, sw2Var);
    }

    public static za5 e(Context context) {
        za5 za5Var;
        synchronized (K) {
            za5Var = L;
            if (za5Var == null) {
                Looper looper = kzf.a().getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = ua5.d;
                za5 za5Var2 = new za5(applicationContext, looper);
                L = za5Var2;
                za5Var = za5Var2;
            }
        }
        return za5Var;
    }

    public final bsd b(ta5 ta5Var) {
        ip ipVar = ta5Var.f;
        ConcurrentHashMap concurrentHashMap = this.s;
        bsd bsdVar = (bsd) concurrentHashMap.get(ipVar);
        if (bsdVar == null) {
            bsdVar = new bsd(this, ta5Var);
            concurrentHashMap.put(ipVar, bsdVar);
        }
        if (bsdVar.b.w()) {
            this.x.add(ipVar);
        }
        bsdVar.o();
        return bsdVar;
    }

    public final void c(com.google.android.gms.tasks.TaskCompletionSource r9, int r10, defpackage.ta5 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.za5.c(com.google.android.gms.tasks.TaskCompletionSource, int, ta5):void");
    }

    public final boolean f() {
        if (!this.b) {
            z2a z2aVar = (z2a) y2a.V().b;
            if (z2aVar == null || z2aVar.b) {
                int O = this.h.O(203400000);
                if (O != -1 && O != 0) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean g(sw2 sw2Var, int i) {
        PendingIntent pendingIntent;
        int intValue;
        ua5 ua5Var = this.f;
        ua5Var.getClass();
        Context context = this.e;
        if (!y16.f(context)) {
            boolean b = sw2Var.b();
            int i2 = sw2Var.b;
            if (b) {
                pendingIntent = sw2Var.c;
            } else {
                pendingIntent = null;
                Intent a = ua5Var.a(i2, context, null);
                if (a != null) {
                    pendingIntent = PendingIntent.getActivity(context, 0, a, 201326592);
                }
            }
            if (pendingIntent != null) {
                int i3 = GoogleApiActivity.b;
                Intent intent = new Intent(context, GoogleApiActivity.class);
                intent.putExtra("pending_intent", pendingIntent);
                intent.putExtra("failing_client_id", i);
                intent.putExtra("notify_manager", true);
                ua5Var.g(context, i2, PendingIntent.getActivity(context, 0, intent, itd.a | 134217728));
                Integer num = sw2Var.e;
                if (num == null) {
                    intValue = -1;
                } else {
                    intValue = num.intValue();
                }
                int i4 = intValue;
                urd urdVar = new urd(i4, sw2Var.b, System.currentTimeMillis(), context.getPackageName(), false);
                di4 di4Var = ua5Var.c;
                di4 di4Var2 = di4Var;
                if (di4Var == null) {
                    ?? ta5Var = new ta5(context, di4.n, yo.g, sa5.c);
                    ua5Var.c = ta5Var;
                    di4Var2 = ta5Var;
                }
                e2c b2 = f2c.b();
                b2.c = new lf4[]{d4e.b};
                b2.b = false;
                b2.a = new d99(urdVar, (byte) 23);
                di4Var2.e(2, b2.a());
                return true;
            }
        }
        return false;
    }

    public final void h(sw2 sw2Var, int i) {
        if (!g(sw2Var, i)) {
            yo9 yo9Var = this.y;
            yo9Var.sendMessage(yo9Var.obtainMessage(5, i, 0, sw2Var));
        }
    }

    @Override
    public final boolean handleMessage(android.os.Message r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.za5.handleMessage(android.os.Message):boolean");
    }
}
