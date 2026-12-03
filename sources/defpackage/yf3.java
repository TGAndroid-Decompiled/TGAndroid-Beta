package defpackage;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
public final class yf3 implements cg3 {
    public final byte a;
    public final bg3 b;
    public final Runnable c;
    public final long d;
    public final long e;
    public final TimeUnit f;

    public yf3(bg3 bg3Var, Runnable runnable, long j, long j2, TimeUnit timeUnit, byte b) {
        this.a = b;
        this.b = bg3Var;
        this.c = runnable;
        this.d = j;
        this.e = j2;
        this.f = timeUnit;
    }

    @Override
    public final ScheduledFuture a(vu2 vu2Var) {
        byte b = this.a;
        Runnable runnable = this.c;
        bg3 bg3Var = this.b;
        switch (b) {
            case 0:
                return bg3Var.b.scheduleAtFixedRate(new zf3(bg3Var, runnable, vu2Var, (byte) 0), this.d, this.e, this.f);
            default:
                return bg3Var.b.scheduleWithFixedDelay(new zf3(bg3Var, runnable, vu2Var, (byte) 2), this.d, this.e, this.f);
        }
    }
}
