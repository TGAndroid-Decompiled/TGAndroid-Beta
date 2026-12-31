package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
public final class vy implements Runnable {
    public static Handler f;
    public final qhg e;
    public volatile int b = 1;
    public final AtomicBoolean c = new AtomicBoolean();
    public final AtomicBoolean d = new AtomicBoolean();
    public final hk7 a = new hk7(this, new gk7(this, (byte) 0));

    public vy(qhg qhgVar) {
        this.e = qhgVar;
    }

    public final void a() {
        qhg qhgVar = this.e;
        int i = 0;
        for (e55 e55Var : qhgVar.j) {
            if (e55Var.a(qhgVar)) {
                i++;
            }
        }
        try {
            qhgVar.i.tryAcquire(i, 5L, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            Log.i("GACSignInLoader", "Unexpected InterruptedException", e);
            Thread.currentThread().interrupt();
        }
    }

    public final void b(Object obj) {
        Handler handler;
        synchronized (vy.class) {
            handler = f;
            if (handler == null) {
                handler = new Handler(Looper.getMainLooper());
                f = handler;
            }
        }
        handler.post(new hzg(this, obj, false, (byte) 7));
    }

    @Override
    public final void run() {
        this.e.a();
    }
}
