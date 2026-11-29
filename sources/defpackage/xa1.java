package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
public final class xa1 implements v96 {
    public final WeakReference a;
    public final wa1 b = new wa1(this);

    public xa1(va1 va1Var) {
        this.a = new WeakReference(va1Var);
    }

    @Override
    public final void b(Runnable runnable, Executor executor) {
        this.b.b(runnable, executor);
    }

    @Override
    public final boolean cancel(boolean z) {
        va1 va1Var = (va1) this.a.get();
        boolean cancel = this.b.cancel(z);
        if (cancel && va1Var != null) {
            va1Var.a = null;
            va1Var.b = null;
            va1Var.c.k(null);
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
