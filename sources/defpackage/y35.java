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
public final class y35 implements Handler.Callback {
    public static final Status F = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);
    public static final Status G = new Status(4, "The user must be signed in to make this API call.", null, null);
    public static final Object H = new Object();
    public static y35 I;
    public volatile boolean E;
    public int a;
    public boolean b;
    public gqb c;
    public jd4 d;
    public final Context e;
    public final t35 f;
    public final qib h;
    public final AtomicInteger n;
    public final AtomicInteger r;
    public final ConcurrentHashMap s;
    public final et w;
    public final et x;
    public final le9 y;

    public y35(Context context, Looper looper) {
        t35 t35Var = t35.e;
        this.a = 10000;
        this.b = false;
        boolean z = true;
        this.n = new AtomicInteger(1);
        this.r = new AtomicInteger(0);
        this.s = new ConcurrentHashMap(5, 0.75f, 1);
        this.w = new et(0);
        this.x = new et(0);
        this.E = true;
        this.e = context;
        le9 le9Var = new le9(looper, this);
        this.y = le9Var;
        this.f = t35Var;
        this.h = new qib(t35Var);
        PackageManager packageManager = context.getPackageManager();
        Boolean bool = zoe.d;
        if (bool == null) {
            bool = Boolean.valueOf((n2f.a() && packageManager.hasSystemFeature("android.hardware.type.automotive")) ? z : false);
            zoe.d = bool;
        }
        if (bool.booleanValue()) {
            this.E = false;
        }
        le9Var.sendMessage(le9Var.obtainMessage(6));
    }

    public static void a() {
        synchronized (H) {
            y35 y35Var = I;
            if (y35Var != null) {
                y35Var.r.incrementAndGet();
                le9 le9Var = y35Var.y;
                le9Var.sendMessageAtFrontOfQueue(le9Var.obtainMessage(10));
            }
        }
    }

    public static Status d(uo uoVar, su2 su2Var) {
        String str = uoVar.b.c;
        String valueOf = String.valueOf(su2Var);
        StringBuilder sb = new StringBuilder(str.length() + 63 + valueOf.length());
        sb.append("API: ");
        sb.append(str);
        sb.append(" is not available on this device. Connection failed with: ");
        sb.append(valueOf);
        return new Status(17, sb.toString(), su2Var.c, su2Var);
    }

    public static y35 e(Context context) {
        y35 y35Var;
        synchronized (H) {
            y35Var = I;
            if (y35Var == null) {
                Looper looper = rkf.a().getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = t35.d;
                y35 y35Var2 = new y35(applicationContext, looper);
                I = y35Var2;
                y35Var = y35Var2;
            }
        }
        return y35Var;
    }

    public final cdd b(s35 s35Var) {
        uo uoVar = s35Var.f;
        ConcurrentHashMap concurrentHashMap = this.s;
        cdd cddVar = (cdd) concurrentHashMap.get(uoVar);
        if (cddVar == null) {
            cddVar = new cdd(this, s35Var);
            concurrentHashMap.put(uoVar, cddVar);
        }
        if (cddVar.b.w()) {
            this.x.add(uoVar);
        }
        cddVar.o();
        return cddVar;
    }

    public final void c(com.google.android.gms.tasks.TaskCompletionSource r9, int r10, defpackage.s35 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y35.c(com.google.android.gms.tasks.TaskCompletionSource, int, s35):void");
    }

    public final boolean f() {
        if (!this.b) {
            ms9 ms9Var = (ms9) ls9.D().b;
            if (ms9Var == null || ms9Var.b) {
                int w = this.h.w(203400000);
                if (w != -1 && w != 0) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean g(su2 su2Var, int i) {
        PendingIntent pendingIntent;
        int intValue;
        t35 t35Var = this.f;
        t35Var.getClass();
        Context context = this.e;
        if (!lu5.f(context)) {
            boolean b = su2Var.b();
            int i2 = su2Var.b;
            if (b) {
                pendingIntent = su2Var.c;
            } else {
                pendingIntent = null;
                Intent a = t35Var.a(i2, context, null);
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
                t35Var.g(context, i2, PendingIntent.getActivity(context, 0, intent, jed.a | 134217728));
                Integer num = su2Var.e;
                if (num == null) {
                    intValue = -1;
                } else {
                    intValue = num.intValue();
                }
                int i4 = intValue;
                vcd vcdVar = new vcd(i4, su2Var.b, System.currentTimeMillis(), context.getPackageName(), false);
                jd4 jd4Var = t35Var.c;
                jd4 jd4Var2 = jd4Var;
                if (jd4Var == null) {
                    ?? s35Var = new s35(context, jd4.n, ko.g, r35.c);
                    t35Var.c = s35Var;
                    jd4Var2 = s35Var;
                }
                tpb b2 = upb.b();
                b2.c = new bb4[]{kpd.b};
                b2.b = false;
                b2.a = new yc9(vcdVar, (byte) 21);
                jd4Var2.e(2, b2.a());
                return true;
            }
        }
        return false;
    }

    public final void h(su2 su2Var, int i) {
        if (!g(su2Var, i)) {
            le9 le9Var = this.y;
            le9Var.sendMessage(le9Var.obtainMessage(5, i, 0, su2Var));
        }
    }

    @Override
    public final boolean handleMessage(android.os.Message r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y35.handleMessage(android.os.Message):boolean");
    }
}
