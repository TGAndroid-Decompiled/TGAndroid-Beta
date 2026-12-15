package defpackage;
public final class y49 implements Runnable {
    public final byte a;
    public final e59 b;

    public y49(e59 e59Var, byte b) {
        this.a = b;
        this.b = e59Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e59 e59Var = this.b;
        switch (b) {
            case 0:
                e59Var.e0 = true;
                return;
            case 1:
                e59Var.x();
                return;
            default:
                if (!e59Var.k0) {
                    yz6 yz6Var = e59Var.J;
                    yz6Var.getClass();
                    yz6Var.c(e59Var);
                    return;
                }
                return;
        }
    }
}
