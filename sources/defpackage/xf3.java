package defpackage;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
public final class xf3 implements bg3 {
    public final byte a;
    public final ag3 b;
    public final Runnable c;
    public final long d;
    public final long e;
    public final TimeUnit f;

    public xf3(ag3 ag3Var, Runnable runnable, long j, long j2, TimeUnit timeUnit, byte b) {
        this.a = b;
        this.b = ag3Var;
        this.c = runnable;
        this.d = j;
        this.e = j2;
        this.f = timeUnit;
    }

    @Override
    public final ScheduledFuture a(p35 p35Var) {
        byte b = this.a;
        Runnable runnable = this.c;
        ag3 ag3Var = this.b;
        switch (b) {
            case 0:
                return ag3Var.b.scheduleAtFixedRate(new yf3(ag3Var, runnable, p35Var, (byte) 0), this.d, this.e, this.f);
            default:
                return ag3Var.b.scheduleWithFixedDelay(new yf3(ag3Var, runnable, p35Var, (byte) 2), this.d, this.e, this.f);
        }
    }
}
