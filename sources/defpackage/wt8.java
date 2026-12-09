package defpackage;
public final class wt8 implements Runnable {
    public final byte a;
    public final yt8 b;

    public wt8(yt8 yt8Var, byte b) {
        this.a = b;
        this.b = yt8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yt8 yt8Var = this.b;
        switch (b) {
            case 0:
                bm3 bm3Var = new bm3(bh4.j(3, "onlySelect", "dialogsType", true));
                bm3Var.E2 = new gg8(yt8Var, "https://t.me/giftcode/" + yt8Var.I2, (byte) 9);
                yt8Var.n1.presentFragment(bm3Var);
                yt8Var.dismiss();
                return;
            default:
                lt8 lt8Var = new lt8(yt8Var.n1, njc.t0, null, null, null, yt8Var.H0);
                lt8Var.A2 = true;
                lt8Var.B2 = true;
                lt8Var.T1 = true;
                yt8Var.n1.showDialog(lt8Var);
                return;
        }
    }
}
