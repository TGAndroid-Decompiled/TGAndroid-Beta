package defpackage;

import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.io.Closeable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
public abstract class zi7 implements Closeable, m56 {
    public static final j5 e = new j5("MobileVisionBase", "", (byte) 2);
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final zk6 b;
    public final CancellationTokenSource c;
    public final Executor d;

    public zi7(zk6 zk6Var, Executor executor) {
        this.b = zk6Var;
        CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        this.c = cancellationTokenSource;
        this.d = executor;
        zk6Var.b.incrementAndGet();
        zk6Var.a(executor, ukd.a, cancellationTokenSource.getToken()).addOnFailureListener(obf.f);
    }

    public final synchronized Task c(ms5 ms5Var) {
        if (this.a.get()) {
            return Tasks.forException(new vi7("This detector is already closed!", 14));
        } else if (ms5Var.b >= 32 && ms5Var.c >= 32) {
            return this.b.a(this.d, new eoa(this, ms5Var), this.c.getToken());
        } else {
            return Tasks.forException(new vi7("InputImage width and height should be at least 32!", 3));
        }
    }

    @Override
    @hv7(d56.ON_DESTROY)
    public synchronized void close() {
        if (!this.a.getAndSet(true)) {
            this.c.cancel();
            this.b.d(this.d);
        }
    }
}
