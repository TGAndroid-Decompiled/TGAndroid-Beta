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

    public wz1(a7i a7iVar, ul9 ul9Var, String str) {
        this.a = (byte) 9;
        this.b = a7iVar;
        this.c = ul9Var;
        this.d = str;
    }

    private final void a() {
        sj9 sj9Var;
        skg skgVar = (skg) this.b;
        HashMap hashMap = skgVar.c.D;
        String str = (String) this.c;
        synchronized (hashMap) {
            sj9Var = (sj9) skgVar.c.D.get(str);
        }
        if (sj9Var != null) {
            sj9Var.o((String) this.d);
        } else {
            alg.H.b("Discarded message for unknown namespace '%s'", str);
        }
    }

    private final void b() {
        int i;
        Task u;
        ql2 ql2Var = (ql2) this.c;
        Intent intent = ql2Var.a;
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
            Intent intent2 = ql2Var.a;
            String stringExtra2 = intent2.getStringExtra("google.message_id");
            if (stringExtra2 == null) {
                stringExtra2 = intent2.getStringExtra("message_id");
            }
            bundle.putString("google.message_id", stringExtra2);
            Intent intent3 = ql2Var.a;
            if (intent3.hasExtra("google.product_id")) {
                num = Integer.valueOf(intent3.getIntExtra("google.product_id", 0));
            }
            if (num != null) {
                bundle.putInt("google.product_id", num.intValue());
            }
            bundle.putBoolean("supports_message_handled", true);
            cmi t = cmi.t((Context) this.b);
            synchronized (t) {
                i = t.a;
                t.a = i + 1;
            }
            u = t.u(new ygi(i, 2, bundle, (byte) 0));
        }
        u.addOnCompleteListener(ds3.e, new q8b((CountDownLatch) this.d, (byte) 19));
    }

    private final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wz1.c():void");
    }

    @Override
    public final void run() {
        fa0 fa0Var;
        sj9 sj9Var;
        Bundle bundle = null;
        Object obj = null;
        switch (this.a) {
            case 0:
                ((yz1) this.d).L((File) this.c, (ArrayList) this.b);
                return;
            case 1:
                ql9 ql9Var = (ql9) this.d;
                ql9Var.b((fa0) this.b, (TaskCompletionSource) this.c);
                ((AtomicInteger) ql9Var.i.c).set(0);
                double min = Math.min(3600000.0d, Math.pow(ql9Var.b, ql9Var.a()) * (60000.0d / ql9Var.a));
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
                    obj = ((rs4) this.b).call();
                } catch (Exception unused2) {
                }
                ((Handler) this.d).post(new ay4((ss4) this.c, obj, (byte) 10));
                return;
            case 3:
                rta rtaVar = (rta) this.d;
                rtaVar.d.c.remove((String) this.b);
                mn9 mn9Var = (mn9) this.c;
                if (!(mn9Var.a instanceof u3)) {
                    try {
                        mn9Var.get();
                        return;
                    } catch (Exception e) {
                        rtaVar.c.l(e);
                        return;
                    }
                }
                return;
            case 4:
                ba6 ba6Var = (ba6) this.b;
                so8 so8Var = (so8) this.d;
                if (so8Var.a > 0) {
                    Bundle bundle2 = (Bundle) so8Var.c;
                    if (bundle2 != null) {
                        bundle = bundle2.getBundle((String) this.c);
                    }
                    ba6Var.onCreate(bundle);
                }
                if (so8Var.a >= 2) {
                    ba6Var.onStart();
                }
                if (so8Var.a >= 3) {
                    ba6Var.onResume();
                }
                if (so8Var.a >= 4) {
                    ba6Var.onStop();
                }
                if (so8Var.a >= 5) {
                    ba6Var.onDestroy();
                    return;
                }
                return;
            case 5:
                a();
                return;
            case 6:
                log.H((log) this.b, (h39) this.c, (ag0) this.d);
                return;
            case 7:
                log.G((log) this.b, (mv2) this.c, (nv2) this.d);
                return;
            case 8:
                b();
                return;
            case 9:
                c();
                return;
            default:
                synchronized (((smi) this.b).I) {
                    sj9Var = (sj9) ((smi) this.b).I.get((String) this.c);
                }
                if (sj9Var != null) {
                    sj9Var.o((String) this.d);
                    return;
                } else {
                    smi.X.b("Discarded message for unknown namespace '%s'", (String) this.c);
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
