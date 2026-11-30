package defpackage;

import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.io.Closeable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
public abstract class wh7 implements Closeable, j46 {
    public static final j5 e = new j5("MobileVisionBase", "", (byte) 2);
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final vj6 b;
    public final CancellationTokenSource c;
    public final Executor d;

    public wh7(vj6 vj6Var, Executor executor) {
        this.b = vj6Var;
        CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        this.c = cancellationTokenSource;
        this.d = executor;
        vj6Var.b.incrementAndGet();
        vj6Var.a(executor, cjd.a, cancellationTokenSource.getToken()).addOnFailureListener(w9f.f);
    }

    public final synchronized Task c(ir5 ir5Var) {
        if (this.a.get()) {
            return Tasks.forException(new sh7("This detector is already closed!", 14));
        } else if (ir5Var.b >= 32 && ir5Var.c >= 32) {
            return this.b.a(this.d, new xma(this, ir5Var), this.c.getToken());
        } else {
            return Tasks.forException(new sh7("InputImage width and height should be at least 32!", 3));
        }
    }

    @Override
    @zt7(a46.ON_DESTROY)
    public synchronized void close() {
        if (!this.a.getAndSet(true)) {
            this.c.cancel();
            this.b.d(this.d);
        }
    }
}
