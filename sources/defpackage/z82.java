package defpackage;
public final class z82 implements Runnable {
    public final byte a;
    public final bx3 b;

    public z82(bx3 bx3Var, byte b) {
        this.a = b;
        this.b = bx3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bx3 bx3Var = this.b;
        switch (b) {
            case 0:
                ax3 ax3Var = bx3Var.d;
                ax3Var.requestFocus();
                bm.I3(ax3Var);
                return;
            default:
                bm.x1(bx3Var.d);
                return;
        }
    }
}
