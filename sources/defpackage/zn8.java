package defpackage;
public final class zn8 implements Runnable {
    public final byte a;
    public final bo8 b;

    public zn8(bo8 bo8Var, byte b) {
        this.a = b;
        this.b = bo8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bo8 bo8Var = this.b;
        switch (b) {
            case 0:
                dk3 dk3Var = new dk3(me4.j(3, "onlySelect", "dialogsType", true));
                dk3Var.E2 = new ka8(bo8Var, "https://t.me/giftcode/" + bo8Var.M2, (byte) 9);
                bo8Var.r1.presentFragment(dk3Var);
                bo8Var.dismiss();
                return;
            default:
                on8 on8Var = new on8(bo8Var.r1, pdc.t0, null, null, null, bo8Var.J0);
                on8Var.E2 = true;
                on8Var.F2 = true;
                on8Var.X1 = true;
                bo8Var.r1.showDialog(on8Var);
                return;
        }
    }
}
