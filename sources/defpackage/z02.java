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
public final class z02 implements Runnable {
    public final byte a;
    public Object b;
    public Object c;
    public Object d;

    public z02(grf grfVar, iga igaVar, String str) {
        this.a = (byte) 9;
        this.b = grfVar;
        this.c = igaVar;
        this.d = str;
    }

    private final void a() {
        tp9 tp9Var;
        v4e v4eVar = (v4e) this.b;
        HashMap hashMap = v4eVar.c.D;
        String str = (String) this.c;
        synchronized (hashMap) {
            tp9Var = (tp9) v4eVar.c.D.get(str);
        }
        if (tp9Var != null) {
            tp9Var.o((String) this.d);
        } else {
            c5e.H.b("Discarded message for unknown namespace '%s'", str);
        }
    }

    private final void b() {
        int i;
        Task u;
        jn2 jn2Var = (jn2) this.c;
        Intent intent = jn2Var.a;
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
            Intent intent2 = jn2Var.a;
            String stringExtra2 = intent2.getStringExtra("google.message_id");
            if (stringExtra2 == null) {
                stringExtra2 = intent2.getStringExtra("message_id");
            }
            bundle.putString("google.message_id", stringExtra2);
            Intent intent3 = jn2Var.a;
            if (intent3.hasExtra("google.product_id")) {
                num = Integer.valueOf(intent3.getIntExtra("google.product_id", 0));
            }
            if (num != null) {
                bundle.putInt("google.product_id", num.intValue());
            }
            bundle.putBoolean("supports_message_handled", true);
            i6g t = i6g.t((Context) this.b);
            synchronized (t) {
                i = t.a;
                t.a = i + 1;
            }
            u = t.u(new e1g(i, 2, bundle, (byte) 0));
        }
        u.addOnCompleteListener(cu3.e, new zzb((CountDownLatch) this.d, (byte) 15));
    }

    private final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z02.c():void");
    }

    @Override
    public final void run() {
        x90 x90Var;
        tp9 tp9Var;
        Bundle bundle = null;
        Object obj = null;
        switch (this.a) {
            case 0:
                ((b12) this.d).L((File) this.c, (ArrayList) this.b);
                return;
            case 1:
                sr9 sr9Var = (sr9) this.d;
                sr9Var.b((x90) this.b, (TaskCompletionSource) this.c);
                ((AtomicInteger) sr9Var.i.c).set(0);
                double min = Math.min(3600000.0d, Math.pow(sr9Var.b, sr9Var.a()) * (60000.0d / sr9Var.a));
                String str = "Delay for: " + String.format(Locale.US, "%.2f", Double.valueOf(min / 1000.0d)) + " s for report: " + x90Var.b;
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
                    obj = ((rv4) this.b).call();
                } catch (Exception unused2) {
                }
                ((Handler) this.d).post(new a15((sv4) this.c, obj, (byte) 10));
                return;
            case 3:
                q1b q1bVar = (q1b) this.d;
                q1bVar.d.c.remove((String) this.b);
                nt9 nt9Var = (nt9) this.c;
                if (!(nt9Var.a instanceof u3)) {
                    try {
                        nt9Var.get();
                        return;
                    } catch (Exception e) {
                        q1bVar.c.l(e);
                        return;
                    }
                }
                return;
            case 4:
                ye6 ye6Var = (ye6) this.b;
                cu8 cu8Var = (cu8) this.d;
                if (cu8Var.a > 0) {
                    Bundle bundle2 = (Bundle) cu8Var.c;
                    if (bundle2 != null) {
                        bundle = bundle2.getBundle((String) this.c);
                    }
                    ye6Var.onCreate(bundle);
                }
                if (cu8Var.a >= 2) {
                    ye6Var.onStart();
                }
                if (cu8Var.a >= 3) {
                    ye6Var.onResume();
                }
                if (cu8Var.a >= 4) {
                    ye6Var.onStop();
                }
                if (cu8Var.a >= 5) {
                    ye6Var.onDestroy();
                    return;
                }
                return;
            case 5:
                a();
                return;
            case 6:
                n8e.H((n8e) this.b, (d99) this.c, (xh0) this.d);
                return;
            case 7:
                n8e.G((n8e) this.b, (ix2) this.c, (jx2) this.d);
                return;
            case 8:
                b();
                return;
            case 9:
                c();
                return;
            default:
                synchronized (((y6g) this.b).I) {
                    tp9Var = (tp9) ((y6g) this.b).I.get((String) this.c);
                }
                if (tp9Var != null) {
                    tp9Var.o((String) this.d);
                    return;
                } else {
                    y6g.X.b("Discarded message for unknown namespace '%s'", (String) this.c);
                    return;
                }
        }
    }

    public z02(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public z02(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public z02() {
        this.a = (byte) 2;
    }
}
