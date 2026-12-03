package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
public final class wa1 implements wb6 {
    public final WeakReference a;
    public final va1 b = new va1(this);

    public wa1(ua1 ua1Var) {
        this.a = new WeakReference(ua1Var);
    }

    @Override
    public final void b(Runnable runnable, Executor executor) {
        this.b.b(runnable, executor);
    }

    @Override
    public final boolean cancel(boolean z) {
        ua1 ua1Var = (ua1) this.a.get();
        boolean cancel = this.b.cancel(z);
        if (cancel && ua1Var != null) {
            ua1Var.a = null;
            ua1Var.b = null;
            ua1Var.c.k(null);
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
