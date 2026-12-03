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
public final class w35 implements Handler.Callback {
    public static final Status F = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);
    public static final Status G = new Status(4, "The user must be signed in to make this API call.", null, null);
    public static final Object H = new Object();
    public static w35 I;
    public volatile boolean E;
    public int a;
    public boolean b;
    public fqb c;
    public id4 d;
    public final Context e;
    public final r35 f;
    public final pib h;
    public final AtomicInteger n;
    public final AtomicInteger r;
    public final ConcurrentHashMap s;
    public final dt w;
    public final dt x;
    public final ke9 y;

    public w35(Context context, Looper looper) {
        r35 r35Var = r35.e;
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
        ke9 ke9Var = new ke9(looper, this);
        this.y = ke9Var;
        this.f = r35Var;
        this.h = new pib(r35Var);
        PackageManager packageManager = context.getPackageManager();
        Boolean bool = zoe.d;
        if (bool == null) {
            bool = Boolean.valueOf((n2f.a() && packageManager.hasSystemFeature("android.hardware.type.automotive")) ? z : false);
            zoe.d = bool;
        }
        if (bool.booleanValue()) {
            this.E = false;
        }
        ke9Var.sendMessage(ke9Var.obtainMessage(6));
    }

    public static void a() {
        synchronized (H) {
            w35 w35Var = I;
            if (w35Var != null) {
                w35Var.r.incrementAndGet();
                ke9 ke9Var = w35Var.y;
                ke9Var.sendMessageAtFrontOfQueue(ke9Var.obtainMessage(10));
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

    public static w35 e(Context context) {
        w35 w35Var;
        synchronized (H) {
            w35Var = I;
            if (w35Var == null) {
                Looper looper = rkf.a().getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = r35.d;
                w35 w35Var2 = new w35(applicationContext, looper);
                I = w35Var2;
                w35Var = w35Var2;
            }
        }
        return w35Var;
    }

    public final cdd b(q35 q35Var) {
        to toVar = q35Var.f;
        ConcurrentHashMap concurrentHashMap = this.s;
        cdd cddVar = (cdd) concurrentHashMap.get(toVar);
        if (cddVar == null) {
            cddVar = new cdd(this, q35Var);
            concurrentHashMap.put(toVar, cddVar);
        }
        if (cddVar.b.w()) {
            this.x.add(toVar);
        }
        cddVar.o();
        return cddVar;
    }

    public final void c(com.google.android.gms.tasks.TaskCompletionSource r9, int r10, defpackage.q35 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w35.c(com.google.android.gms.tasks.TaskCompletionSource, int, q35):void");
    }

    public final boolean f() {
        if (!this.b) {
            ls9 ls9Var = (ls9) ks9.D().b;
            if (ls9Var == null || ls9Var.b) {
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
        r35 r35Var = this.f;
        r35Var.getClass();
        Context context = this.e;
        if (!ju5.f(context)) {
            boolean b = ru2Var.b();
            int i2 = ru2Var.b;
            if (b) {
                pendingIntent = ru2Var.c;
            } else {
                pendingIntent = null;
                Intent a = r35Var.a(i2, context, null);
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
                r35Var.g(context, i2, PendingIntent.getActivity(context, 0, intent, jed.a | 134217728));
                Integer num = ru2Var.e;
                if (num == null) {
                    intValue = -1;
                } else {
                    intValue = num.intValue();
                }
                int i4 = intValue;
                vcd vcdVar = new vcd(i4, ru2Var.b, System.currentTimeMillis(), context.getPackageName(), false);
                id4 id4Var = r35Var.c;
                id4 id4Var2 = id4Var;
                if (id4Var == null) {
                    ?? q35Var = new q35(context, id4.n, jo.g, p35.c);
                    r35Var.c = q35Var;
                    id4Var2 = q35Var;
                }
                spb b2 = tpb.b();
                b2.c = new ab4[]{kpd.b};
                b2.b = false;
                b2.a = new xc9(vcdVar, (byte) 21);
                id4Var2.e(2, b2.a());
                return true;
            }
        }
        return false;
    }

    public final void h(ru2 ru2Var, int i) {
        if (!g(ru2Var, i)) {
            ke9 ke9Var = this.y;
            ke9Var.sendMessage(ke9Var.obtainMessage(5, i, 0, ru2Var));
        }
    }

    @Override
    public final boolean handleMessage(android.os.Message r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w35.handleMessage(android.os.Message):boolean");
    }
}
