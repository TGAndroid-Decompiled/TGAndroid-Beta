package defpackage;
public final class zn7 implements Runnable {
    public final byte a;
    public final kq7 b;
    public final long c;
    public final Runnable d;

    public zn7(kq7 kq7Var, long j, Runnable runnable, byte b) {
        this.a = b;
        this.b = kq7Var;
        this.c = j;
        this.d = runnable;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.d;
        long j = this.c;
        kq7 kq7Var = this.b;
        switch (b) {
            case 0:
                kq7Var.j3(0, j, true);
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            default:
                kq7Var.j3(0, j, true);
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
