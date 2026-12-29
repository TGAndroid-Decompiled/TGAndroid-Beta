package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
public final class zy implements Runnable {
    public static Handler f;
    public final bag e;
    public volatile int b = 1;
    public final AtomicBoolean c = new AtomicBoolean();
    public final AtomicBoolean d = new AtomicBoolean();
    public final no7 a = new no7(this, new mo7(this, (byte) 0));

    public zy(bag bagVar) {
        this.e = bagVar;
    }

    public final void a() {
        bag bagVar = this.e;
        int i = 0;
        for (z75 z75Var : bagVar.j) {
            if (z75Var.a(bagVar)) {
                i++;
            }
        }
        try {
            bagVar.i.tryAcquire(i, 5L, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            Log.i("GACSignInLoader", "Unexpected InterruptedException", e);
            Thread.currentThread().interrupt();
        }
    }

    public final void b(Object obj) {
        Handler handler;
        synchronized (zy.class) {
            handler = f;
            if (handler == null) {
                handler = new Handler(Looper.getMainLooper());
                f = handler;
            }
        }
        handler.post(new trg(this, obj, false, (byte) 7));
    }

    @Override
    public final void run() {
        this.e.a();
    }
}
