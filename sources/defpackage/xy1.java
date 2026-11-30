package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;
public final class xy1 implements Runnable {
    public final byte a;
    public Object b;
    public Object c;
    public Object d;

    public xy1(laf lafVar, ylc ylcVar, String str) {
        this.a = (byte) 10;
        this.b = lafVar;
        this.c = ylcVar;
        this.d = str;
    }

    private final void a() {
        kd9 kd9Var;
        znd zndVar = (znd) this.b;
        HashMap hashMap = zndVar.c.D;
        String str = (String) this.c;
        synchronized (hashMap) {
            kd9Var = (kd9) zndVar.c.D.get(str);
        }
        if (kd9Var != null) {
            kd9Var.o((String) this.d);
        } else {
            god.H.b("Discarded message for unknown namespace '%s'", str);
        }
    }

    private final void b() {
        int i;
        Task u;
        fk2 fk2Var = (fk2) this.c;
        Intent intent = fk2Var.a;
        String stringExtra = intent.getStringExtra("google.message_id");
        if (stringExtra == null) {
            stringExtra = intent.getStringExtra("message_id");
        }
        Integer num = null;
        if (TextUtils.isEmpty(stringExtra)) {
            u = Tasks.forResult(null);
        } else {
            Bundle bundle = new Bundle();
            Intent intent2 = fk2Var.a;
            String stringExtra2 = intent2.getStringExtra("google.message_id");
            if (stringExtra2 == null) {
                stringExtra2 = intent2.getStringExtra("message_id");
            }
            bundle.putString("google.message_id", stringExtra2);
            Intent intent3 = fk2Var.a;
            if (intent3.hasExtra("google.product_id")) {
                num = Integer.valueOf(intent3.getIntExtra("google.product_id", 0));
            }
            if (num != null) {
                bundle.putInt("google.product_id", num.intValue());
            }
            bundle.putBoolean("supports_message_handled", true);
            npf t = npf.t((Context) this.b);
            synchronized (t) {
                i = t.a;
                t.a = i + 1;
            }
            u = t.u(new jkf(i, 2, bundle, (byte) 0));
        }
        u.addOnCompleteListener(ap3.e, new a8e((CountDownLatch) this.d, (byte) 0));
    }

    private final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xy1.c():void");
    }

    @Override
    public final void run() {
        d80 d80Var;
        kd9 kd9Var;
        Bundle bundle = null;
        Object obj = null;
        switch (this.a) {
            case 0:
                ((zy1) this.d).K((File) this.c, (ArrayList) this.b);
                return;
            case 1:
                if9 if9Var = (if9) this.d;
                if9Var.b((d80) this.b, (TaskCompletionSource) this.c);
                ((AtomicInteger) if9Var.i.c).set(0);
                double min = Math.min(3600000.0d, Math.pow(if9Var.b, if9Var.a()) * (60000.0d / if9Var.a));
                String str = "Delay for: " + String.format(Locale.US, "%.2f", Double.valueOf(min / 1000.0d)) + " s for report: " + d80Var.b;
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", str, null);
                }
                try {
                    Thread.sleep((long) min);
                    return;
                } catch (InterruptedException unused) {
                    return;
                }
            case 2:
                try {
                    obj = ((ap4) this.b).call();
                } catch (Exception unused2) {
                }
                ((Handler) this.d).post(new zt4((bp4) this.c, obj, (byte) 10));
                return;
            case 3:
                doa doaVar = (doa) this.d;
                doaVar.d.c.remove((String) this.b);
                jh9 jh9Var = (jh9) this.c;
                if (!(jh9Var.a instanceof u3)) {
                    try {
                        jh9Var.get();
                        return;
                    } catch (Exception e) {
                        doaVar.c.l(e);
                        return;
                    }
                }
                return;
            case 4:
                h6d.h((View) this.b, (gbb) this.c);
                ((ValueAnimator) this.d).start();
                return;
            case 5:
                h56 h56Var = (h56) this.b;
                zh8 zh8Var = (zh8) this.d;
                if (zh8Var.a > 0) {
                    Bundle bundle2 = (Bundle) zh8Var.c;
                    if (bundle2 != null) {
                        bundle = bundle2.getBundle((String) this.c);
                    }
                    h56Var.onCreate(bundle);
                }
                if (zh8Var.a >= 2) {
                    h56Var.onStart();
                }
                if (zh8Var.a >= 3) {
                    h56Var.onResume();
                }
                if (zh8Var.a >= 4) {
                    h56Var.onStop();
                }
                if (zh8Var.a >= 5) {
                    h56Var.onDestroy();
                    return;
                }
                return;
            case 6:
                a();
                return;
            case 7:
                rrd.H((rrd) this.b, (d39) this.c, (tg0) this.d);
                return;
            case 8:
                rrd.G((rrd) this.b, (vt2) this.c, (wt2) this.d);
                return;
            case 9:
                b();
                return;
            case 10:
                c();
                return;
            default:
                synchronized (((dqf) this.b).I) {
                    kd9Var = (kd9) ((dqf) this.b).I.get((String) this.c);
                }
                if (kd9Var != null) {
                    kd9Var.o((String) this.d);
                    return;
                } else {
                    dqf.X.b("Discarded message for unknown namespace '%s'", (String) this.c);
                    return;
                }
        }
    }

    public xy1(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public xy1(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public xy1() {
        this.a = (byte) 2;
    }

    public xy1(View view, l6d l6dVar, gbb gbbVar, ValueAnimator valueAnimator) {
        this.a = (byte) 4;
        this.b = view;
        this.c = gbbVar;
        this.d = valueAnimator;
    }
}
