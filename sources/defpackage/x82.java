package defpackage;
public final class x82 implements Runnable {
    public final byte a;
    public final px3 b;

    public x82(px3 px3Var, byte b) {
        this.a = b;
        this.b = px3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        px3 px3Var = this.b;
        switch (b) {
            case 0:
                ox3 ox3Var = px3Var.d;
                ox3Var.requestFocus();
                nm.J3(ox3Var);
                return;
            default:
                nm.x1(px3Var.d);
                return;
        }
    }
}
