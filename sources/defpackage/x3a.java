package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
public final class x3a implements Runnable {
    public final ulc[] a;
    public final CountDownLatch b;
    public final AtomicBoolean c;
    public final yvc d;
    public final z40 e;
    public final Handler f;

    public x3a(ulc[] ulcVarArr, CountDownLatch countDownLatch, AtomicBoolean atomicBoolean, yvc yvcVar, z40 z40Var, Handler handler) {
        this.a = ulcVarArr;
        this.b = countDownLatch;
        this.c = atomicBoolean;
        this.d = yvcVar;
        this.e = z40Var;
        this.f = handler;
    }

    @Override
    public final void run() {
        ulc[] ulcVarArr = this.a;
        int i = 0;
        if (ulcVarArr[0] != null) {
            CountDownLatch countDownLatch = this.b;
            if (countDownLatch.getCount() != 0) {
                if (this.c.get()) {
                    ulcVarArr[0].b();
                    countDownLatch.countDown();
                    return;
                }
                ulc ulcVar = ulcVarArr[0];
                ulcVar.getClass();
                if (Looper.myLooper() == ulcVar.k) {
                    sf3 sf3Var = ulcVar.o;
                    z40 z40Var = this.e;
                    if (sf3Var != null) {
                        i = sf3Var.b(z40Var);
                    }
                    if (i == 2) {
                        this.d.a(Float.valueOf(z40Var.a / 100.0f));
                    }
                    this.f.postDelayed(this, 250L);
                    return;
                }
                wzb.b("Transformer is accessed on the wrong thread.");
            }
        }
    }
}
