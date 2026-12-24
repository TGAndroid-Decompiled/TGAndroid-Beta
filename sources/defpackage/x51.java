package defpackage;
public final class x51 implements Runnable {
    public final byte a;
    public final d51 b;

    public x51(d51 d51Var, byte b) {
        this.a = b;
        this.b = d51Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        d51 d51Var = this.b;
        switch (b) {
            case 0:
                d51Var.performHapticFeedback(3, 2);
                return;
            default:
                d51Var.performHapticFeedback(3, 2);
                return;
        }
    }
}
