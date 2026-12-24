package defpackage;
public final class x08 implements Runnable {
    public final byte a;
    public final y08 b;
    public final Throwable c;

    public x08(y08 y08Var, Throwable th, byte b) {
        this.a = b;
        this.b = y08Var;
        this.c = th;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Throwable th = this.c;
        y08 y08Var = this.b;
        switch (b) {
            case 0:
                y08Var.e = "failed: " + th.getMessage();
                return;
            default:
                y08Var.e = "benchmark failed: " + th.getMessage();
                return;
        }
    }
}
