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

    public wz1(ncf ncfVar, pib pibVar, String str) {
        this.a = (byte) 9;
        this.b = ncfVar;
        this.c = pibVar;
        this.d = str;
    }

    private final void a() {
        ef9 ef9Var;
        dqd dqdVar = (dqd) this.b;
        HashMap hashMap = dqdVar.c.D;
        String str = (String) this.c;
        synchronized (hashMap) {
            ef9Var = (ef9) dqdVar.c.D.get(str);
        }
        if (ef9Var != null) {
            ef9Var.o((String) this.d);
        } else {
            kqd.H.b("Discarded message for unknown namespace '%s'", str);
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
            prf t = prf.t((Context) this.b);
            synchronized (t) {
                i = t.a;
                t.a = i + 1;
            }
            u = t.u(new lmf(i, 2, bundle, (byte) 0));
        }
        u.addOnCompleteListener(oq3.e, new u59((CountDownLatch) this.d, (byte) 29));
    }

    private final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wz1.c():void");
    }

    @Override
    public final void run() {
        a90 a90Var;
        ef9 ef9Var;
        Bundle bundle = null;
        Object obj = null;
        switch (this.a) {
            case 0:
                ((yz1) this.d).L((File) this.c, (ArrayList) this.b);
                return;
            case 1:
                bh9 bh9Var = (bh9) this.d;
                bh9Var.b((a90) this.b, (TaskCompletionSource) this.c);
                ((AtomicInteger) bh9Var.i.c).set(0);
                double min = Math.min(3600000.0d, Math.pow(bh9Var.b, bh9Var.a()) * (60000.0d / bh9Var.a));
                String str = "Delay for: " + String.format(Locale.US, "%.2f", Double.valueOf(min / 1000.0d)) + " s for report: " + a90Var.b;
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
                    obj = ((pq4) this.b).call();
                } catch (Exception unused2) {
                }
                ((Handler) this.d).post(new ov4((qq4) this.c, obj, (byte) 10));
                return;
            case 3:
                zpa zpaVar = (zpa) this.d;
                zpaVar.d.c.remove((String) this.b);
                cj9 cj9Var = (cj9) this.c;
                if (!(cj9Var.a instanceof u3)) {
                    try {
                        cj9Var.get();
                        return;
                    } catch (Exception e) {
                        zpaVar.c.l(e);
                        return;
                    }
                }
                return;
            case 4:
                y66 y66Var = (y66) this.b;
                uj8 uj8Var = (uj8) this.d;
                if (uj8Var.a > 0) {
                    Bundle bundle2 = (Bundle) uj8Var.c;
                    if (bundle2 != null) {
                        bundle = bundle2.getBundle((String) this.c);
                    }
                    y66Var.onCreate(bundle);
                }
                if (uj8Var.a >= 2) {
                    y66Var.onStart();
                }
                if (uj8Var.a >= 3) {
                    y66Var.onResume();
                }
                if (uj8Var.a >= 4) {
                    y66Var.onStop();
                }
                if (uj8Var.a >= 5) {
                    y66Var.onDestroy();
                    return;
                }
                return;
            case 5:
                a();
                return;
            case 6:
                utd.I((utd) this.b, (u59) this.c, (ah0) this.d);
                return;
            case 7:
                utd.H((utd) this.b, (iv2) this.c, (jv2) this.d);
                return;
            case 8:
                b();
                return;
            case 9:
                c();
                return;
            default:
                synchronized (((fsf) this.b).I) {
                    ef9Var = (ef9) ((fsf) this.b).I.get((String) this.c);
                }
                if (ef9Var != null) {
                    ef9Var.o((String) this.d);
                    return;
                } else {
                    fsf.X.b("Discarded message for unknown namespace '%s'", (String) this.c);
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
