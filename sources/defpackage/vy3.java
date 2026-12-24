package defpackage;
public final class vy3 implements Runnable {
    public final byte a;
    public final wy3 b;

    public vy3(wy3 wy3Var, byte b) {
        this.a = b;
        this.b = wy3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wy3 wy3Var = this.b;
        switch (b) {
            case 0:
                if (wy3Var.O > 0) {
                    wy3Var.dualToggleShape();
                    try {
                        wy3Var.performHapticFeedback(0, 1);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            default:
                wy3Var.focusToPoint((int) wy3Var.M, (int) wy3Var.N);
                return;
        }
    }
}
