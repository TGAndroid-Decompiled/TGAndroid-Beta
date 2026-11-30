package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
public final class x91 implements a96 {
    public final WeakReference a;
    public final w91 b = new w91(this);

    public x91(v91 v91Var) {
        this.a = new WeakReference(v91Var);
    }

    @Override
    public final void b(Runnable runnable, Executor executor) {
        this.b.b(runnable, executor);
    }

    @Override
    public final boolean cancel(boolean z) {
        v91 v91Var = (v91) this.a.get();
        boolean cancel = this.b.cancel(z);
        if (cancel && v91Var != null) {
            v91Var.a = null;
            v91Var.b = null;
            v91Var.c.k(null);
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
