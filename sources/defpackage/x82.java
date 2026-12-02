package defpackage;
public final class x82 implements Runnable {
    public final byte a;
    public final bw3 b;

    public x82(bw3 bw3Var, byte b) {
        this.a = b;
        this.b = bw3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bw3 bw3Var = this.b;
        switch (b) {
            case 0:
                aw3 aw3Var = bw3Var.d;
                aw3Var.requestFocus();
                ol.F3(aw3Var);
                return;
            default:
                ol.u1(bw3Var.d);
                return;
        }
    }
}
