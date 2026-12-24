package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
public final class xo7 extends uo7 implements ScheduledExecutorService {
    public final ScheduledExecutorService b;

    public xo7(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.b = scheduledExecutorService;
    }

    @Override
    public final void close() {
        a3.g(this);
    }

    @Override
    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        ijc ijcVar = new ijc(Executors.callable(runnable, null));
        return new vo7(ijcVar, this.b.schedule(ijcVar, j, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        wo7 wo7Var = new wo7(runnable);
        return new vo7(wo7Var, this.b.scheduleAtFixedRate(wo7Var, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        wo7 wo7Var = new wo7(runnable);
        return new vo7(wo7Var, this.b.scheduleWithFixedDelay(wo7Var, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        ijc ijcVar = new ijc(callable);
        return new vo7(ijcVar, this.b.schedule(ijcVar, j, timeUnit));
    }
}
