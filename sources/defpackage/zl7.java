package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
public final class zl7 extends wl7 implements ScheduledExecutorService {
    public final ScheduledExecutorService b;

    public zl7(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.b = scheduledExecutorService;
    }

    @Override
    public final void close() {
        a3.g(this);
    }

    @Override
    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        aec aecVar = new aec(Executors.callable(runnable, null));
        return new xl7(aecVar, this.b.schedule(aecVar, j, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        yl7 yl7Var = new yl7(runnable);
        return new xl7(yl7Var, this.b.scheduleAtFixedRate(yl7Var, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        yl7 yl7Var = new yl7(runnable);
        return new xl7(yl7Var, this.b.scheduleWithFixedDelay(yl7Var, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        aec aecVar = new aec(callable);
        return new xl7(aecVar, this.b.schedule(aecVar, j, timeUnit));
    }
}
