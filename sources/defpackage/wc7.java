package defpackage;
public final class wc7 implements Runnable {
    public final byte a;
    public final xc7 b;

    public wc7(xc7 xc7Var, byte b) {
        this.a = b;
        this.b = xc7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xc7 xc7Var = this.b;
        switch (b) {
            case 0:
                if (xc7Var.W != -1) {
                    xw7.f(xc7Var.Y.d0.x).j(xc7Var.W);
                    xc7Var.W = -1;
                    return;
                }
                return;
            case 1:
                xc7Var.Y.i();
                return;
            default:
                if (xc7Var.W != -1) {
                    xw7.f(xc7Var.Y.d0.x).j(xc7Var.W);
                    xc7Var.W = -1;
                    return;
                }
                return;
        }
    }
}
