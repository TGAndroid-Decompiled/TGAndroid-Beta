package defpackage;
public final class zu3 implements Runnable {
    public final byte a;
    public final av3 b;

    public zu3(av3 av3Var, byte b) {
        this.a = b;
        this.b = av3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        av3 av3Var = this.b;
        switch (b) {
            case 0:
                if (av3Var.L > 0) {
                    av3Var.dualToggleShape();
                    try {
                        av3Var.performHapticFeedback(0, 1);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            default:
                av3Var.focusToPoint((int) av3Var.J, (int) av3Var.K);
                return;
        }
    }
}
