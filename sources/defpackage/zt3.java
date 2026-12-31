package defpackage;
public final class zt3 implements Runnable {
    public final byte a;
    public final au3 b;

    public zt3(au3 au3Var, byte b) {
        this.a = b;
        this.b = au3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        au3 au3Var = this.b;
        switch (b) {
            case 0:
                if (au3Var.O > 0) {
                    au3Var.dualToggleShape();
                    try {
                        au3Var.performHapticFeedback(0, 1);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            default:
                au3Var.focusToPoint((int) au3Var.M, (int) au3Var.N);
                return;
        }
    }
}
