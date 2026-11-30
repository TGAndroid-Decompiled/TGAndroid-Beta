package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
public final class y54 extends x54 implements ee3 {
    public final Executor c;

    public y54(Executor executor) {
        this.c = executor;
        if (executor instanceof ScheduledThreadPoolExecutor) {
            ((ScheduledThreadPoolExecutor) executor).setRemoveOnCancelPolicy(true);
        }
    }

    @Override
    public final op3 a(long j, dvb dvbVar, vx2 vx2Var) {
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
                scheduledFuture = scheduledExecutorService.schedule(dvbVar, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                fw5 fw5Var = (fw5) vx2Var.get(og5.c);
                if (fw5Var != null) {
                    fw5Var.cancel(cancellationException);
                }
            }
        }
        if (scheduledFuture != null) {
            return new np3(scheduledFuture);
        }
        return jb3.w.a(j, dvbVar, vx2Var);
    }

    @Override
    public final void b(long j, xa1 xa1Var) {
        ScheduledExecutorService scheduledExecutorService;
        Executor executor = this.c;
        ScheduledFuture<?> scheduledFuture = null;
        if (executor instanceof ScheduledExecutorService) {
            scheduledExecutorService = (ScheduledExecutorService) executor;
        } else {
            scheduledExecutorService = null;
        }
        if (scheduledExecutorService != null) {
            ftd ftdVar = new ftd(this, xa1Var, (byte) 8);
            vx2 vx2Var = xa1Var.e;
            try {
                scheduledFuture = scheduledExecutorService.schedule(ftdVar, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                fw5 fw5Var = (fw5) vx2Var.get(og5.c);
                if (fw5Var != null) {
                    fw5Var.cancel(cancellationException);
                }
            }
        }
        if (scheduledFuture != null) {
            xa1Var.v(new sa1(scheduledFuture, (byte) 0));
        } else {
            jb3.w.b(j, xa1Var);
        }
    }

    @Override
    public final void c(vx2 vx2Var, Runnable runnable) {
        try {
            this.c.execute(runnable);
        } catch (RejectedExecutionException e) {
            CancellationException cancellationException = new CancellationException("The task was rejected");
            cancellationException.initCause(e);
            fw5 fw5Var = (fw5) vx2Var.get(og5.c);
            if (fw5Var != null) {
                fw5Var.cancel(cancellationException);
            }
            zc3 zc3Var = lp3.a;
            zb3.c.c(vx2Var, runnable);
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
        if ((obj instanceof y54) && ((y54) obj).c == this.c) {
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
