package defpackage;
public final class z17 implements Runnable {
    public final byte a;
    public final i27 b;

    public z17(i27 i27Var, byte b) {
        this.a = b;
        this.b = i27Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        i27 i27Var = this.b;
        switch (b) {
            case 0:
                i27Var.e();
                return;
            case 1:
                i27.k(i27Var.q, true, true);
                return;
            default:
                i27Var.e();
                return;
        }
    }
}
