package defpackage;
public final class wo7 implements Runnable {
    public final byte a;
    public final cp7 b;

    public wo7(cp7 cp7Var, byte b) {
        this.a = b;
        this.b = cp7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cp7 cp7Var = this.b;
        switch (b) {
            case 0:
                cp7Var.dismiss();
                return;
            case 1:
                cp7Var.X0(true, false);
                return;
            default:
                cp7Var.X0(true, false);
                return;
        }
    }
}
