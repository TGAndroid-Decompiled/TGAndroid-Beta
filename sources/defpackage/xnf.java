package defpackage;

import java.util.concurrent.Delayed;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
public final class xnf extends idf implements ScheduledFuture, vb6, Future {
    public final dnf c;
    public final ScheduledFuture d;

    public xnf(dnf dnfVar, ScheduledFuture scheduledFuture) {
        this.c = dnfVar;
        this.d = scheduledFuture;
    }

    @Override
    public final void b(Runnable runnable, Executor executor) {
        this.c.b(runnable, executor);
    }

    @Override
    public final boolean cancel(boolean z) {
        boolean cancel = this.c.cancel(z);
        if (cancel) {
            this.d.cancel(z);
        }
        return cancel;
    }

    @Override
    public final int compareTo(Delayed delayed) {
        return this.d.compareTo(delayed);
    }

    @Override
    public final Object get() {
        return this.c.get();
    }

    @Override
    public final long getDelay(TimeUnit timeUnit) {
        return this.d.getDelay(timeUnit);
    }

    @Override
    public final boolean isCancelled() {
        return this.c.a instanceof vmf;
    }

    @Override
    public final boolean isDone() {
        return this.c.isDone();
    }

    @Override
    public final Object get(long j, TimeUnit timeUnit) {
        return this.c.get(j, timeUnit);
    }
}
