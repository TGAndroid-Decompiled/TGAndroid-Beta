package defpackage;
public final class zy4 implements Runnable {
    public final byte a;
    public final bz4 b;

    public zy4(bz4 bz4Var, byte b) {
        this.a = b;
        this.b = bz4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bz4 bz4Var = this.b;
        switch (b) {
            case 0:
                bz4Var.E();
                return;
            default:
                sl3 sl3Var = new sl3(en4.j(3, "onlySelect", "dialogsType", true));
                sl3Var.E2 = new y54(bz4Var, "https://t.me/giftcode/" + bz4Var.h, (byte) 4);
                bz4Var.e.presentFragment(sl3Var);
                ((cz4) bz4Var).r.dismiss();
                return;
        }
    }
}
