package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
public final class wpf extends jpf implements ScheduledExecutorService {
    public final ScheduledExecutorService b;

    public wpf(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.b = scheduledExecutorService;
    }

    @Override
    public final void close() {
        a3.j(this);
    }

    @Override
    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        aqf aqfVar = new aqf(Executors.callable(runnable, null));
        return new lpf(aqfVar, this.b.schedule(aqfVar, j, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        vpf vpfVar = new vpf(runnable);
        return new lpf(vpfVar, this.b.scheduleAtFixedRate(vpfVar, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        vpf vpfVar = new vpf(runnable);
        return new lpf(vpfVar, this.b.scheduleWithFixedDelay(vpfVar, j, j2, timeUnit));
    }

    @Override
    public final ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        aqf aqfVar = new aqf(callable);
        return new lpf(aqfVar, this.b.schedule(aqfVar, j, timeUnit));
    }
}
