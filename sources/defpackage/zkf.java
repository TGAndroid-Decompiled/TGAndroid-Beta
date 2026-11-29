package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
public final class zkf extends mkf implements ScheduledExecutorService {
    public final ScheduledExecutorService b;

    public zkf(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.b = scheduledExecutorService;
    }

    @Override
    public final void close() {
        a3.j(this);
    }

    @Override
    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        dlf dlfVar = new dlf(Executors.callable(runnable, null));
        return new okf(dlfVar, this.b.schedule(dlfVar, j, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        ykf ykfVar = new ykf(runnable);
        return new okf(ykfVar, this.b.scheduleAtFixedRate(ykfVar, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        ykf ykfVar = new ykf(runnable);
        return new okf(ykfVar, this.b.scheduleWithFixedDelay(ykfVar, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        dlf dlfVar = new dlf(callable);
        return new okf(dlfVar, this.b.schedule(dlfVar, j, timeUnit));
    }
}
