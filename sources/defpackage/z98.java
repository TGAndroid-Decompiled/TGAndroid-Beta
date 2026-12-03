package defpackage;
public final class z98 implements Runnable {
    public final byte a;
    public final Runnable b;
    public final long c;

    public z98(Runnable runnable, long j, byte b) {
        this.a = b;
        this.b = runnable;
        this.c = j;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                Runnable runnable = this.b;
                pl.r(runnable);
                pl.f3(runnable, Math.max(0L, 32 - (System.currentTimeMillis() - this.c)));
                return;
            case 1:
                Runnable runnable2 = this.b;
                pl.r(runnable2);
                pl.f3(runnable2, Math.max(0L, 32 - (System.currentTimeMillis() - this.c)));
                return;
            default:
                Runnable runnable3 = this.b;
                pl.r(runnable3);
                pl.f3(runnable3, Math.max(0L, 32 - (System.currentTimeMillis() - this.c)));
                return;
        }
    }
}
