package defpackage;
public final class zh7 implements Runnable {
    public final byte a;
    public final mk7 b;
    public final long c;
    public final Runnable d;

    public zh7(mk7 mk7Var, long j, Runnable runnable, byte b) {
        this.a = b;
        this.b = mk7Var;
        this.c = j;
        this.d = runnable;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.d;
        long j = this.c;
        mk7 mk7Var = this.b;
        switch (b) {
            case 0:
                mk7Var.h3(0, j, true);
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            default:
                mk7Var.h3(0, j, true);
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
