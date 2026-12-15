package defpackage;
public final class y29 implements Runnable {
    public final byte a;
    public final i39 b;

    public y29(i39 i39Var, byte b) {
        this.a = b;
        this.b = i39Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        i39 i39Var = this.b;
        switch (b) {
            case 0:
                i39Var.c();
                return;
            case 1:
                i39Var.d();
                return;
            case 2:
                i39Var.g(false);
                return;
            default:
                i39Var.e();
                return;
        }
    }
}
