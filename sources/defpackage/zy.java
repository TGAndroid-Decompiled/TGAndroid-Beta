package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
public final class zy implements Runnable {
    public static Handler f;
    public final h6g e;
    public volatile int b = 1;
    public final AtomicBoolean c = new AtomicBoolean();
    public final AtomicBoolean d = new AtomicBoolean();
    public final in7 a = new in7(this, new hn7(this, (byte) 0));

    public zy(h6g h6gVar) {
        this.e = h6gVar;
    }

    public final void a() {
        h6g h6gVar = this.e;
        int i = 0;
        for (y75 y75Var : h6gVar.j) {
            if (y75Var.a(h6gVar)) {
                i++;
            }
        }
        try {
            h6gVar.i.tryAcquire(i, 5L, TimeUnit.SECONDS);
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
        handler.post(new zng(this, obj, false, (byte) 7));
    }

    @Override
    public final void run() {
        this.e.a();
    }
}
