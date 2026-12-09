package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
public final class y74 extends x74 implements fg3 {
    public final Executor c;

    public y74(Executor executor) {
        this.c = executor;
        if (executor instanceof ScheduledThreadPoolExecutor) {
            ((ScheduledThreadPoolExecutor) executor).setRemoveOnCancelPolicy(true);
        }
    }

    @Override
    public final or3 a(long j, b1c b1cVar, tz2 tz2Var) {
        ScheduledExecutorService scheduledExecutorService;
        Executor executor = this.c;
        ScheduledFuture<?> scheduledFuture = null;
        if (executor instanceof ScheduledExecutorService) {
            scheduledExecutorService = (ScheduledExecutorService) executor;
        } else {
            scheduledExecutorService = null;
        }
        if (scheduledExecutorService != null) {
            try {
                scheduledFuture = scheduledExecutorService.schedule(b1cVar, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                v06 v06Var = (v06) tz2Var.get(dl5.c);
                if (v06Var != null) {
                    v06Var.cancel(cancellationException);
                }
            }
        }
        if (scheduledFuture != null) {
            return new nr3(scheduledFuture);
        }
        return kd3.w.a(j, b1cVar, tz2Var);
    }

    @Override
    public final void b(long j, gc1 gc1Var) {
        ScheduledExecutorService scheduledExecutorService;
        Executor executor = this.c;
        ScheduledFuture<?> scheduledFuture = null;
        if (executor instanceof ScheduledExecutorService) {
            scheduledExecutorService = (ScheduledExecutorService) executor;
        } else {
            scheduledExecutorService = null;
        }
        if (scheduledExecutorService != null) {
            qzd qzdVar = new qzd(this, gc1Var, (byte) 8);
            tz2 tz2Var = gc1Var.e;
            try {
                scheduledFuture = scheduledExecutorService.schedule(qzdVar, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                v06 v06Var = (v06) tz2Var.get(dl5.c);
                if (v06Var != null) {
                    v06Var.cancel(cancellationException);
                }
            }
        }
        if (scheduledFuture != null) {
            gc1Var.v(new bc1(scheduledFuture, (byte) 0));
        } else {
            kd3.w.b(j, gc1Var);
        }
    }

    @Override
    public final void c(tz2 tz2Var, Runnable runnable) {
        try {
            this.c.execute(runnable);
        } catch (RejectedExecutionException e) {
            CancellationException cancellationException = new CancellationException("The task was rejected");
            cancellationException.initCause(e);
            v06 v06Var = (v06) tz2Var.get(dl5.c);
            if (v06Var != null) {
                v06Var.cancel(cancellationException);
            }
            af3 af3Var = lr3.a;
            ae3.c.c(tz2Var, runnable);
        }
    }

    @Override
    public final void close() {
        ExecutorService executorService;
        Executor executor = this.c;
        if (executor instanceof ExecutorService) {
            executorService = (ExecutorService) executor;
        } else {
            executorService = null;
        }
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof y74) && ((y74) obj).c == this.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return System.identityHashCode(this.c);
    }

    @Override
    public final String toString() {
        return this.c.toString();
    }
}
