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
public final class xz1 implements Runnable {
    public final byte a;
    public Object b;
    public Object c;
    public Object d;

    public xz1(ncf ncfVar, qib qibVar, String str) {
        this.a = (byte) 9;
        this.b = ncfVar;
        this.c = qibVar;
        this.d = str;
    }

    private final void a() {
        ff9 ff9Var;
        dqd dqdVar = (dqd) this.b;
        HashMap hashMap = dqdVar.c.D;
        String str = (String) this.c;
        synchronized (hashMap) {
            ff9Var = (ff9) dqdVar.c.D.get(str);
        }
        if (ff9Var != null) {
            ff9Var.o((String) this.d);
        } else {
            kqd.H.b("Discarded message for unknown namespace '%s'", str);
        }
    }

    private final void b() {
        int i;
        Task u;
        ml2 ml2Var = (ml2) this.c;
        Intent intent = ml2Var.a;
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
            Intent intent2 = ml2Var.a;
            String stringExtra2 = intent2.getStringExtra("google.message_id");
            if (stringExtra2 == null) {
                stringExtra2 = intent2.getStringExtra("message_id");
            }
            bundle.putString("google.message_id", stringExtra2);
            Intent intent3 = ml2Var.a;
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
        u.addOnCompleteListener(pq3.e, new v59((CountDownLatch) this.d, (byte) 29));
    }

    private final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xz1.c():void");
    }

    @Override
    public final void run() {
        b90 b90Var;
        ff9 ff9Var;
        Bundle bundle = null;
        Object obj = null;
        switch (this.a) {
            case 0:
                ((zz1) this.d).L((File) this.c, (ArrayList) this.b);
                return;
            case 1:
                ch9 ch9Var = (ch9) this.d;
                ch9Var.b((b90) this.b, (TaskCompletionSource) this.c);
                ((AtomicInteger) ch9Var.i.c).set(0);
                double min = Math.min(3600000.0d, Math.pow(ch9Var.b, ch9Var.a()) * (60000.0d / ch9Var.a));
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
                    obj = ((rq4) this.b).call();
                } catch (Exception unused2) {
                }
                ((Handler) this.d).post(new qv4((sq4) this.c, obj, (byte) 10));
                return;
            case 3:
                aqa aqaVar = (aqa) this.d;
                aqaVar.d.c.remove((String) this.b);
                dj9 dj9Var = (dj9) this.c;
                if (!(dj9Var.a instanceof u3)) {
                    try {
                        dj9Var.get();
                        return;
                    } catch (Exception e) {
                        aqaVar.c.l(e);
                        return;
                    }
                }
                return;
            case 4:
                a76 a76Var = (a76) this.b;
                vj8 vj8Var = (vj8) this.d;
                if (vj8Var.a > 0) {
                    Bundle bundle2 = (Bundle) vj8Var.c;
                    if (bundle2 != null) {
                        bundle = bundle2.getBundle((String) this.c);
                    }
                    a76Var.onCreate(bundle);
                }
                if (vj8Var.a >= 2) {
                    a76Var.onStart();
                }
                if (vj8Var.a >= 3) {
                    a76Var.onResume();
                }
                if (vj8Var.a >= 4) {
                    a76Var.onStop();
                }
                if (vj8Var.a >= 5) {
                    a76Var.onDestroy();
                    return;
                }
                return;
            case 5:
                a();
                return;
            case 6:
                utd.I((utd) this.b, (v59) this.c, (bh0) this.d);
                return;
            case 7:
                utd.H((utd) this.b, (jv2) this.c, (kv2) this.d);
                return;
            case 8:
                b();
                return;
            case 9:
                c();
                return;
            default:
                synchronized (((fsf) this.b).I) {
                    ff9Var = (ff9) ((fsf) this.b).I.get((String) this.c);
                }
                if (ff9Var != null) {
                    ff9Var.o((String) this.d);
                    return;
                } else {
                    fsf.X.b("Discarded message for unknown namespace '%s'", (String) this.c);
                    return;
                }
        }
    }

    public xz1(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public xz1(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public xz1() {
        this.a = (byte) 2;
    }
}
