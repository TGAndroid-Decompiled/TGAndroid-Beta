package defpackage;
public final class y82 implements Runnable {
    public final byte a;
    public final qx3 b;

    public y82(qx3 qx3Var, byte b) {
        this.a = b;
        this.b = qx3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qx3 qx3Var = this.b;
        switch (b) {
            case 0:
                px3 px3Var = qx3Var.d;
                px3Var.requestFocus();
                nm.J3(px3Var);
                return;
            default:
                nm.x1(qx3Var.d);
                return;
        }
    }
}
