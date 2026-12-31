package defpackage;

import android.os.SystemClock;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
public final class x26 implements v26 {
    public final bbi a;
    public final ibi b;
    public final Executor c;
    public final AtomicReference d;
    public final CancellationTokenSource e = new CancellationTokenSource();
    public final euh f;

    public x26(pjh pjhVar, bbi bbiVar, Executor executor) {
        this.a = bbiVar;
        this.c = executor;
        this.d = new AtomicReference(pjhVar);
        pjhVar.getClass();
        this.f = euh.TYPE_THICK;
        this.b = new ibi(xj7.c().b(), (byte) 0);
    }

    public static final vth i() {
        y6g y6gVar = new y6g((byte) 10);
        y6gVar.b = Float.valueOf(-1.0f);
        return new vth(y6gVar);
    }

    @Override
    public final sa4[] a() {
        return this.f == euh.TYPE_THICK ? b08.a : new sa4[]{b08.b};
    }

    @Override
    @cy7(m66.ON_DESTROY)
    public void close() {
        String a;
        pjh pjhVar = (pjh) this.d.getAndSet(null);
        if (pjhVar == null) {
            return;
        }
        this.e.cancel();
        pjhVar.t(this.c);
        sca scaVar = new sca((byte) 24, false);
        scaVar.d = this.f;
        ?? obj = new Object();
        obj.b = i();
        scaVar.e = new q1i(obj);
        yy yyVar = new yy(scaVar, 1);
        bbi bbiVar = this.a;
        Task task = bbiVar.e;
        if (task.isSuccessful()) {
            a = (String) task.getResult();
        } else {
            a = j66.c.a(bbiVar.g);
        }
        emg.a(1, new fe1(bbiVar, yyVar, suh.ON_DEVICE_LANGUAGE_IDENTIFICATION_CLOSE, a, (byte) 3));
    }

    public final Task d(String str) {
        boolean z;
        z6i.i(str, "Text can not be null");
        pjh pjhVar = (pjh) this.d.get();
        if (pjhVar != null) {
            z = true;
        } else {
            z = false;
        }
        z6i.j("LanguageIdentification has been closed", z);
        return pjhVar.a(this.c, new w0h(this, pjhVar, str, !((AtomicBoolean) pjhVar.c).get(), (byte) 1), this.e.getToken());
    }

    public final Task e(String str) {
        boolean z;
        z6i.i(str, "Text can not be null");
        pjh pjhVar = (pjh) this.d.get();
        if (pjhVar != null) {
            z = true;
        } else {
            z = false;
        }
        z6i.j("LanguageIdentification has been closed", z);
        return pjhVar.a(this.c, new w0h(this, pjhVar, str, !((AtomicBoolean) pjhVar.c).get(), (byte) 0), this.e.getToken());
    }

    public final void f(long j, boolean z, g1i g1iVar, q0i q0iVar, kuh kuhVar) {
        String a;
        int i;
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        bbi bbiVar = this.a;
        suh suhVar = suh.ON_DEVICE_LANGUAGE_IDENTIFICATION_DETECT;
        bbiVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        HashMap hashMap = bbiVar.i;
        if (hashMap.get(suhVar) == null || elapsedRealtime2 - ((Long) hashMap.get(suhVar)).longValue() > 30000) {
            hashMap.put(suhVar, Long.valueOf(elapsedRealtime2));
            ?? obj = new Object();
            obj.b = i();
            qqf qqfVar = new qqf((byte) 22);
            qqfVar.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            qqfVar.d = Boolean.valueOf(z);
            qqfVar.c = kuhVar;
            obj.a = new ssh(qqfVar);
            if (g1iVar != null) {
                obj.d = g1iVar;
            }
            if (q0iVar != null) {
                obj.c = q0iVar;
            }
            sca scaVar = new sca((byte) 24, false);
            scaVar.d = this.f;
            scaVar.e = new q1i(obj);
            yy yyVar = new yy(scaVar, 0);
            Task task = bbiVar.e;
            if (task.isSuccessful()) {
                a = (String) task.getResult();
            } else {
                a = j66.c.a(bbiVar.g);
            }
            emg.a(1, new fe1(bbiVar, yyVar, suhVar, a, (byte) 3));
        }
        long currentTimeMillis = System.currentTimeMillis();
        ibi ibiVar = this.b;
        if (this.f == euh.TYPE_THICK) {
            i = 24603;
        } else {
            i = 24602;
        }
        int i2 = i;
        short s = kuhVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (ibiVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (ibiVar.b.get() != -1 && elapsedRealtime3 - ibiVar.b.get() <= 1800000) {
                return;
            }
            ibiVar.a.i(new fre(0, Arrays.asList(new pj7(i2, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new hh2(ibiVar, elapsedRealtime3, (byte) 13));
        }
    }
}
