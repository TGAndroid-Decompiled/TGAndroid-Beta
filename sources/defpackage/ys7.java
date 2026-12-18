package defpackage;

import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.io.Closeable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
public abstract class ys7 implements Closeable, df6 {
    public static final pa5 e = new pa5("MobileVisionBase", "");
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final tu6 b;
    public final CancellationTokenSource c;
    public final Executor d;

    public ys7(tu6 tu6Var, Executor executor) {
        this.b = tu6Var;
        CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        this.c = cancellationTokenSource;
        this.d = executor;
        ((AtomicInteger) tu6Var.b).incrementAndGet();
        tu6Var.a(executor, r1e.a, cancellationTokenSource.getToken()).addOnFailureListener(e4g.f);
    }

    public final synchronized Task c(q16 q16Var) {
        if (this.a.get()) {
            return Tasks.forException(new us7("This detector is already closed!", 14));
        } else if (q16Var.b >= 32 && q16Var.c >= 32) {
            return this.b.a(this.d, new r1b(this, q16Var), this.c.getToken());
        } else {
            return Tasks.forException(new us7("InputImage width and height should be at least 32!", 3));
        }
    }

    @Override
    @z68(ue6.ON_DESTROY)
    public synchronized void close() {
        if (!this.a.getAndSet(true)) {
            this.c.cancel();
            this.b.t(this.d);
        }
    }
}
