package defpackage;
public final class vy9 implements Runnable {
    public final byte a;
    public final iz9 b;
    public final Exception c;

    public vy9(iz9 iz9Var, Exception exc, byte b) {
        this.a = b;
        this.b = iz9Var;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        iz9 iz9Var = this.b;
        switch (b) {
            case 0:
                iz9Var.l(exc);
                return;
            case 1:
                iz9Var.l(exc);
                return;
            case 2:
                iz9Var.l(exc);
                return;
            default:
                iz9Var.l(exc);
                return;
        }
    }
}
