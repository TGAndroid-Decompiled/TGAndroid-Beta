package defpackage;
public final class wi0 implements Runnable {
    public final byte a;
    public final yi0 b;

    public wi0(yi0 yi0Var, byte b) {
        this.a = b;
        this.b = yi0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yi0 yi0Var = this.b;
        switch (b) {
            case 0:
                yi0Var.a(null, false);
                return;
            default:
                yi0Var.b(true);
                return;
        }
    }
}
