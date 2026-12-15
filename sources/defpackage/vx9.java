package defpackage;
public final class vx9 implements Runnable {
    public final byte a;
    public final iy9 b;
    public final Exception c;

    public vx9(iy9 iy9Var, Exception exc, byte b) {
        this.a = b;
        this.b = iy9Var;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        iy9 iy9Var = this.b;
        switch (b) {
            case 0:
                iy9Var.h(exc);
                return;
            case 1:
                iy9Var.h(exc);
                return;
            case 2:
                iy9Var.h(exc);
                return;
            default:
                iy9Var.h(exc);
                return;
        }
    }
}
