package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
public final class zc1 implements dl6 {
    public final WeakReference a;
    public final yc1 b = new yc1(this);

    public zc1(xc1 xc1Var) {
        this.a = new WeakReference(xc1Var);
    }

    @Override
    public final void b(Runnable runnable, Executor executor) {
        this.b.b(runnable, executor);
    }

    @Override
    public final boolean cancel(boolean z) {
        xc1 xc1Var = (xc1) this.a.get();
        boolean cancel = this.b.cancel(z);
        if (cancel && xc1Var != null) {
            xc1Var.a = null;
            xc1Var.b = null;
            xc1Var.c.k(null);
        }
        return cancel;
    }

    @Override
    public final Object get() {
        return this.b.get();
    }

    @Override
    public final boolean isCancelled() {
        return this.b.a instanceof u3;
    }

    @Override
    public final boolean isDone() {
        return this.b.isDone();
    }

    public final String toString() {
        return this.b.toString();
    }

    @Override
    public final Object get(long j, TimeUnit timeUnit) {
        return this.b.get(j, timeUnit);
    }
}
