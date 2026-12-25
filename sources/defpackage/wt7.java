package defpackage;

import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.io.Closeable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
public abstract class wt7 implements Closeable, jg6 {
    public static final j5 e = new j5("MobileVisionBase", "");
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final aw6 b;
    public final CancellationTokenSource c;
    public final Executor d;

    public wt7(aw6 aw6Var, Executor executor) {
        this.b = aw6Var;
        CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        this.c = cancellationTokenSource;
        this.d = executor;
        ((AtomicInteger) aw6Var.b).incrementAndGet();
        aw6Var.a(executor, w2e.a, cancellationTokenSource.getToken()).addOnFailureListener(h5g.f);
    }

    @Override
    @r78(ag6.ON_DESTROY)
    public synchronized void close() {
        if (!this.a.getAndSet(true)) {
            this.c.cancel();
            this.b.t(this.d);
        }
    }

    public final synchronized Task d(t26 t26Var) {
        if (this.a.get()) {
            return Tasks.forException(new st7("This detector is already closed!", 14));
        } else if (t26Var.b >= 32 && t26Var.c >= 32) {
            return this.b.a(this.d, new f2b(this, t26Var), this.c.getToken());
        } else {
            return Tasks.forException(new st7("InputImage width and height should be at least 32!", 3));
        }
    }
}
