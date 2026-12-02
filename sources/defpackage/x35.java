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
public final class x35 implements Handler.Callback {
    public static final Status F = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);
    public static final Status G = new Status(4, "The user must be signed in to make this API call.", null, null);
    public static final Object H = new Object();
    public static x35 I;
    public volatile boolean E;
    public int a;
    public boolean b;
    public gqb c;
    public jd4 d;
    public final Context e;
    public final s35 f;
    public final qib h;
    public final AtomicInteger n;
    public final AtomicInteger r;
    public final ConcurrentHashMap s;
    public final dt w;
    public final dt x;
    public final le9 y;

    public x35(Context context, Looper looper) {
        s35 s35Var = s35.e;
        this.a = 10000;
        this.b = false;
        boolean z = true;
        this.n = new AtomicInteger(1);
        this.r = new AtomicInteger(0);
        this.s = new ConcurrentHashMap(5, 0.75f, 1);
        this.w = new dt(0);
        this.x = new dt(0);
        this.E = true;
        this.e = context;
        le9 le9Var = new le9(looper, this);
        this.y = le9Var;
        this.f = s35Var;
        this.h = new qib(s35Var);
        PackageManager packageManager = context.getPackageManager();
        Boolean bool = ape.d;
        if (bool == null) {
            bool = Boolean.valueOf((o2f.a() && packageManager.hasSystemFeature("android.hardware.type.automotive")) ? z : false);
            ape.d = bool;
        }
        if (bool.booleanValue()) {
            this.E = false;
        }
        le9Var.sendMessage(le9Var.obtainMessage(6));
    }

    public static void a() {
        synchronized (H) {
            x35 x35Var = I;
            if (x35Var != null) {
                x35Var.r.incrementAndGet();
                le9 le9Var = x35Var.y;
                le9Var.sendMessageAtFrontOfQueue(le9Var.obtainMessage(10));
            }
        }
    }

    public static Status d(to toVar, ru2 ru2Var) {
        String str = toVar.b.c;
        String valueOf = String.valueOf(ru2Var);
        StringBuilder sb = new StringBuilder(str.length() + 63 + valueOf.length());
        sb.append("API: ");
        sb.append(str);
        sb.append(" is not available on this device. Connection failed with: ");
        sb.append(valueOf);
        return new Status(17, sb.toString(), ru2Var.c, ru2Var);
    }

    public static x35 e(Context context) {
        x35 x35Var;
        synchronized (H) {
            x35Var = I;
            if (x35Var == null) {
                Looper looper = skf.a().getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = s35.d;
                x35 x35Var2 = new x35(applicationContext, looper);
                I = x35Var2;
                x35Var = x35Var2;
            }
        }
        return x35Var;
    }

    public final ddd b(r35 r35Var) {
        to toVar = r35Var.f;
        ConcurrentHashMap concurrentHashMap = this.s;
        ddd dddVar = (ddd) concurrentHashMap.get(toVar);
        if (dddVar == null) {
            dddVar = new ddd(this, r35Var);
            concurrentHashMap.put(toVar, dddVar);
        }
        if (dddVar.b.w()) {
            this.x.add(toVar);
        }
        dddVar.o();
        return dddVar;
    }

    public final void c(com.google.android.gms.tasks.TaskCompletionSource r9, int r10, defpackage.r35 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x35.c(com.google.android.gms.tasks.TaskCompletionSource, int, r35):void");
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

    public final boolean g(ru2 ru2Var, int i) {
        PendingIntent pendingIntent;
        int intValue;
        s35 s35Var = this.f;
        s35Var.getClass();
        Context context = this.e;
        if (!ku5.f(context)) {
            boolean b = ru2Var.b();
            int i2 = ru2Var.b;
            if (b) {
                pendingIntent = ru2Var.c;
            } else {
                pendingIntent = null;
                Intent a = s35Var.a(i2, context, null);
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
                s35Var.g(context, i2, PendingIntent.getActivity(context, 0, intent, ked.a | 134217728));
                Integer num = ru2Var.e;
                if (num == null) {
                    intValue = -1;
                } else {
                    intValue = num.intValue();
                }
                int i4 = intValue;
                wcd wcdVar = new wcd(i4, ru2Var.b, System.currentTimeMillis(), context.getPackageName(), false);
                jd4 jd4Var = s35Var.c;
                jd4 jd4Var2 = jd4Var;
                if (jd4Var == null) {
                    ?? r35Var = new r35(context, jd4.n, jo.g, q35.c);
                    s35Var.c = r35Var;
                    jd4Var2 = r35Var;
                }
                tpb b2 = upb.b();
                b2.c = new bb4[]{lpd.b};
                b2.b = false;
                b2.a = new yc9(wcdVar, (byte) 21);
                jd4Var2.e(2, b2.a());
                return true;
            }
        }
        return false;
    }

    public final void h(ru2 ru2Var, int i) {
        if (!g(ru2Var, i)) {
            le9 le9Var = this.y;
            le9Var.sendMessage(le9Var.obtainMessage(5, i, 0, ru2Var));
        }
    }

    @Override
    public final boolean handleMessage(android.os.Message r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x35.handleMessage(android.os.Message):boolean");
    }
}
