package defpackage;
public final class yw4 implements Runnable {
    public final byte a;
    public final bx4 b;

    public yw4(bx4 bx4Var, byte b) {
        this.a = b;
        this.b = bx4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bx4 bx4Var = this.b;
        switch (b) {
            case 0:
                bx4Var.dismiss();
                return;
            default:
                bx4Var.z0();
                return;
        }
    }
}
