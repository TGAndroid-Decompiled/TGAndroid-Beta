package defpackage;

import java.util.concurrent.Delayed;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
public final class xf3 extends d4 implements ScheduledFuture {
    public final ScheduledFuture n;

    public xf3(wf3 wf3Var) {
        this.n = wf3Var.a(new b93(this));
    }

    @Override
    public final int compareTo(Delayed delayed) {
        return this.n.compareTo(delayed);
    }

    @Override
    public final void d() {
        boolean z;
        ScheduledFuture scheduledFuture = this.n;
        Object obj = this.a;
        if ((obj instanceof v3) && ((v3) obj).a) {
            z = true;
        } else {
            z = false;
        }
        scheduledFuture.cancel(z);
    }

    @Override
    public final long getDelay(TimeUnit timeUnit) {
        return this.n.getDelay(timeUnit);
    }
}
