package defpackage;
public final class w31 implements Runnable {
    public final byte a;
    public final c31 b;

    public w31(c31 c31Var, byte b) {
        this.a = b;
        this.b = c31Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        c31 c31Var = this.b;
        switch (b) {
            case 0:
                c31Var.performHapticFeedback(3, 2);
                return;
            default:
                c31Var.performHapticFeedback(3, 2);
                return;
        }
    }
}
