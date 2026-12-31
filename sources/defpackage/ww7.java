package defpackage;
public final class ww7 implements Runnable {
    public final byte a;
    public final yw7 b;
    public final Throwable c;

    public ww7(yw7 yw7Var, Throwable th, byte b) {
        this.a = b;
        this.b = yw7Var;
        this.c = th;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Throwable th = this.c;
        yw7 yw7Var = this.b;
        switch (b) {
            case 0:
                yw7Var.e = "failed: " + th.getMessage();
                return;
            default:
                yw7Var.e = "benchmark failed: " + th.getMessage();
                return;
        }
    }
}
