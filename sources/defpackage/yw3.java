package defpackage;
public final class yw3 implements Runnable {
    public final byte a;
    public final ax3 b;
    public final bx3 c;

    public yw3(ax3 ax3Var, bx3 bx3Var, byte b) {
        this.a = b;
        this.b = ax3Var;
        this.c = bx3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bx3 bx3Var = this.c;
        ax3 ax3Var = this.b;
        switch (b) {
            case 0:
                bx3Var.J(ax3Var.a, ax3Var.b);
                return;
            default:
                bx3Var.z(ax3Var.a, ax3Var.b);
                return;
        }
    }
}
