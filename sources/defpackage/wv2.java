package defpackage;
public final class wv2 implements Runnable {
    public final byte a;
    public final iw2 b;

    public wv2(iw2 iw2Var, byte b) {
        this.a = b;
        this.b = iw2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        iw2 iw2Var = this.b;
        switch (b) {
            case 0:
                iw2Var.e0();
                return;
            case 1:
                if (iw2Var.K) {
                    iw2Var.d.d.requestFocus();
                    bm.H3(iw2Var.d.d);
                    return;
                }
                return;
            default:
                iw2Var.presentFragment(kw1.ga(iw2Var.I), true);
                return;
        }
    }
}
