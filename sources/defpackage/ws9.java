package defpackage;
public final class ws9 implements Runnable {
    public final byte a;
    public final kt9 b;
    public final Exception c;

    public ws9(kt9 kt9Var, Exception exc, byte b) {
        this.a = b;
        this.b = kt9Var;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        kt9 kt9Var = this.b;
        switch (b) {
            case 0:
                kt9Var.l(exc);
                return;
            case 1:
                kt9Var.l(exc);
                return;
            case 2:
                kt9Var.l(exc);
                return;
            default:
                kt9Var.l(exc);
                return;
        }
    }
}
