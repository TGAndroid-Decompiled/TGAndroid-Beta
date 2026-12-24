package defpackage;

import java.util.concurrent.ScheduledFuture;
public final class zv3 implements aw3 {
    public final ScheduledFuture a;

    public zv3(ScheduledFuture scheduledFuture) {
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
