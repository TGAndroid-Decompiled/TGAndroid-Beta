package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
public final class ytf implements q2e {
    public final WeakReference a;
    public final ksf b = new ksf(this);

    public ytf(xmf xmfVar) {
        this.a = new WeakReference(xmfVar);
    }

    @Override
    public final void c(Runnable runnable, Executor executor) {
        this.b.c(runnable, executor);
    }

    @Override
    public final boolean cancel(boolean z) {
        xmf xmfVar = (xmf) this.a.get();
        boolean cancel = this.b.cancel(z);
        if (cancel && xmfVar != null) {
            xmfVar.a = null;
            xmfVar.b = null;
            xmfVar.c.i(null);
            return true;
        }
        return cancel;
    }

    @Override
    public final Object get() {
        return this.b.get();
    }

    @Override
    public final boolean isCancelled() {
        return this.b.a instanceof y8e;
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
