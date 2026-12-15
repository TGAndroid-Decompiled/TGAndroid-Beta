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
public final class y56 implements w56 {
    public final ndf a;
    public final udf b;
    public final Executor c;
    public final AtomicReference d;
    public final CancellationTokenSource e = new CancellationTokenSource();
    public final pwe f;

    public y56(zle zleVar, ndf ndfVar, Executor executor) {
        this.a = ndfVar;
        this.c = executor;
        this.d = new AtomicReference(zleVar);
        zleVar.getClass();
        this.f = pwe.TYPE_THICK;
        this.b = new udf(cn7.c().b(), (byte) 0);
    }

    public static final gwe e() {
        ?? obj = new Object();
        obj.a = Float.valueOf(-1.0f);
        return new gwe(obj);
    }

    @Override
    public final yb4[] a() {
        return this.f == pwe.TYPE_THICK ? q28.a : new yb4[]{q28.b};
    }

    public final Task c(final String str) {
        boolean z;
        n7f.i(str, "Text can not be null");
        final zle zleVar = (zle) this.d.get();
        if (zleVar != null) {
            z = true;
        } else {
            z = false;
        }
        n7f.j("LanguageIdentification has been closed", z);
        final boolean z2 = !((AtomicBoolean) zleVar.c).get();
        return zleVar.a(this.c, new Callable() {
            @Override
            public final Object call() {
                y56 y56Var = y56.this;
                zle zleVar2 = zleVar;
                String str2 = str;
                boolean z3 = z2;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    String h = zleVar2.h(str2.substring(0, Math.min(str2.length(), 200)));
                    ?? obj = new Object();
                    ?? obj2 = new Object();
                    obj2.a = h;
                    obj.a = new y1f(obj2);
                    y56Var.d(elapsedRealtime, z3, new b3f(obj), vwe.NO_ERROR);
                    return h;
                } catch (RuntimeException e) {
                    y56Var.d(elapsedRealtime, z3, null, vwe.UNKNOWN_ERROR);
                    throw e;
                }
            }
        }, this.e.getToken());
    }

    @Override
    @p08(q96.ON_DESTROY)
    public void close() {
        String a;
        zle zleVar = (zle) this.d.getAndSet(null);
        if (zleVar == null) {
            return;
        }
        this.e.cancel();
        zleVar.g(this.c);
        ?? obj = new Object();
        obj.c = this.f;
        dyd dydVar = new dyd((byte) 9);
        dydVar.c = e();
        obj.d = new b4f(dydVar);
        oy oyVar = new oy((s9d) obj, 1);
        ndf ndfVar = this.a;
        Task task = ndfVar.e;
        if (task.isSuccessful()) {
            a = (String) task.getResult();
        } else {
            a = n96.c.a(ndfVar.g);
        }
        n4c.c(1, new re1(ndfVar, oyVar, dxe.ON_DEVICE_LANGUAGE_IDENTIFICATION_CLOSE, a, (byte) 3));
    }

    public final void d(long j, boolean z, b3f b3fVar, vwe vweVar) {
        String a;
        int i;
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        ndf ndfVar = this.a;
        dxe dxeVar = dxe.ON_DEVICE_LANGUAGE_IDENTIFICATION_DETECT;
        ndfVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        HashMap hashMap = ndfVar.i;
        if (hashMap.get(dxeVar) == null || elapsedRealtime2 - ((Long) hashMap.get(dxeVar)).longValue() > 30000) {
            hashMap.put(dxeVar, Long.valueOf(elapsedRealtime2));
            dyd dydVar = new dyd((byte) 9);
            dydVar.c = e();
            dyd dydVar2 = new dyd((byte) 8);
            dydVar2.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            dydVar2.d = Boolean.valueOf(z);
            dydVar2.c = vweVar;
            dydVar.b = new dve(dydVar2);
            if (b3fVar != null) {
                dydVar.d = b3fVar;
            }
            ?? obj = new Object();
            obj.c = this.f;
            obj.d = new b4f(dydVar);
            oy oyVar = new oy((s9d) obj, 0);
            Task task = ndfVar.e;
            if (task.isSuccessful()) {
                a = (String) task.getResult();
            } else {
                a = n96.c.a(ndfVar.g);
            }
            n4c.c(1, new re1(ndfVar, oyVar, dxeVar, a, (byte) 3));
        }
        long currentTimeMillis = System.currentTimeMillis();
        udf udfVar = this.b;
        if (this.f == pwe.TYPE_THICK) {
            i = 24603;
        } else {
            i = 24602;
        }
        int i2 = i;
        short s = vweVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (udfVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (udfVar.b.get() != -1 && elapsedRealtime3 - udfVar.b.get() <= 1800000) {
                return;
            }
            udfVar.a.i(new qub(0, Arrays.asList(new um7(i2, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new jj2(udfVar, elapsedRealtime3, (byte) 11));
        }
    }
}
