package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;
public final class wz1 implements Runnable {
    public final byte a;
    public Object b;
    public Object c;
    public Object d;

    public wz1(cef cefVar, dkb dkbVar, String str) {
        this.a = (byte) 9;
        this.b = cefVar;
        this.c = dkbVar;
        this.d = str;
    }

    private final void a() {
        kg9 kg9Var;
        trd trdVar = (trd) this.b;
        HashMap hashMap = trdVar.c.D;
        String str = (String) this.c;
        synchronized (hashMap) {
            kg9Var = (kg9) trdVar.c.D.get(str);
        }
        if (kg9Var != null) {
            kg9Var.o((String) this.d);
        } else {
            asd.H.b("Discarded message for unknown namespace '%s'", str);
        }
    }

    private final void b() {
        int i;
        Task u;
        ll2 ll2Var = (ll2) this.c;
        Intent intent = ll2Var.a;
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
            Intent intent2 = ll2Var.a;
            String stringExtra2 = intent2.getStringExtra("google.message_id");
            if (stringExtra2 == null) {
                stringExtra2 = intent2.getStringExtra("message_id");
            }
            bundle.putString("google.message_id", stringExtra2);
            Intent intent3 = ll2Var.a;
            if (intent3.hasExtra("google.product_id")) {
                num = Integer.valueOf(intent3.getIntExtra("google.product_id", 0));
            }
            if (num != null) {
                bundle.putInt("google.product_id", num.intValue());
            }
            bundle.putBoolean("supports_message_handled", true);
            etf t = etf.t((Context) this.b);
            synchronized (t) {
                i = t.a;
                t.a = i + 1;
            }
            u = t.u(new aof(i, 2, bundle, (byte) 0));
        }
        u.addOnCompleteListener(pq3.e, new hkd((CountDownLatch) this.d, (byte) 4));
    }

    private final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wz1.c():void");
    }

    @Override
    public final void run() {
        b90 b90Var;
        kg9 kg9Var;
        Bundle bundle = null;
        Object obj = null;
        switch (this.a) {
            case 0:
                ((yz1) this.d).L((File) this.c, (ArrayList) this.b);
                return;
            case 1:
                ii9 ii9Var = (ii9) this.d;
                ii9Var.b((b90) this.b, (TaskCompletionSource) this.c);
                ((AtomicInteger) ii9Var.i.c).set(0);
                double min = Math.min(3600000.0d, Math.pow(ii9Var.b, ii9Var.a()) * (60000.0d / ii9Var.a));
                String str = "Delay for: " + String.format(Locale.US, "%.2f", Double.valueOf(min / 1000.0d)) + " s for report: " + b90Var.b;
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
                    obj = ((zq4) this.b).call();
                } catch (Exception unused2) {
                }
                ((Handler) this.d).post(new yv4((ar4) this.c, obj, (byte) 10));
                return;
            case 3:
                hra hraVar = (hra) this.d;
                hraVar.d.c.remove((String) this.b);
                jk9 jk9Var = (jk9) this.c;
                if (!(jk9Var.a instanceof u3)) {
                    try {
                        jk9Var.get();
                        return;
                    } catch (Exception e) {
                        hraVar.c.l(e);
                        return;
                    }
                }
                return;
            case 4:
                j76 j76Var = (j76) this.b;
                cl8 cl8Var = (cl8) this.d;
                if (cl8Var.a > 0) {
                    Bundle bundle2 = (Bundle) cl8Var.c;
                    if (bundle2 != null) {
                        bundle = bundle2.getBundle((String) this.c);
                    }
                    j76Var.onCreate(bundle);
                }
                if (cl8Var.a >= 2) {
                    j76Var.onStart();
                }
                if (cl8Var.a >= 3) {
                    j76Var.onResume();
                }
                if (cl8Var.a >= 4) {
                    j76Var.onStop();
                }
                if (cl8Var.a >= 5) {
                    j76Var.onDestroy();
                    return;
                }
                return;
            case 5:
                a();
                return;
            case 6:
                kvd.I((kvd) this.b, (ct8) this.c, (bh0) this.d);
                return;
            case 7:
                kvd.H((kvd) this.b, (iv2) this.c, (jv2) this.d);
                return;
            case 8:
                b();
                return;
            case 9:
                c();
                return;
            default:
                synchronized (((utf) this.b).I) {
                    kg9Var = (kg9) ((utf) this.b).I.get((String) this.c);
                }
                if (kg9Var != null) {
                    kg9Var.o((String) this.d);
                    return;
                } else {
                    utf.X.b("Discarded message for unknown namespace '%s'", (String) this.c);
                    return;
                }
        }
    }

    public wz1(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public wz1(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public wz1() {
        this.a = (byte) 2;
    }
}
