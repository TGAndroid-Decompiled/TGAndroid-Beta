package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
public final class xwd implements ixd {
    public static final l56 b = new l56(xwd.class, (byte) 3);
    public final Object a;

    public xwd(Object obj) {
        this.a = obj;
    }

    @Override
    public final void c(Runnable runnable, Executor executor) {
        if (executor != null) {
            try {
                executor.execute(runnable);
                return;
            } catch (Exception e) {
                b.c().logp(Level.SEVERE, "com.google.common.util.concurrent.ImmediateFuture", "addListener", nf4.r("RuntimeException while executing runnable ", runnable.toString(), " with executor ", String.valueOf(executor)), (Throwable) e);
                return;
            }
        }
        u5d.j("Executor was null.");
    }

    @Override
    public final boolean cancel(boolean z) {
        return false;
    }

    @Override
    public final Object get(long j, TimeUnit timeUnit) {
        timeUnit.getClass();
        return this.a;
    }

    @Override
    public final boolean isCancelled() {
        return false;
    }

    @Override
    public final boolean isDone() {
        return true;
    }

    public final String toString() {
        String obj = super.toString();
        String obj2 = this.a.toString();
        return obj + "[status=SUCCESS, result=[" + obj2 + "]]";
    }

    @Override
    public final Object get() {
        return this.a;
    }
}
