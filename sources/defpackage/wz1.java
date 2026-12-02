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

    public wz1(ocf ocfVar, qib qibVar, String str) {
        this.a = (byte) 9;
        this.b = ocfVar;
        this.c = qibVar;
        this.d = str;
    }

    private final void a() {
        ff9 ff9Var;
        eqd eqdVar = (eqd) this.b;
        HashMap hashMap = eqdVar.c.D;
        String str = (String) this.c;
        synchronized (hashMap) {
            ff9Var = (ff9) eqdVar.c.D.get(str);
        }
        if (ff9Var != null) {
            ff9Var.o((String) this.d);
        } else {
            lqd.H.b("Discarded message for unknown namespace '%s'", str);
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
            qrf t = qrf.t((Context) this.b);
            synchronized (t) {
                i = t.a;
                t.a = i + 1;
            }
            u = t.u(new mmf(i, 2, bundle, (byte) 0));
        }
        u.addOnCompleteListener(oq3.e, new v59((CountDownLatch) this.d, (byte) 29));
    }

    private final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wz1.c():void");
    }

    @Override
    public final void run() {
        a90 a90Var;
        ff9 ff9Var;
        Bundle bundle = null;
        Object obj = null;
        switch (this.a) {
            case 0:
                ((yz1) this.d).L((File) this.c, (ArrayList) this.b);
                return;
            case 1:
                ch9 ch9Var = (ch9) this.d;
                ch9Var.b((a90) this.b, (TaskCompletionSource) this.c);
                ((AtomicInteger) ch9Var.i.c).set(0);
                double min = Math.min(3600000.0d, Math.pow(ch9Var.b, ch9Var.a()) * (60000.0d / ch9Var.a));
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
                    obj = ((qq4) this.b).call();
                } catch (Exception unused2) {
                }
                ((Handler) this.d).post(new pv4((rq4) this.c, obj, (byte) 10));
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
                z66 z66Var = (z66) this.b;
                vj8 vj8Var = (vj8) this.d;
                if (vj8Var.a > 0) {
                    Bundle bundle2 = (Bundle) vj8Var.c;
                    if (bundle2 != null) {
                        bundle = bundle2.getBundle((String) this.c);
                    }
                    z66Var.onCreate(bundle);
                }
                if (vj8Var.a >= 2) {
                    z66Var.onStart();
                }
                if (vj8Var.a >= 3) {
                    z66Var.onResume();
                }
                if (vj8Var.a >= 4) {
                    z66Var.onStop();
                }
                if (vj8Var.a >= 5) {
                    z66Var.onDestroy();
                    return;
                }
                return;
            case 5:
                a();
                return;
            case 6:
                vtd.I((vtd) this.b, (v59) this.c, (ah0) this.d);
                return;
            case 7:
                vtd.H((vtd) this.b, (iv2) this.c, (jv2) this.d);
                return;
            case 8:
                b();
                return;
            case 9:
                c();
                return;
            default:
                synchronized (((gsf) this.b).I) {
                    ff9Var = (ff9) ((gsf) this.b).I.get((String) this.c);
                }
                if (ff9Var != null) {
                    ff9Var.o((String) this.d);
                    return;
                } else {
                    gsf.X.b("Discarded message for unknown namespace '%s'", (String) this.c);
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
