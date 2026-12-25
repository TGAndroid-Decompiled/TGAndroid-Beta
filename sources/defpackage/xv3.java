package defpackage;

import java.util.concurrent.ScheduledFuture;
public final class xv3 implements yv3 {
    public final ScheduledFuture a;

    public xv3(ScheduledFuture scheduledFuture) {
        this.a = scheduledFuture;
    }

    @Override
    public final void dispose() {
        this.a.cancel(false);
    }

    public final String toString() {
        return "DisposableFutureHandle[" + this.a + ']';
    }
}
