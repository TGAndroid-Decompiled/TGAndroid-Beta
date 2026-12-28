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
public final class vz1 implements Runnable {
    public final byte a;
    public Object b;
    public Object c;
    public Object d;

    public vz1(h3i h3iVar, uyh uyhVar, String str) {
        this.a = (byte) 9;
        this.b = h3iVar;
        this.c = uyhVar;
        this.d = str;
    }

    private final void a() {
        ai9 ai9Var;
        ygg yggVar = (ygg) this.b;
        HashMap hashMap = yggVar.c.D;
        String str = (String) this.c;
        synchronized (hashMap) {
            ai9Var = (ai9) yggVar.c.D.get(str);
        }
        if (ai9Var != null) {
            ai9Var.o((String) this.d);
        } else {
            ghg.H.b("Discarded message for unknown namespace '%s'", str);
        }
    }

    private final void b() {
        int i;
        Task u;
        pl2 pl2Var = (pl2) this.c;
        Intent intent = pl2Var.a;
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
            Intent intent2 = pl2Var.a;
            String stringExtra2 = intent2.getStringExtra("google.message_id");
            if (stringExtra2 == null) {
                stringExtra2 = intent2.getStringExtra("message_id");
            }
            bundle.putString("google.message_id", stringExtra2);
            Intent intent3 = pl2Var.a;
            if (intent3.hasExtra("google.product_id")) {
                num = Integer.valueOf(intent3.getIntExtra("google.product_id", 0));
            }
            if (num != null) {
                bundle.putInt("google.product_id", num.intValue());
            }
            bundle.putBoolean("supports_message_handled", true);
            iii t = iii.t((Context) this.b);
            synchronized (t) {
                i = t.a;
                t.a = i + 1;
            }
            u = t.u(new edi(i, 2, bundle, (byte) 0));
        }
        u.addOnCompleteListener(cs3.e, new x6b((CountDownLatch) this.d, (byte) 19));
    }

    private final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vz1.c():void");
    }

    @Override
    public final void run() {
        fa0 fa0Var;
        ai9 ai9Var;
        Bundle bundle = null;
        Object obj = null;
        switch (this.a) {
            case 0:
                ((xz1) this.d).L((File) this.c, (ArrayList) this.b);
                return;
            case 1:
                yj9 yj9Var = (yj9) this.d;
                yj9Var.b((fa0) this.b, (TaskCompletionSource) this.c);
                ((AtomicInteger) yj9Var.i.c).set(0);
                double min = Math.min(3600000.0d, Math.pow(yj9Var.b, yj9Var.a()) * (60000.0d / yj9Var.a));
                String str = "Delay for: " + String.format(Locale.US, "%.2f", Double.valueOf(min / 1000.0d)) + " s for report: " + fa0Var.b;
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
                    obj = ((qs4) this.b).call();
                } catch (Exception unused2) {
                }
                ((Handler) this.d).post(new zx4((rs4) this.c, obj, (byte) 10));
                return;
            case 3:
                yra yraVar = (yra) this.d;
                yraVar.d.c.remove((String) this.b);
                tl9 tl9Var = (tl9) this.c;
                if (!(tl9Var.a instanceof u3)) {
                    try {
                        tl9Var.get();
                        return;
                    } catch (Exception e) {
                        yraVar.c.l(e);
                        return;
                    }
                }
                return;
            case 4:
                x96 x96Var = (x96) this.b;
                an8 an8Var = (an8) this.d;
                if (an8Var.a > 0) {
                    Bundle bundle2 = (Bundle) an8Var.c;
                    if (bundle2 != null) {
                        bundle = bundle2.getBundle((String) this.c);
                    }
                    x96Var.onCreate(bundle);
                }
                if (an8Var.a >= 2) {
                    x96Var.onStart();
                }
                if (an8Var.a >= 3) {
                    x96Var.onResume();
                }
                if (an8Var.a >= 4) {
                    x96Var.onStop();
                }
                if (an8Var.a >= 5) {
                    x96Var.onDestroy();
                    return;
                }
                return;
            case 5:
                a();
                return;
            case 6:
                rkg.H((rkg) this.b, (q19) this.c, (ag0) this.d);
                return;
            case 7:
                rkg.G((rkg) this.b, (lv2) this.c, (mv2) this.d);
                return;
            case 8:
                b();
                return;
            case 9:
                c();
                return;
            default:
                synchronized (((yii) this.b).I) {
                    ai9Var = (ai9) ((yii) this.b).I.get((String) this.c);
                }
                if (ai9Var != null) {
                    ai9Var.o((String) this.d);
                    return;
                } else {
                    yii.X.b("Discarded message for unknown namespace '%s'", (String) this.c);
                    return;
                }
        }
    }

    public vz1(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public vz1(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public vz1() {
        this.a = (byte) 2;
    }
}
