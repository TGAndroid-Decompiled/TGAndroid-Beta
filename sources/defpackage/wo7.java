package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
public final class wo7 extends to7 implements ScheduledExecutorService {
    public final ScheduledExecutorService b;

    public wo7(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.b = scheduledExecutorService;
    }

    @Override
    public final void close() {
        a3.g(this);
    }

    @Override
    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        d5f d5fVar = new d5f(Executors.callable(runnable, null));
        return new uo7(d5fVar, this.b.schedule(d5fVar, j, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        vo7 vo7Var = new vo7(runnable);
        return new uo7(vo7Var, this.b.scheduleAtFixedRate(vo7Var, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        vo7 vo7Var = new vo7(runnable);
        return new uo7(vo7Var, this.b.scheduleWithFixedDelay(vo7Var, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        d5f d5fVar = new d5f(callable);
        return new uo7(d5fVar, this.b.schedule(d5fVar, j, timeUnit));
    }
}
