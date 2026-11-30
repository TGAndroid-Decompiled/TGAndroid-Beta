package defpackage;
public final class x21 implements Runnable {
    public final byte a;
    public final d21 b;

    public x21(d21 d21Var, byte b) {
        this.a = b;
        this.b = d21Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        d21 d21Var = this.b;
        switch (b) {
            case 0:
                d21Var.performHapticFeedback(3, 2);
                return;
            default:
                d21Var.performHapticFeedback(3, 2);
                return;
        }
    }
}
