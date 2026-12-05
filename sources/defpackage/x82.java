package defpackage;
public final class x82 implements Runnable {
    public final byte a;
    public final dw3 b;

    public x82(dw3 dw3Var, byte b) {
        this.a = b;
        this.b = dw3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dw3 dw3Var = this.b;
        switch (b) {
            case 0:
                cw3 cw3Var = dw3Var.d;
                cw3Var.requestFocus();
                pl.G3(cw3Var);
                return;
            default:
                pl.v1(dw3Var.d);
                return;
        }
    }
}
