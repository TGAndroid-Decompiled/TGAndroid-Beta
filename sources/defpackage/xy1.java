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

    public xy1(t8f t8fVar, qkc qkcVar, String str) {
        this.a = (byte) 10;
        this.b = t8fVar;
        this.c = qkcVar;
        this.d = str;
    }

    private final void a() {
        dc9 dc9Var;
        hmd hmdVar = (hmd) this.b;
        HashMap hashMap = hmdVar.c.D;
        String str = (String) this.c;
        synchronized (hashMap) {
            dc9Var = (dc9) hmdVar.c.D.get(str);
        }
        if (dc9Var != null) {
            dc9Var.o((String) this.d);
        } else {
            omd.H.b("Discarded message for unknown namespace '%s'", str);
        }
    }

    private final void b() {
        int i;
        Task u;
        ek2 ek2Var = (ek2) this.c;
        Intent intent = ek2Var.a;
        String stringExtra = intent.getStringExtra("google.message_id");
        if (stringExtra == null) {
            stringExtra = intent.getStringExtra("message_id");
        }
        boolean isEmpty = TextUtils.isEmpty(stringExtra);
        Integer num = null;
        if (isEmpty) {
            u = Tasks.forResult(null);
        } else {
            Bundle bundle = new Bundle();
            Intent intent2 = ek2Var.a;
            String stringExtra2 = intent2.getStringExtra("google.message_id");
            if (stringExtra2 == null) {
                stringExtra2 = intent2.getStringExtra("message_id");
            }
            bundle.putString("google.message_id", stringExtra2);
            Intent intent3 = ek2Var.a;
            if (intent3.hasExtra("google.product_id")) {
                num = Integer.valueOf(intent3.getIntExtra("google.product_id", 0));
            }
            if (num != null) {
                bundle.putInt("google.product_id", num.intValue());
            }
            bundle.putBoolean("supports_message_handled", true);
            vnf t = vnf.t((Context) this.b);
            synchronized (t) {
                i = t.a;
                t.a = i + 1;
            }
            u = t.u(new rif(i, 2, bundle, (byte) 0));
        }
        u.addOnCompleteListener(xo3.e, new t29((CountDownLatch) this.d, (byte) 29));
    }

    private final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xy1.c():void");
    }

    @Override
    public final void run() {
        d80 d80Var;
        dc9 dc9Var;
        Bundle bundle = null;
        Object obj = null;
        switch (this.a) {
            case 0:
                ((zy1) this.d).K((File) this.c, (ArrayList) this.b);
                return;
            case 1:
                be9 be9Var = (be9) this.d;
                be9Var.b((d80) this.b, (TaskCompletionSource) this.c);
                ((AtomicInteger) be9Var.i.c).set(0);
                double min = Math.min(3600000.0d, Math.pow(be9Var.b, be9Var.a()) * (60000.0d / be9Var.a));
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
                    obj = ((vo4) this.b).call();
                } catch (Exception unused2) {
                }
                ((Handler) this.d).post(new ut4((wo4) this.c, obj, (byte) 10));
                return;
            case 3:
                wma wmaVar = (wma) this.d;
                wmaVar.d.c.remove((String) this.b);
                cg9 cg9Var = (cg9) this.c;
                if (!(cg9Var.a instanceof u3)) {
                    try {
                        cg9Var.get();
                        return;
                    } catch (Exception e) {
                        wmaVar.c.l(e);
                        return;
                    }
                }
                return;
            case 4:
                p4d.h((View) this.b, (z9b) this.c);
                ((ValueAnimator) this.d).start();
                return;
            case 5:
                e46 e46Var = (e46) this.b;
                rg8 rg8Var = (rg8) this.d;
                if (rg8Var.a > 0) {
                    Bundle bundle2 = (Bundle) rg8Var.c;
                    if (bundle2 != null) {
                        bundle = bundle2.getBundle((String) this.c);
                    }
                    e46Var.onCreate(bundle);
                }
                if (rg8Var.a >= 2) {
                    e46Var.onStart();
                }
                if (rg8Var.a >= 3) {
                    e46Var.onResume();
                }
                if (rg8Var.a >= 4) {
                    e46Var.onStop();
                }
                if (rg8Var.a >= 5) {
                    e46Var.onDestroy();
                    return;
                }
                return;
            case 6:
                a();
                return;
            case 7:
                zpd.H((zpd) this.b, (t29) this.c, (tg0) this.d);
                return;
            case 8:
                zpd.G((zpd) this.b, (vt2) this.c, (wt2) this.d);
                return;
            case 9:
                b();
                return;
            case 10:
                c();
                return;
            default:
                synchronized (((lof) this.b).I) {
                    dc9Var = (dc9) ((lof) this.b).I.get((String) this.c);
                }
                if (dc9Var != null) {
                    dc9Var.o((String) this.d);
                    return;
                } else {
                    lof.X.b("Discarded message for unknown namespace '%s'", (String) this.c);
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

    public xy1(View view, t4d t4dVar, z9b z9bVar, ValueAnimator valueAnimator) {
        this.a = (byte) 4;
        this.b = view;
        this.c = z9bVar;
        this.d = valueAnimator;
    }
}
