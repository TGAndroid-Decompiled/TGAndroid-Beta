package defpackage;
public final class w29 implements Runnable {
    public final byte a;
    public final g39 b;

    public w29(g39 g39Var, byte b) {
        this.a = b;
        this.b = g39Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        g39 g39Var = this.b;
        switch (b) {
            case 0:
                g39Var.c();
                return;
            case 1:
                g39Var.d();
                return;
            case 2:
                g39Var.g(false);
                return;
            default:
                g39Var.e();
                return;
        }
    }
}
