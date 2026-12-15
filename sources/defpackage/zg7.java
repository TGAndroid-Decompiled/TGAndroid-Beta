package defpackage;
public final class zg7 implements Runnable {
    public final byte a;
    public final ij7 b;
    public final long c;
    public final Runnable d;

    public zg7(ij7 ij7Var, long j, Runnable runnable, byte b) {
        this.a = b;
        this.b = ij7Var;
        this.c = j;
        this.d = runnable;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.d;
        long j = this.c;
        ij7 ij7Var = this.b;
        switch (b) {
            case 0:
                ij7Var.e3(0, j, true);
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            default:
                ij7Var.e3(0, j, true);
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
