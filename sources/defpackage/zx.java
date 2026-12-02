package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
public final class zx implements Runnable {
    public static Handler f;
    public final ffd e;
    public volatile int b = 1;
    public final AtomicBoolean c = new AtomicBoolean();
    public final AtomicBoolean d = new AtomicBoolean();
    public final zk7 a = new zk7(this, new yk7(this, (byte) 0));

    public zx(ffd ffdVar) {
        this.e = ffdVar;
    }

    public final void a() {
        ffd ffdVar = this.e;
        int i = 0;
        for (w35 w35Var : ffdVar.j) {
            if (w35Var.a(ffdVar)) {
                i++;
            }
        }
        try {
            ffdVar.i.tryAcquire(i, 5L, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            Log.i("GACSignInLoader", "Unexpected InterruptedException", e);
            Thread.currentThread().interrupt();
        }
    }

    public final void b(Object obj) {
        Handler handler;
        synchronized (zx.class) {
            handler = f;
            if (handler == null) {
                handler = new Handler(Looper.getMainLooper());
                f = handler;
            }
        }
        handler.post(new dxd((Object) this, obj, false, (byte) 7));
    }

    @Override
    public final void run() {
        this.e.a();
    }
}
