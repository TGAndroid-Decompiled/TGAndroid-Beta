package defpackage;
public final class y19 implements Runnable {
    public final byte a;
    public final a29 b;

    public y19(a29 a29Var, byte b) {
        this.a = b;
        this.b = a29Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        a29 a29Var = this.b;
        switch (b) {
            case 0:
                eq3 eq3Var = new eq3(pl4.k(3, "onlySelect", "dialogsType", true));
                eq3Var.H2 = new nk8(a29Var, "https://t.me/giftcode/" + a29Var.L2, (byte) 13);
                a29Var.q1.presentFragment(eq3Var);
                a29Var.dismiss();
                return;
            default:
                n19 n19Var = new n19(a29Var.q1, yuc.w0, null, null, null, a29Var.K0);
                n19Var.D2 = true;
                n19Var.E2 = true;
                n19Var.W1 = true;
                a29Var.q1.showDialog(n19Var);
                return;
        }
    }
}
