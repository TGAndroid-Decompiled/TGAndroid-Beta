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
public final class x12 implements Runnable {
    public final byte a;
    public Object b;
    public Object c;
    public Object d;

    public x12(ttf ttfVar, s8b s8bVar, String str) {
        this.a = (byte) 9;
        this.b = ttfVar;
        this.c = s8bVar;
        this.d = str;
    }

    private final void a() {
        lr9 lr9Var;
        k7e k7eVar = (k7e) this.b;
        HashMap hashMap = k7eVar.c.D;
        String str = (String) this.c;
        synchronized (hashMap) {
            lr9Var = (lr9) k7eVar.c.D.get(str);
        }
        if (lr9Var != null) {
            lr9Var.o((String) this.d);
        } else {
            r7e.H.b("Discarded message for unknown namespace '%s'", str);
        }
    }

    private final void b() {
        int i;
        Task u;
        mo2 mo2Var = (mo2) this.c;
        Intent intent = mo2Var.a;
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
            Intent intent2 = mo2Var.a;
            String stringExtra2 = intent2.getStringExtra("google.message_id");
            if (stringExtra2 == null) {
                stringExtra2 = intent2.getStringExtra("message_id");
            }
            bundle.putString("google.message_id", stringExtra2);
            Intent intent3 = mo2Var.a;
            if (intent3.hasExtra("google.product_id")) {
                num = Integer.valueOf(intent3.getIntExtra("google.product_id", 0));
            }
            if (num != null) {
                bundle.putInt("google.product_id", num.intValue());
            }
            bundle.putBoolean("supports_message_handled", true);
            u8g t = u8g.t((Context) this.b);
            synchronized (t) {
                i = t.a;
                t.a = i + 1;
            }
            u = t.u(new q3g(i, 2, bundle, (byte) 0));
        }
        u.addOnCompleteListener(jv3.e, new jxd((CountDownLatch) this.d, (byte) 5));
    }

    private final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x12.c():void");
    }

    @Override
    public final void run() {
        xa0 xa0Var;
        lr9 lr9Var;
        Bundle bundle = null;
        Object obj = null;
        switch (this.a) {
            case 0:
                ((z12) this.d).L((File) this.c, (ArrayList) this.b);
                return;
            case 1:
                kt9 kt9Var = (kt9) this.d;
                kt9Var.b((xa0) this.b, (TaskCompletionSource) this.c);
                ((AtomicInteger) kt9Var.i.c).set(0);
                double min = Math.min(3600000.0d, Math.pow(kt9Var.b, kt9Var.a()) * (60000.0d / kt9Var.a));
                String str = "Delay for: " + String.format(Locale.US, "%.2f", Double.valueOf(min / 1000.0d)) + " s for report: " + xa0Var.b;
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
                    obj = ((vw4) this.b).call();
                } catch (Exception unused2) {
                }
                ((Handler) this.d).post(new f25((ww4) this.c, obj, (byte) 10));
                return;
            case 3:
                e3b e3bVar = (e3b) this.d;
                e3bVar.d.c.remove((String) this.b);
                ev9 ev9Var = (ev9) this.c;
                if (!(ev9Var.a instanceof u3)) {
                    try {
                        ev9Var.get();
                        return;
                    } catch (Exception e) {
                        e3bVar.c.l(e);
                        return;
                    }
                }
                return;
            case 4:
                hg6 hg6Var = (hg6) this.b;
                ov8 ov8Var = (ov8) this.d;
                if (ov8Var.a > 0) {
                    Bundle bundle2 = (Bundle) ov8Var.c;
                    if (bundle2 != null) {
                        bundle = bundle2.getBundle((String) this.c);
                    }
                    hg6Var.onCreate(bundle);
                }
                if (ov8Var.a >= 2) {
                    hg6Var.onStart();
                }
                if (ov8Var.a >= 3) {
                    hg6Var.onResume();
                }
                if (ov8Var.a >= 4) {
                    hg6Var.onStop();
                }
                if (ov8Var.a >= 5) {
                    hg6Var.onDestroy();
                    return;
                }
                return;
            case 5:
                a();
                return;
            case 6:
                cbe.H((cbe) this.b, (r39) this.c, (wg0) this.d);
                return;
            case 7:
                cbe.G((cbe) this.b, (ly2) this.c, (my2) this.d);
                return;
            case 8:
                b();
                return;
            case 9:
                c();
                return;
            default:
                synchronized (((k9g) this.b).I) {
                    lr9Var = (lr9) ((k9g) this.b).I.get((String) this.c);
                }
                if (lr9Var != null) {
                    lr9Var.o((String) this.d);
                    return;
                } else {
                    k9g.X.b("Discarded message for unknown namespace '%s'", (String) this.c);
                    return;
                }
        }
    }

    public x12(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public x12(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public x12() {
        this.a = (byte) 2;
    }
}
