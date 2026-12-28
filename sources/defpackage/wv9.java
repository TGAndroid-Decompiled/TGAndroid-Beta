package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
public final class wv9 implements Runnable {
    public final eye[] a;
    public final CountDownLatch b;
    public final AtomicBoolean c;
    public final d8f d;
    public final i50 e;
    public final Handler f;

    public wv9(eye[] eyeVarArr, CountDownLatch countDownLatch, AtomicBoolean atomicBoolean, d8f d8fVar, i50 i50Var, Handler handler) {
        this.a = eyeVarArr;
        this.b = countDownLatch;
        this.c = atomicBoolean;
        this.d = d8fVar;
        this.e = i50Var;
        this.f = handler;
    }

    @Override
    public final void run() {
        eye[] eyeVarArr = this.a;
        int i = 0;
        if (eyeVarArr[0] != null) {
            CountDownLatch countDownLatch = this.b;
            if (countDownLatch.getCount() != 0) {
                if (this.c.get()) {
                    eyeVarArr[0].b();
                    countDownLatch.countDown();
                    return;
                }
                eye eyeVar = eyeVarArr[0];
                eyeVar.getClass();
                if (Looper.myLooper() == eyeVar.k) {
                    rd3 rd3Var = eyeVar.o;
                    i50 i50Var = this.e;
                    if (rd3Var != null) {
                        i = rd3Var.b(i50Var);
                    }
                    if (i == 2) {
                        this.d.a(Float.valueOf(i50Var.a / 100.0f));
                    }
                    this.f.postDelayed(this, 250L);
                    return;
                }
                vce.b("Transformer is accessed on the wrong thread.");
            }
        }
    }
}
