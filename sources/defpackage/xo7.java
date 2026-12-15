package defpackage;
public final class xo7 implements Runnable {
    public final byte a;
    public final ep7 b;

    public xo7(ep7 ep7Var, byte b) {
        this.a = b;
        this.b = ep7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ep7 ep7Var = this.b;
        switch (b) {
            case 0:
                ep7Var.dismiss();
                return;
            case 1:
                ep7Var.W0(true, false);
                return;
            default:
                ep7Var.W0(true, false);
                return;
        }
    }
}
