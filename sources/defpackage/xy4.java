package defpackage;
public final class xy4 implements Runnable {
    public final byte a;
    public final zy4 b;

    public xy4(zy4 zy4Var, byte b) {
        this.a = b;
        this.b = zy4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zy4 zy4Var = this.b;
        switch (b) {
            case 0:
                zy4Var.E();
                return;
            default:
                rl3 rl3Var = new rl3(ig4.j(3, "onlySelect", "dialogsType", true));
                rl3Var.E2 = new x54(zy4Var, "https://t.me/giftcode/" + zy4Var.h, (byte) 4);
                zy4Var.e.presentFragment(rl3Var);
                ((az4) zy4Var).r.dismiss();
                return;
        }
    }
}
