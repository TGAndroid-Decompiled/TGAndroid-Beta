package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
public final class xc1 implements bl6 {
    public final WeakReference a;
    public final wc1 b = new wc1(this);

    public xc1(vc1 vc1Var) {
        this.a = new WeakReference(vc1Var);
    }

    @Override
    public final void b(Runnable runnable, Executor executor) {
        this.b.b(runnable, executor);
    }

    @Override
    public final boolean cancel(boolean z) {
        vc1 vc1Var = (vc1) this.a.get();
        boolean cancel = this.b.cancel(z);
        if (cancel && vc1Var != null) {
            vc1Var.a = null;
            vc1Var.b = null;
            vc1Var.c.k(null);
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
