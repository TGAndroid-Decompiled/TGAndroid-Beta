package defpackage;
public final class zt2 implements Runnable {
    public final byte a;
    public final mu2 b;

    public zt2(mu2 mu2Var, byte b) {
        this.a = b;
        this.b = mu2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mu2 mu2Var = this.b;
        switch (b) {
            case 0:
                mu2Var.d0();
                return;
            case 1:
                if (mu2Var.K) {
                    mu2Var.d.d.requestFocus();
                    hl.F3(mu2Var.d.d);
                    return;
                }
                return;
            default:
                mu2Var.presentFragment(cv1.fa(mu2Var.I), true);
                return;
        }
    }
}
