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
public final class x46 implements v46 {
    public final hbf a;
    public final obf b;
    public final Executor c;
    public final AtomicReference d;
    public final CancellationTokenSource e = new CancellationTokenSource();
    public final iue f;

    public x46(sje sjeVar, hbf hbfVar, Executor executor) {
        this.a = hbfVar;
        this.c = executor;
        this.d = new AtomicReference(sjeVar);
        sjeVar.getClass();
        this.f = iue.TYPE_THICK;
        this.b = new obf(zl7.c().b(), (byte) 0);
    }

    public static final zte e() {
        ?? obj = new Object();
        obj.a = Float.valueOf(-1.0f);
        return new zte(obj);
    }

    @Override
    public final hb4[] a() {
        return this.f == iue.TYPE_THICK ? g18.a : new hb4[]{g18.b};
    }

    public final Task c(final String str) {
        boolean z;
        f5f.i(str, "Text can not be null");
        final sje sjeVar = (sje) this.d.get();
        if (sjeVar != null) {
            z = true;
        } else {
            z = false;
        }
        f5f.j("LanguageIdentification has been closed", z);
        final boolean z2 = !((AtomicBoolean) sjeVar.c).get();
        return sjeVar.a(this.c, new Callable() {
            @Override
            public final Object call() {
                x46 x46Var = x46.this;
                sje sjeVar2 = sjeVar;
                String str2 = str;
                boolean z3 = z2;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    String h = sjeVar2.h(str2.substring(0, Math.min(str2.length(), 200)));
                    r6d r6dVar = new r6d((byte) 12);
                    c26 c26Var = new c26((byte) 2);
                    c26Var.b = h;
                    r6dVar.b = new rze(c26Var);
                    x46Var.d(elapsedRealtime, z3, new u0f(r6dVar), oue.NO_ERROR);
                    return h;
                } catch (RuntimeException e) {
                    x46Var.d(elapsedRealtime, z3, null, oue.UNKNOWN_ERROR);
                    throw e;
                }
            }
        }, this.e.getToken());
    }

    @Override
    @kz7(p86.ON_DESTROY)
    public void close() {
        String a;
        sje sjeVar = (sje) this.d.getAndSet(null);
        if (sjeVar == null) {
            return;
        }
        this.e.cancel();
        sjeVar.g(this.c);
        ?? obj = new Object();
        obj.c = this.f;
        r0e r0eVar = new r0e((byte) 8);
        r0eVar.c = e();
        obj.d = new u1f(r0eVar);
        ny nyVar = new ny((k7d) obj, 1);
        hbf hbfVar = this.a;
        Task task = hbfVar.e;
        if (task.isSuccessful()) {
            a = (String) task.getResult();
        } else {
            a = m86.c.a(hbfVar.g);
        }
        gwb.c(1, new ne1(hbfVar, nyVar, wue.ON_DEVICE_LANGUAGE_IDENTIFICATION_CLOSE, a, (byte) 3));
    }

    public final void d(long j, boolean z, u0f u0fVar, oue oueVar) {
        String a;
        int i;
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        hbf hbfVar = this.a;
        wue wueVar = wue.ON_DEVICE_LANGUAGE_IDENTIFICATION_DETECT;
        hbfVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        HashMap hashMap = hbfVar.i;
        if (hashMap.get(wueVar) == null || elapsedRealtime2 - ((Long) hashMap.get(wueVar)).longValue() > 30000) {
            hashMap.put(wueVar, Long.valueOf(elapsedRealtime2));
            r0e r0eVar = new r0e((byte) 8);
            r0eVar.c = e();
            r0e r0eVar2 = new r0e((byte) 7);
            r0eVar2.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            r0eVar2.d = Boolean.valueOf(z);
            r0eVar2.c = oueVar;
            r0eVar.b = new wse(r0eVar2);
            if (u0fVar != null) {
                r0eVar.d = u0fVar;
            }
            ?? obj = new Object();
            obj.c = this.f;
            obj.d = new u1f(r0eVar);
            ny nyVar = new ny((k7d) obj, 0);
            Task task = hbfVar.e;
            if (task.isSuccessful()) {
                a = (String) task.getResult();
            } else {
                a = m86.c.a(hbfVar.g);
            }
            gwb.c(1, new ne1(hbfVar, nyVar, wueVar, a, (byte) 3));
        }
        long currentTimeMillis = System.currentTimeMillis();
        obf obfVar = this.b;
        if (this.f == iue.TYPE_THICK) {
            i = 24603;
        } else {
            i = 24602;
        }
        int i2 = i;
        short s = oueVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (obfVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (obfVar.b.get() != -1 && elapsedRealtime3 - obfVar.b.get() <= 1800000) {
                return;
            }
            obfVar.a.i(new rsb(0, Arrays.asList(new rl7(i2, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new xi2(obfVar, elapsedRealtime3, (byte) 10));
        }
    }
}
