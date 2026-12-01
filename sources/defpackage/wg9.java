package defpackage;
public final class wg9 implements Runnable {
    public final byte a;
    public final ii9 b;

    public wg9(ii9 ii9Var, byte b) {
        this.a = b;
        this.b = ii9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ii9 ii9Var = this.b;
        switch (b) {
            case 0:
                zh9 zh9Var = ii9Var.e;
                if (zh9Var != null) {
                    zh9Var.s(ii9Var.K);
                    return;
                }
                return;
            case 1:
                ii9Var.e.t(yh9.a);
                return;
            case 2:
                ii9Var.e.t(yh9.b);
                return;
            default:
                ii9Var.e.t(yh9.c);
                return;
        }
    }
}
