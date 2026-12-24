package defpackage;
public final class y29 implements Runnable {
    public final byte a;
    public final a39 b;

    public y29(a39 a39Var, byte b) {
        this.a = b;
        this.b = a39Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        a39 a39Var = this.b;
        switch (b) {
            case 0:
                gq3 gq3Var = new gq3(rl4.k(3, "onlySelect", "dialogsType", true));
                gq3Var.H2 = new ol8(a39Var, "https://t.me/giftcode/" + a39Var.L2, (byte) 13);
                a39Var.q1.presentFragment(gq3Var);
                a39Var.dismiss();
                return;
            default:
                n29 n29Var = new n29(a39Var.q1, hwc.w0, null, null, null, a39Var.K0);
                n29Var.D2 = true;
                n29Var.E2 = true;
                n29Var.W1 = true;
                a39Var.q1.showDialog(n29Var);
                return;
        }
    }
}
