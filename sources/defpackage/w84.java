package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
public final class w84 extends v84 implements hh3 {
    public final Executor c;

    public w84(Executor executor) {
        this.c = executor;
        if (executor instanceof ScheduledThreadPoolExecutor) {
            ((ScheduledThreadPoolExecutor) executor).setRemoveOnCancelPolicy(true);
        }
    }

    @Override
    public final us3 a(long j, uqe uqeVar, jz2 jz2Var) {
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
                scheduledFuture = scheduledExecutorService.schedule(uqeVar, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                i26 i26Var = (i26) jz2Var.get(lo7.b);
                if (i26Var != null) {
                    i26Var.cancel(cancellationException);
                }
            }
        }
        if (scheduledFuture != null) {
            return new ts3(scheduledFuture);
        }
        return qd3.w.a(j, uqeVar, jz2Var);
    }

    @Override
    public final void b(long j, mc1 mc1Var) {
        ScheduledExecutorService scheduledExecutorService;
        Executor executor = this.c;
        ScheduledFuture<?> scheduledFuture = null;
        if (executor instanceof ScheduledExecutorService) {
            scheduledExecutorService = (ScheduledExecutorService) executor;
        } else {
            scheduledExecutorService = null;
        }
        if (scheduledExecutorService != null) {
            trg trgVar = new trg(this, mc1Var, (byte) 8);
            jz2 jz2Var = mc1Var.e;
            try {
                scheduledFuture = scheduledExecutorService.schedule(trgVar, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                i26 i26Var = (i26) jz2Var.get(lo7.b);
                if (i26Var != null) {
                    i26Var.cancel(cancellationException);
                }
            }
        }
        if (scheduledFuture != null) {
            mc1Var.v(new hc1(scheduledFuture, (byte) 0));
        } else {
            qd3.w.b(j, mc1Var);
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

    @Override
    public final void d(jz2 jz2Var, Runnable runnable) {
        try {
            this.c.execute(runnable);
        } catch (RejectedExecutionException e) {
            CancellationException cancellationException = new CancellationException("The task was rejected");
            cancellationException.initCause(e);
            i26 i26Var = (i26) jz2Var.get(lo7.b);
            if (i26Var != null) {
                i26Var.cancel(cancellationException);
            }
            kf3 kf3Var = rs3.a;
            ie3.c.d(jz2Var, runnable);
        }
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof w84) && ((w84) obj).c == this.c) {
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
