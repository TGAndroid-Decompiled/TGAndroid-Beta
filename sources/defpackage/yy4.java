package defpackage;
public final class yy4 implements Runnable {
    public final byte a;
    public final az4 b;

    public yy4(az4 az4Var, byte b) {
        this.a = b;
        this.b = az4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        az4 az4Var = this.b;
        switch (b) {
            case 0:
                az4Var.E();
                return;
            default:
                rl3 rl3Var = new rl3(jg4.j(3, "onlySelect", "dialogsType", true));
                rl3Var.E2 = new x54(az4Var, "https://t.me/giftcode/" + az4Var.h, (byte) 4);
                az4Var.e.presentFragment(rl3Var);
                ((bz4) az4Var).r.dismiss();
                return;
        }
    }
}
