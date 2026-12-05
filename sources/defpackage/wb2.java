package defpackage;
public final class wb2 implements Runnable {
    public final byte a;
    public final yb2 b;

    public wb2(yb2 yb2Var, byte b) {
        this.a = b;
        this.b = yb2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yb2 yb2Var = this.b;
        switch (b) {
            case 0:
                yb2Var.y.d.Q = false;
                return;
            default:
                yb2Var.y.d.Q = false;
                return;
        }
    }
}
