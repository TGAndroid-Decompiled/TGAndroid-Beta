package defpackage;
public final class xu3 implements Runnable {
    public final byte a;
    public final yu3 b;

    public xu3(yu3 yu3Var, byte b) {
        this.a = b;
        this.b = yu3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yu3 yu3Var = this.b;
        switch (b) {
            case 0:
                if (yu3Var.L > 0) {
                    yu3Var.dualToggleShape();
                    try {
                        yu3Var.performHapticFeedback(0, 1);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            default:
                yu3Var.focusToPoint((int) yu3Var.J, (int) yu3Var.K);
                return;
        }
    }
}
