package defpackage;
public final class y39 implements Runnable {
    public final byte a;
    public final i49 b;

    public y39(i49 i49Var, byte b) {
        this.a = b;
        this.b = i49Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        i49 i49Var = this.b;
        switch (b) {
            case 0:
                i49Var.c();
                return;
            case 1:
                i49Var.d();
                return;
            case 2:
                i49Var.g(false);
                return;
            default:
                i49Var.e();
                return;
        }
    }
}
