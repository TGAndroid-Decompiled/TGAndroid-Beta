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
public final class z75 implements Handler.Callback {
    public static final Status I = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);
    public static final Status J = new Status(4, "The user must be signed in to make this API call.", null, null);
    public static final Object K = new Object();
    public static z75 L;
    public volatile boolean H;
    public int a;
    public boolean b;
    public hfe c;
    public hf4 d;
    public final Context e;
    public final u75 f;
    public final cj9 h;
    public final AtomicInteger n;
    public final AtomicInteger r;
    public final ConcurrentHashMap s;
    public final du w;
    public final du x;
    public final gh9 y;

    public z75(Context context, Looper looper) {
        u75 u75Var = u75.e;
        this.a = 10000;
        this.b = false;
        boolean z = true;
        this.n = new AtomicInteger(1);
        this.r = new AtomicInteger(0);
        this.s = new ConcurrentHashMap(5, 0.75f, 1);
        this.w = new du(0);
        this.x = new du(0);
        this.H = true;
        this.e = context;
        gh9 gh9Var = new gh9(looper, this);
        this.y = gh9Var;
        this.f = u75Var;
        this.h = new cj9(u75Var);
        PackageManager packageManager = context.getPackageManager();
        Boolean bool = bhh.d;
        if (bool == null) {
            bool = Boolean.valueOf((suh.a() && packageManager.hasSystemFeature("android.hardware.type.automotive")) ? z : false);
            bhh.d = bool;
        }
        if (bool.booleanValue()) {
            this.H = false;
        }
        gh9Var.sendMessage(gh9Var.obtainMessage(6));
    }

    public static void a() {
        synchronized (K) {
            z75 z75Var = L;
            if (z75Var != null) {
                z75Var.r.incrementAndGet();
                gh9 gh9Var = z75Var.y;
                gh9Var.sendMessageAtFrontOfQueue(gh9Var.obtainMessage(10));
            }
        }
    }

    public static Status d(tp tpVar, vu2 vu2Var) {
        String str = tpVar.b.c;
        String valueOf = String.valueOf(vu2Var);
        StringBuilder sb = new StringBuilder(str.length() + 63 + valueOf.length());
        sb.append("API: ");
        sb.append(str);
        sb.append(" is not available on this device. Connection failed with: ");
        sb.append(valueOf);
        return new Status(17, sb.toString(), vu2Var.c, vu2Var);
    }

    public static z75 e(Context context) {
        z75 z75Var;
        synchronized (K) {
            z75Var = L;
            if (z75Var == null) {
                Looper looper = kbi.a().getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = u75.d;
                z75 z75Var2 = new z75(applicationContext, looper);
                L = z75Var2;
                z75Var = z75Var2;
            }
        }
        return z75Var;
    }

    public final e4g b(t75 t75Var) {
        tp tpVar = t75Var.f;
        ConcurrentHashMap concurrentHashMap = this.s;
        e4g e4gVar = (e4g) concurrentHashMap.get(tpVar);
        if (e4gVar == null) {
            e4gVar = new e4g(this, t75Var);
            concurrentHashMap.put(tpVar, e4gVar);
        }
        if (e4gVar.b.w()) {
            this.x.add(tpVar);
        }
        e4gVar.o();
        return e4gVar;
    }

    public final void c(com.google.android.gms.tasks.TaskCompletionSource r9, int r10, defpackage.t75 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z75.c(com.google.android.gms.tasks.TaskCompletionSource, int, t75):void");
    }

    public final boolean f() {
        if (!this.b) {
            zu9 zu9Var = (zu9) yu9.I0().b;
            if (zu9Var == null || zu9Var.b) {
                int Q0 = this.h.Q0(203400000);
                if (Q0 != -1 && Q0 != 0) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean g(vu2 vu2Var, int i) {
        PendingIntent pendingIntent;
        int intValue;
        u75 u75Var = this.f;
        u75Var.getClass();
        Context context = this.e;
        if (!hx5.f(context)) {
            boolean b = vu2Var.b();
            int i2 = vu2Var.b;
            if (b) {
                pendingIntent = vu2Var.c;
            } else {
                pendingIntent = null;
                Intent a = u75Var.a(i2, context, null);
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
                u75Var.g(context, i2, PendingIntent.getActivity(context, 0, intent, l5g.a | 134217728));
                Integer num = vu2Var.e;
                if (num == null) {
                    intValue = -1;
                } else {
                    intValue = num.intValue();
                }
                int i4 = intValue;
                x3g x3gVar = new x3g(i4, vu2Var.b, System.currentTimeMillis(), context.getPackageName(), false);
                hf4 hf4Var = u75Var.c;
                hf4 hf4Var2 = hf4Var;
                if (hf4Var == null) {
                    ?? t75Var = new t75(context, hf4.n, jp.g, s75.c);
                    u75Var.c = t75Var;
                    hf4Var2 = t75Var;
                }
                xee b2 = yee.b();
                b2.c = new sc4[]{kgg.b};
                b2.b = false;
                b2.a = new afe(x3gVar, (byte) 9);
                hf4Var2.e(2, b2.a());
                return true;
            }
        }
        return false;
    }

    public final void h(vu2 vu2Var, int i) {
        if (!g(vu2Var, i)) {
            gh9 gh9Var = this.y;
            gh9Var.sendMessage(gh9Var.obtainMessage(5, i, 0, vu2Var));
        }
    }

    @Override
    public final boolean handleMessage(android.os.Message r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z75.handleMessage(android.os.Message):boolean");
    }
}
