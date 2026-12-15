package defpackage;

import android.os.SystemClock;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
public final class w56 implements u56 {
    public final ldf a;
    public final sdf b;
    public final Executor c;
    public final AtomicReference d;
    public final CancellationTokenSource e = new CancellationTokenSource();
    public final nwe f;

    public w56(xle xleVar, ldf ldfVar, Executor executor) {
        this.a = ldfVar;
        this.c = executor;
        this.d = new AtomicReference(xleVar);
        xleVar.getClass();
        this.f = nwe.TYPE_THICK;
        this.b = new sdf(an7.c().b(), (byte) 0);
    }

    public static final ewe e() {
        ?? obj = new Object();
        obj.a = Float.valueOf(-1.0f);
        return new ewe(obj);
    }

    @Override
    public final yb4[] a() {
        return this.f == nwe.TYPE_THICK ? n28.a : new yb4[]{n28.b};
    }

    public final Task c(final String str) {
        boolean z;
        l7f.i(str, "Text can not be null");
        final xle xleVar = (xle) this.d.get();
        if (xleVar != null) {
            z = true;
        } else {
            z = false;
        }
        l7f.j("LanguageIdentification has been closed", z);
        final boolean z2 = !((AtomicBoolean) xleVar.c).get();
        return xleVar.a(this.c, new Callable() {
            @Override
            public final Object call() {
                w56 w56Var = w56.this;
                xle xleVar2 = xleVar;
                String str2 = str;
                boolean z3 = z2;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    String h = xleVar2.h(str2.substring(0, Math.min(str2.length(), 200)));
                    ?? obj = new Object();
                    ?? obj2 = new Object();
                    obj2.a = h;
                    obj.a = new w1f(obj2);
                    w56Var.d(elapsedRealtime, z3, new z2f(obj), twe.NO_ERROR);
                    return h;
                } catch (RuntimeException e) {
                    w56Var.d(elapsedRealtime, z3, null, twe.UNKNOWN_ERROR);
                    throw e;
                }
            }
        }, this.e.getToken());
    }

    @Override
    @n08(o96.ON_DESTROY)
    public void close() {
        String a;
        xle xleVar = (xle) this.d.getAndSet(null);
        if (xleVar == null) {
            return;
        }
        this.e.cancel();
        xleVar.g(this.c);
        ?? obj = new Object();
        obj.c = this.f;
        byd bydVar = new byd((byte) 9);
        bydVar.c = e();
        obj.d = new z3f(bydVar);
        oy oyVar = new oy((q9d) obj, 1);
        ldf ldfVar = this.a;
        Task task = ldfVar.e;
        if (task.isSuccessful()) {
            a = (String) task.getResult();
        } else {
            a = l96.c.a(ldfVar.g);
        }
        l4c.c(1, new re1(ldfVar, oyVar, bxe.ON_DEVICE_LANGUAGE_IDENTIFICATION_CLOSE, a, (byte) 3));
    }

    public final void d(long j, boolean z, z2f z2fVar, twe tweVar) {
        String a;
        int i;
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        ldf ldfVar = this.a;
        bxe bxeVar = bxe.ON_DEVICE_LANGUAGE_IDENTIFICATION_DETECT;
        ldfVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        HashMap hashMap = ldfVar.i;
        if (hashMap.get(bxeVar) == null || elapsedRealtime2 - ((Long) hashMap.get(bxeVar)).longValue() > 30000) {
            hashMap.put(bxeVar, Long.valueOf(elapsedRealtime2));
            byd bydVar = new byd((byte) 9);
            bydVar.c = e();
            byd bydVar2 = new byd((byte) 8);
            bydVar2.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            bydVar2.d = Boolean.valueOf(z);
            bydVar2.c = tweVar;
            bydVar.b = new bve(bydVar2);
            if (z2fVar != null) {
                bydVar.d = z2fVar;
            }
            ?? obj = new Object();
            obj.c = this.f;
            obj.d = new z3f(bydVar);
            oy oyVar = new oy((q9d) obj, 0);
            Task task = ldfVar.e;
            if (task.isSuccessful()) {
                a = (String) task.getResult();
            } else {
                a = l96.c.a(ldfVar.g);
            }
            l4c.c(1, new re1(ldfVar, oyVar, bxeVar, a, (byte) 3));
        }
        long currentTimeMillis = System.currentTimeMillis();
        sdf sdfVar = this.b;
        if (this.f == nwe.TYPE_THICK) {
            i = 24603;
        } else {
            i = 24602;
        }
        int i2 = i;
        short s = tweVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (sdfVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (sdfVar.b.get() != -1 && elapsedRealtime3 - sdfVar.b.get() <= 1800000) {
                return;
            }
            sdfVar.a.i(new oub(0, Arrays.asList(new sm7(i2, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new jj2(sdfVar, elapsedRealtime3, (byte) 11));
        }
    }
}
