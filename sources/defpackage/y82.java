package defpackage;
public final class y82 implements Runnable {
    public final byte a;
    public final cw3 b;

    public y82(cw3 cw3Var, byte b) {
        this.a = b;
        this.b = cw3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cw3 cw3Var = this.b;
        switch (b) {
            case 0:
                bw3 bw3Var = cw3Var.d;
                bw3Var.requestFocus();
                pl.G3(bw3Var);
                return;
            default:
                pl.v1(cw3Var.d);
                return;
        }
    }
}
