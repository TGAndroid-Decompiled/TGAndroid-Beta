package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
public final class yu7 extends vu7 implements ScheduledExecutorService {
    public final ScheduledExecutorService b;

    public yu7(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.b = scheduledExecutorService;
    }

    @Override
    public final void close() {
        a3.g(this);
    }

    @Override
    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        orc orcVar = new orc(Executors.callable(runnable, null));
        return new wu7(orcVar, this.b.schedule(orcVar, j, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        xu7 xu7Var = new xu7(runnable);
        return new wu7(xu7Var, this.b.scheduleAtFixedRate(xu7Var, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        xu7 xu7Var = new xu7(runnable);
        return new wu7(xu7Var, this.b.scheduleWithFixedDelay(xu7Var, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        orc orcVar = new orc(callable);
        return new wu7(orcVar, this.b.schedule(orcVar, j, timeUnit));
    }
}
