package defpackage;
public final class x41 implements Runnable {
    public final byte a;
    public final d41 b;

    public x41(d41 d41Var, byte b) {
        this.a = b;
        this.b = d41Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        d41 d41Var = this.b;
        switch (b) {
            case 0:
                d41Var.performHapticFeedback(3, 2);
                return;
            default:
                d41Var.performHapticFeedback(3, 2);
                return;
        }
    }
}
