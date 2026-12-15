package defpackage;
public final class x67 implements Runnable {
    public final byte a;
    public final g77 b;

    public x67(g77 g77Var, byte b) {
        this.a = b;
        this.b = g77Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        g77 g77Var = this.b;
        switch (b) {
            case 0:
                g77Var.e();
                return;
            case 1:
                g77.k(g77Var.q, true, true);
                return;
            default:
                g77Var.e();
                return;
        }
    }
}
